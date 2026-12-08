package com.example.bandconcert

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// [10주차 - RecyclerView + Adapter] 할 일 목록 앱 실습의 Adapter 구조를 그대로 적용
class SongAdapter(
    private val context: Context,
    private val songList: List<Triple<String, String, Int>>, // 제목, 아티스트, 순서
    private val onItemClick: (Triple<String, String, Int>) -> Unit // 클릭 이벤트
) : RecyclerView.Adapter<SongAdapter.SongViewHolder>() {

    // [10주차] ViewHolder - 각 아이템의 뷰 참조를 보관
    // findViewById를 반복 호출하지 않도록 캐싱하는 역할
    inner class SongViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvOrder: TextView = itemView.findViewById(R.id.tv_order)
        val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        val tvArtist: TextView = itemView.findViewById(R.id.tv_artist)
    }

    // [10주차] ViewHolder 생성 - item_song.xml 레이아웃을 inflate
    // 화면에 새 아이템이 필요할 때만 호출됨 (스크롤 재사용 시에는 호출 안 됨)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SongViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_song, parent, false)
        return SongViewHolder(view)
    }

    // [10주차] ViewHolder에 데이터 바인딩
    // 스크롤할 때마다 호출됨 (ViewHolder 재사용 시 데이터만 교체)
    override fun onBindViewHolder(holder: SongViewHolder, position: Int) {
        val song = songList[position]

        holder.tvOrder.text = "${song.third}."  // 순서
        holder.tvTitle.text = song.first         // 곡 제목
        holder.tvArtist.text = song.second       // 아티스트

        // 아이템 클릭 이벤트
        holder.itemView.setOnClickListener {
            onItemClick(song)
        }
    }

    // [10주차] 전체 아이템 개수 반환
    override fun getItemCount(): Int = songList.size
}