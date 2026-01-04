package com.example.instagram.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

// Handles API response and Room table generation
@JsonClass(generateAdapter = true)
@Entity(tableName = "posts")
data class Post(
    @PrimaryKey @Json(name = "post_id") val postId: String,
    @Json(name = "user_name") val userName: String,
    @Json(name = "user_image") val userImage: String,
    @Json(name = "post_image") val postImage: String,
    @Json(name = "like_count") var likeCount: Int,
    @Json(name = "liked_by_user") var isLikedByCurrentUser: Boolean
)
