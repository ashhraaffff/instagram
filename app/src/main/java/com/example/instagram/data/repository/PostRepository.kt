package com.example.instagram.data.repository

import com.example.instagram.data.local.PostDao
import com.example.instagram.data.remote.RetrofitInstance
import javax.inject.Inject

class PostRepository @Inject constructor(private val postDao: PostDao) {

    val posts = postDao.getAllPosts()

    suspend fun refreshFeed() {
        try {
            //getting wrapper
            val response = RetrofitInstance.api.getFeed()

            //extracting list and saving to db
            postDao.insertPosts(response.feed)

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun toggleLike(postId: String, currentCount: Int, isLiked: Boolean) {
        val newStatus = !isLiked
        val newCount = if (newStatus) currentCount + 1 else currentCount - 1
        postDao.updateLikeStatus(postId, newCount, newStatus)
    }
}