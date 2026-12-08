package com.example.bandconcert

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bandconcert.databinding.ActivitySongDetailBinding

class SongDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        // 뷰 바인딩
        val binding = ActivitySongDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // [10주차 - Activity & Intent] SetlistActivity에서 Intent로 전달받은 데이터
        // 1) Intent 로부터 제목, 아티스트, 순서(order) 값을 꺼냄
        val title = intent.getStringExtra("title") ?: ""
        val artist = intent.getStringExtra("artist") ?: ""
        val order = intent.getIntExtra("order", 0)

        // 2) 꺼낸 데이터를 상세 화면의 TextView 에 표시
        binding.tvDetailOrder.text = "${order}번째 곡"
        binding.tvDetailTitle.text = title
        binding.tvDetailArtist.text = "아티스트: $artist"

        // 뒤로가기 버튼
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}