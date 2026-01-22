package com.example.instagram.ui.feed

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.instagram.databinding.ActivityFeedBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FeedActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFeedBinding
    private val viewModel: FeedViewModel by viewModels()
    private lateinit var adapter: FeedAdapter

    override fun onCreate(savedInstanceState : Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFeedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        
        //observe data
        viewModel.feed.observe(this) { posts ->
            adapter.submitList(posts)
        }
    }

    private fun setupRecyclerView() {
        adapter = FeedAdapter { post ->
            //handle likes
            viewModel.onLikeClicked(post.postId, post.likeCount, post.isLikedByCurrentUser)
        }
        binding.rvFeed.layoutManager = LinearLayoutManager(this)
        binding.rvFeed.adapter = adapter
    }
}
