package com.example.bandconcert

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bandconcert.databinding.ActivitySetlistBinding

class SetlistActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 뷰 바인딩
        val binding = ActivitySetlistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // [13주차 - SQLite DB] DBHelper로 읽기용 DB 열기
        val db = DBHelper(this).readableDatabase

        // [13주차] rawQuery로 SELECT 쿼리 실행 (song_order 기준 오름차순 정렬)
        val cursor = db.rawQuery("select * from SONG_TB order by song_order asc", null)

        // [13주차] Cursor를 순회하며 곡 목록을 가져옴 (database 실습과 동일한 패턴)
        val songList = mutableListOf<Triple<String, String, Int>>()
        cursor.run {
            while (moveToNext()) {
                val title = getString(getColumnIndexOrThrow("title"))
                val artist = getString(getColumnIndexOrThrow("artist"))
                val order = getInt(getColumnIndexOrThrow("song_order"))
                songList.add(Triple(title, artist, order))
            }
        }
        cursor.close()
        db.close()

        // [10주차 - RecyclerView + Adapter] SongAdapter 생성, 클릭 시 곡 정보를 Intent로 전달
        val adapter = SongAdapter(this, songList) { song ->
            // [10주차 - Activity & Intent] 명시적 Intent + putExtra로 곡 정보를 SongDetailActivity로 전달
            val intent = Intent(this, SongDetailActivity::class.java)
            intent.putExtra("title", song.first)
            intent.putExtra("artist", song.second)
            intent.putExtra("order", song.third)
            startActivity(intent)
        }

        // [10주차 - RecyclerView + Adapter] LayoutManager와 Adapter를 RecyclerView에 연결
        binding.recyclerSetlist.layoutManager = LinearLayoutManager(this)
        binding.recyclerSetlist.adapter = adapter

        // 뒤로가기 버튼
        binding.btnBack.setOnClickListener { finish() }
    }
}