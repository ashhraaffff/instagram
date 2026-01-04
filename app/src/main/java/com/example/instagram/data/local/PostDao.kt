package com.example.instagram.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.instagram.data.model.Post
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {
    @Query("SELECT * FROM posts")
    fun getAllPosts(): Flow<List<Post>> // Returns Flow for real-time updates

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPosts(posts: List<Post>)
    
    @Query("UPDATE posts SET likeCount = :newCount, isLikedByCurrentUser = :isLiked WHERE postId = :id")
    suspend fun updateLikeStatus(id: String, newCount: Int, isLiked: Boolean)
}
