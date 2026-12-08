package com.example.bandconcert

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bandconcert.databinding.ActivityVenueBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

// [14주차 - Google Maps API] 지도 앱 실습의 SupportMapFragment, OnMapReadyCallback 구조를 동일하게 적용
// (단, 실습은 사용자의 현재 위치를 GPS로 가져와 표시하는 데 비해,
//  이 프로젝트는 공연장이라는 고정된 좌표를 표시하므로 위치 권한 요청 로직은 사용하지 않음)
class VenueActivity : AppCompatActivity(), OnMapReadyCallback {

    // 공연장 좌표 (복합문화공간 몽향)
    private val VENUE_LAT = 37.5591
    private val VENUE_LNG = 126.9369

    private lateinit var mMap: GoogleMap
    private lateinit var binding: ActivityVenueBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 뷰 바인딩
        binding = ActivityVenueBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // [14주차] SupportMapFragment로 지도 UI 초기화
        // mapFragment.getMapAsync(this) 호출 시 지도가 준비되면 onMapReady() 콜백이 실행됨
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        // 뒤로가기 버튼
        binding.btnBack.setOnClickListener { finish() }

        // 구글맵 앱으로 길찾기 버튼
        binding.btnNavigate.setOnClickListener {
            val uri = Uri.parse(
                "geo:$VENUE_LAT,$VENUE_LNG?q=$VENUE_LAT,$VENUE_LNG(복합문화공간 몽향)"
            )
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            startActivity(intent)
        }
    }

    // [14주차] OnMapReadyCallback 구현부 - 지도가 완전히 로드된 후 호출되는 콜백
    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // [14주차] LatLng으로 좌표 지정 (실습은 GPS로 가져온 현재 위치, 여기서는 공연장 고정 좌표)
        val venueLocation = LatLng(VENUE_LAT, VENUE_LNG)

        // [14주차] MarkerOptions로 위치에 마커 추가 (실습과 동일한 구조)
        mMap.addMarker(
            MarkerOptions()
                .position(venueLocation)
                .title("복합문화공간 몽향")
                .snippet("서울특별시 서대문구 연세로5다길 10 지하 1층")
        )

        // [14주차] CameraUpdateFactory로 카메라 위치 및 줌 레벨 조정
        // (실습은 CameraPosition.Builder를 거쳐 newCameraPosition() 사용,
        //  여기서는 newLatLngZoom()으로 더 간단하게 구현)
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(venueLocation, 17f))

        // 줌 버튼 표시
        mMap.uiSettings.isZoomControlsEnabled = true
    }
}