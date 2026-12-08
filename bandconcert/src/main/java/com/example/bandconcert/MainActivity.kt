package com.example.bandconcert

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bandconcert.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // [모든 주차 공통 - View Binding] viewBinding.enable = true 설정 후
        // ActivityMainBinding.inflate()로 뷰 바인딩 객체 생성
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // D-day 계산 (공연날: 2026년 6월 28일)
        val today = java.util.Calendar.getInstance()
        val concert = java.util.Calendar.getInstance()
        concert.set(2026, 5, 28) // 월은 0부터 시작이라 6월 = 5

        val diff = concert.timeInMillis - today.timeInMillis
        val daysLeft = diff / (1000 * 60 * 60 * 24)

        // D-day 표시
        when {
            daysLeft > 0 -> binding.tvDday.text = "D - $daysLeft"
            daysLeft == 0L -> binding.tvDday.text = "D - DAY"
            else -> binding.tvDday.text = "D + ${Math.abs(daysLeft)}"
        }

        // [10주차 - Activity & Intent] 명시적 Intent로 SetlistActivity 호출
        binding.btnSetlist.setOnClickListener {
            val intent = Intent(this, SetlistActivity::class.java)
            startActivity(intent)
        }

        // [10주차 - Activity & Intent] 명시적 Intent로 VenueActivity 호출
        binding.btnVenue.setOnClickListener {
            val intent = Intent(this, VenueActivity::class.java)
            startActivity(intent)
        }
    }
}