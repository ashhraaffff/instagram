package com.example.instagram.ui.feed

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.instagram.data.local.AppDatabase
import com.example.instagram.data.model.Post
import com.example.instagram.data.repository.PostRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class FeedViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: PostRepository
    
    init {
        val dao = AppDatabase.getDatabase(application).postDao()
        repository = PostRepository(dao)
        fetchFeed()
    }

    // Observe this in Activity
    val feed: Flow<List<Post>> = repository.posts

    fun fetchFeed() {
        viewModelScope.launch {
            repository.refreshFeed()
        }
    }

    fun onLikeClicked(postId: String, currentCount: Int, isLiked: Boolean) {
        viewModelScope.launch {
            repository.toggleLike(postId, currentCount, isLiked)
        }
    }
}
