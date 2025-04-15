package com.example.lionkings.repository

import com.example.lionkings.data.model.News
import com.example.lionkings.data.model.NewsCategory
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.util.Date

class NewsRepository {
    private val _firestore = FirebaseFirestore.getInstance()
    private val _newsCollection = _firestore.collection("News")

    suspend fun getAllNews(): List<News> {
        return try {
            val snapshot = _newsCollection.get().await()
            snapshot.documents.mapNotNull { doc ->
                val id = doc.getLong("id")?.toInt() ?: return@mapNotNull null
                val title = doc.getString("title") ?: return@mapNotNull null
                val desc = doc.getString("description") ?: ""
                val image = doc.getString("image") ?: ""
                val categoryStr = doc.getString("category") ?: "GENERAL"
                val category = NewsCategory.valueOf(categoryStr)
                val date = doc.getDate("date") ?: Date()

                // Voor nu animals null. Later kun je hier animalIds ophalen.
                News(id, title, desc, image, null, category, date)
            }
        } catch (e: Exception) {
            throw Exception("Failed to load news: ${e.message}")
        }
    }

    suspend fun addNews(news: News) {
        try {
            val doc = hashMapOf(
                "id" to news.id,
                "title" to news.title,
                "description" to news.description,
                "image" to news.image,
                "category" to news.category.name,
                "date" to news.date,
                "animalIds" to news.animals?.map { it.name } // of ID
            )
            _newsCollection.add(doc).await()
        } catch (e: Exception) {
            throw Exception("Failed to add news: ${e.message}")
        }
    }
}