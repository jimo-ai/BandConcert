# 🎸 BandConcert

> 밴드 동아리 **들불**의 2026 여름 정기공연 **「炎願」** 을 위한 공연 정보 안드로이드 앱
> 모바일 프로그래밍 기말 프로젝트 (2026-1학기, 개인)

실습 예제가 아니라, 실제로 무대에 오르는 공연을 위해 만들었습니다.
**실제 공연 포스터**, **실제 연주 순서 그대로의 세트리스트 21곡**, **실제 공연장(신촌 몽향) 위치**를 앱에 담았습니다.

| 메인 (D-day) | 세트리스트 | 곡 상세 | 공연장 안내 |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/01_main.png" width="180"> | <img src="docs/screenshots/02_setlist.png" width="180"> | <img src="docs/screenshots/03_detail.png" width="180"> | <img src="docs/screenshots/04_venue.png" width="180"> |

## 주요 기능

- **D-day 카운트다운**: 공연 포스터를 배경으로, 공연일(2026.06.28)까지 남은 날을 계산해 표시
- **세트리스트**: 1부·2부 21곡을 실제 연주 순서대로 목록 표시
- **곡 상세 정보**: 곡을 누르면 제목, 아티스트, 순서, 공연 정보를 보여주는 화면으로 이동
- **공연장 안내**: Google Maps로 공연장 위치에 마커 표시, 주소·지하철 교통편, 구글맵 길찾기 연동

## 사용 기술

| 분야 | 내용 |
|---|---|
| 언어 / 환경 | Kotlin, Android Studio, minSdk 24 / targetSdk 36 |
| 화면 전환 | Activity 4개 + 명시적 Intent (`putExtra` / `getStringExtra`) |
| 목록 | RecyclerView + Adapter + ViewHolder 패턴 |
| 데이터 저장 | SQLite (`SQLiteOpenHelper` 상속 DBHelper, `execSQL` / `rawQuery`) |
| 지도 | Google Maps SDK (`SupportMapFragment`, `OnMapReadyCallback`, `MarkerOptions`) |
| UI 연결 | View Binding |

코드에는 각 기능이 수업의 몇 주차 실습을 참고했는지 `[10주차 - ...]` 형태의 주석으로 표시해 두었습니다.

## 구조

```
bandconcert/src/main/java/com/example/bandconcert/
├── MainActivity.kt        # 메인 화면, D-day 계산, 화면 이동
├── SetlistActivity.kt     # DB에서 곡 조회 → RecyclerView 표시
├── SongAdapter.kt         # RecyclerView 어댑터
├── SongDetailActivity.kt  # Intent로 받은 곡 정보 표시
├── VenueActivity.kt       # Google Maps 공연장 안내
└── DBHelper.kt            # SQLite 테이블 생성 + 21곡 초기 데이터
```

## 트러블슈팅

| 문제 | 원인 | 해결 |
|---|---|---|
| Room 적용 시 빌드 실패 | `kotlin-kapt` 플러그인이 최신 AGP의 built-in Kotlin과 호환되지 않음 | Room 대신 수업에서 배운 SQLite(DBHelper) 방식으로 전환 |
| D-day 계산 코드 오류 | `LocalDate`는 API 26 이상에서만 지원 (프로젝트 minSdk 24) | `java.util.Calendar`로 변경 |
| 공연장 화면 진입 시 앱 종료 | `binding` 변수를 `onCreate` 안에서만 선언 | 클래스 멤버 `lateinit var`로 선언 |

## 한계와 개선 아이디어

- 에뮬레이터에서 지도 타일이 표시되지 않음 (Google Play 미포함 에뮬레이터 이슈로 추정). 실제 기기 테스트는 하지 못해 미해결 과제로 남김
- 세트리스트 수정 기능(DB update), 곡별 담당 포지션 표시, 공연 당일 시작 시간 카운트다운, 공연 후기 기능

## 실행 방법

1. Android Studio에서 이 폴더를 엽니다.
2. 루트의 `local.properties`에 Google Maps API 키를 추가합니다. (이 파일은 저장소에 올라가지 않습니다)
   ```
   MAPS_API_KEY=발급받은_키
   ```
3. `bandconcert` 구성을 선택해 실행합니다.
