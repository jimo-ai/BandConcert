package com.example.bandconcert

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// [13주차 - SQLite DB] 개선된 할 일 목록 앱 실습의 DBHelper 구조를 그대로 적용
class DBHelper(context: Context) : SQLiteOpenHelper(context, "bandconcert.db", null, 1) {

    // DB 처음 생성될 때 호출 - 테이블 만들기
    // [13주차] SQLiteOpenHelper 상속 시 onCreate()에서 테이블 생성 (database 실습과 동일한 구조)
    override fun onCreate(db: SQLiteDatabase?) {
        // [13주차] execSQL로 DDL(테이블 생성) 실행
        db?.execSQL(
            "create table SONG_TB (" +
                    "_id integer primary key autoincrement," +
                    "title not null," +
                    "artist not null," +
                    "song_order integer)"
        )

        // 앱 설치 시 21곡 자동 삽입
        insertInitialData(db)
    }

    // DB 버전 업그레이드 시 호출
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
    }

    // 초기 세트리스트 데이터 삽입
    // [13주차] execSQL로 DML(데이터 삽입) 실행 - 실습에서 배운 방식과 동일
    private fun insertInitialData(db: SQLiteDatabase?) {
        val songs = listOf(
            Triple("Man In The Box", "Alice In Chains", 1),
            Triple("COBALT", "김뜻돌", 2),
            Triple("사랑의 미학", "리도어", 3),
            Triple("Silhouette", "KANA BOON", 4),
            Triple("알루미늄", "브로큰 발렌타인", 5),
            Triple("AMNESIA", "WOODZ", 6),
            Triple("ready to fight", "WOODZ", 7),
            Triple("ㅈㅣㅂ", "한로로", 8),
            Triple("멸종위기사랑", "이찬혁", 9),
            Triple("비틀비틀 짝짜꿍", "한로로", 10),
            Triple("축배", "유다빈밴드", 11),
            Triple("Think About' Chu", "아소토유니온", 12),
            Triple("10 Things I Hate About You", "Leah Kate", 13),
            Triple("What's up", "people r ugly", 14),
            Triple("괴수의 꽃노래", "Vaundy", 15),
            Triple("푸름과 여름", "Mrs. Green Apple", 16),
            Triple("Highlight", "터치드", 17),
            Triple("사무라이하트(some like it hot)", "SPYAIR", 18),
            Triple("할시온", "쏜애플", 19),
            Triple("어려운 달", "쏜애플", 20),
            Triple("동경모텔", "초록불꽃소년단", 21)
        )

        for (song in songs) {
            db?.execSQL(
                "insert into SONG_TB (title, artist, song_order) values (?, ?, ?)",
                arrayOf(song.first, song.second, song.third)
            )
        }
    }
}