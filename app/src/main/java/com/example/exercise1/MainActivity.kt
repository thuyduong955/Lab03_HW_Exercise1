package com.example.exercise1

import NewsAdapter
import NewsViewModel
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Khởi tạo Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://newsapi.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(NewsApiService::class.java)

        // 2. Khởi tạo ViewModel & Adapter
        val viewModel = NewsViewModel(apiService, "ea558b063b83491293d704e88a4b1673")
        val newsAdapter = NewsAdapter()

        // 3. Thiết lập RecyclerView
        val rvNews = findViewById<RecyclerView>(R.id.rvNews)
        rvNews.adapter = newsAdapter

        // 4. Quan sát dữ liệu từ ViewModel và đưa vào Adapter
        lifecycleScope.launch {
            viewModel.newsFlow.collectLatest { pagingData ->
                newsAdapter.submitData(pagingData)
            }
        }
    }
}