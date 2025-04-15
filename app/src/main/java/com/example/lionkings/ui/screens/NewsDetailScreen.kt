package com.example.lionkings.ui.screens

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lionkings.R
import com.example.lionkings.adapters.NewsAdapter
import com.example.lionkings.models.NewsItem

class NewsDetailScreen : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = NewsAdapter(getDummyNews())
        recyclerView.adapter = adapter
    }

    private fun getDummyNews(): List<NewsItem> {
        return listOf(
            NewsItem("Dieren", "Bombardiro krokodil is bevallen", "Lorem ipsum...", "Vandaag 10:50", R.drawable.dummy_img),
            NewsItem("Dieren", "Nieuwe kikkersoort ontdekt", "Lorem ipsum...", "28-03-2025", R.drawable.dummy_img),
            NewsItem("Dieren", "Tijger Simba is 8 jaar", "Lorem ipsum...", "26-03-2025", R.drawable.dummy_img),
        )
    }
}
