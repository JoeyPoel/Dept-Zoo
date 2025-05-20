package com.example.lionkings.repository

import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Blog
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.tasks.await

class BlogRepository {

    private val _firestore = FirebaseFirestore.getInstance()
    private val _blogCollection = _firestore.collection("Blogs")

    /**
     * Retrieves the most recent blog document from the firestore collection "Blog".
     * @author Joey van der Poel
     */
    suspend fun getLatestBlogItem(): Resource<Blog> {
        return try {
            val snapshot: QuerySnapshot = _blogCollection
                .orderBy("date", Query.Direction.DESCENDING)
                .limit(1)
                .get()
                .await()

            val blogItems: List<Blog> = snapshot.toObjects(Blog::class.java)

            if (blogItems.isEmpty()) {
                return Resource.Empty()
            }

            Resource.Success(blogItems.first())
        } catch(e: Exception) {
            Resource.Error("Failed to load latest blog item: ${e.message}")
        }
    }

    /**
     * Retrieves all blog documents from the firestore collection "Blog".
     * @author Joey van der Poel
     */
    suspend fun getAllBlogItems(): Resource<List<Blog>> {
        return try {
            val snapshot: QuerySnapshot = _blogCollection.orderBy("date", Query.Direction.DESCENDING).get().await()

            val blogItems: List<Blog> = snapshot.toObjects(Blog::class.java)

            if (blogItems.isEmpty()) {
                return Resource.Empty()
            }

            Resource.Success(blogItems)
        } catch(e: Exception) {
            Resource.Error("Failed to load blog items: ${e.message}")
        }
    }

    /**
     * Adds a blog document to the firestore database.
     * @author Joey van der Poel
     */
    suspend fun addBlogItem(blog: Blog): Resource<Unit> {
        return try {
            _blogCollection.add(blog).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error("Failed to add blog item: ${e.message}")
        }
    }
}
