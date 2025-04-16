package com.example.lionkings.repository

import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.News
import com.example.lionkings.data.model.NewsCategory
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeout

class NewsRepository {
    private val _firestore = FirebaseFirestore.getInstance()
    private val _newsCollection = _firestore.collection("News")
    private val _animalRepository = AnimalRepository()

    /**
     * Retrieves all news documents from the firestore collection "News".
     * @author Rowen Zaal.
     */
    suspend fun getAllNewsItems(): Resource<List<News>> {
        return try {
            withTimeout(5_000) {
                val snapshot: QuerySnapshot = _newsCollection.orderBy("date", Query.Direction.DESCENDING).get().await()

                if (snapshot.isEmpty) {
                    return@withTimeout Resource.Empty()
                }

                val newsItems: List<News> = snapshot.documents.mapNotNull { doc ->
                    val data = doc.data
                    if (data != null) {
                        val title = data["title"] as String
                        val description = data["description"] as String
                        val image = data["image"] as String
                        val categoryStr = data["category"] as String
                        val category = NewsCategory.valueOf(categoryStr)
                        val timestamp = data["date"] as Timestamp
                        val date = timestamp.toDate()

                        val animalIds = (data["animalIds"] as? List<*>)
                            ?.filterIsInstance<String>()
                            ?: emptyList()

                        val animals = animalIds.mapNotNull { animalId ->
                            val result = _animalRepository.getAnimalByName(animalId)
                            if (result is Resource.Success && result.data != null) result.data else null
                        }

                        News(
                            title = title,
                            description = description,
                            image = image,
                            animals = animals,
                            category = category,
                            date = date
                        )
                    } else null
                }
                Resource.Success(newsItems)
            }
        } catch(e: Exception) {
            Resource.Error("Failed to load news items: ${e.message}")
        }
    }

    /**
     * Adds a news document to the firestore database.
     * @author Rowen Zaal.
     */
    suspend fun addNewsItem(news: News) {
        try {
            val doc = hashMapOf(
                "title" to news.title,
                "description" to news.description,
                "image" to news.image,
                "category" to news.category.name,
                "date" to news.date,
                "animalIds" to news.animals?.map { it.name }
            )
            _newsCollection.add(doc).await()
        } catch (e: Exception) {
            throw Exception("Failed to add news item: ${e.message}")
        }
    }
}