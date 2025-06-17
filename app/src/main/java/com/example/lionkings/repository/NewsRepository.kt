package com.example.lionkings.repository

import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.News
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.tasks.await

class NewsRepository {
    private val _firestore = FirebaseFirestore.getInstance()
    private val _newsCollection = _firestore.collection("News")

    /**
     * Retrieves all news documents from the firestore collection "News".
     * @author Rowen Zaal.
     */
    suspend fun getAllNewsItems(): Resource<List<News>> {
        return try {
            val snapshot: QuerySnapshot = _newsCollection.orderBy("date", Query.Direction.DESCENDING).get().await()

            val newsItems: List<News> = snapshot.toObjects(News::class.java)

            if (newsItems.isEmpty()) {
                return Resource.Empty()
            }

            Resource.Success(newsItems)
        } catch(e: Exception) {
            Resource.Error("Failed to load news items: ${e.message}")
        }
    }

    /**
     * Adds a news document to the firestore database.
     * @author Rowen Zaal.
     */
    suspend fun addNewsItem(news: News): Resource<Unit> {
        return try {
            _newsCollection.add(news).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error("Failed to add news item: ${e.message}")
        }
    }

    /**
     * Get 3 latest news documents.
     * @author Soumaya Ikli.
     */
    suspend fun getLatestNewsItems(limit: Long = 3): Resource<List<News>> {
        return try {
            val snapshot = _newsCollection
                .orderBy("date", Query.Direction.DESCENDING)
                .limit(limit)
                .get()
                .await()

            val newsItems = snapshot.toObjects(News::class.java)

            if (newsItems.isEmpty()) {
                Resource.Empty()
            } else {
                Resource.Success(newsItems)
            }
        } catch (e: Exception) {
            Resource.Error("Failed to load latest news items: ${e.message}")
        }
    }
}