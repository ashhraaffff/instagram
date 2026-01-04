package com.example.instagram.data.remote

import com.example.instagram.data.model.FeedResponse // Import the new class
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("user/feed")
    suspend fun getFeed(): FeedResponse

    @POST("user/like")
    suspend fun likePost(@Body body: Map<String, Any>): Response<Any>
}