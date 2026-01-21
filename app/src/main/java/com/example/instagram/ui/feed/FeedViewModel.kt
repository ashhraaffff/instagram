package com.example.instagram.ui.feed

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.instagram.data.repository.PostRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val repository: PostRepository,
    application: Application
) : AndroidViewModel(application) {

    init {
        fetchFeed()
    }

    // Observe this in Activity
    val feed = repository.posts.asLiveData()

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
