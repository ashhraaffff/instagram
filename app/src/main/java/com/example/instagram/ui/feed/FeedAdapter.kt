package com.example.instagram.ui.feed

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.instagram.data.model.Post
import com.example.instagram.databinding.ItemPostBinding
import com.example.instagram.R

class FeedAdapter(private val onLikeClick: (Post) -> Unit) : 
    ListAdapter<Post, FeedAdapter.PostViewHolder>(PostDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = getItem(position)
        holder.bind(post)
    }

    inner class PostViewHolder(private val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(post: Post) {
            binding.tvUsername.text = post.userName
            binding.tvLikeCount.text = "${post.likeCount} likes"

            //loading image
            Glide.with(binding.root).load(post.postImage).into(binding.ivPostImage)

            //update like btn
            val icon = if (post.isLikedByCurrentUser) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
            binding.btnLike.setImageResource(icon)

            binding.btnLike.setOnClickListener {
                onLikeClick(post)
            }
        }
    }

    class PostDiffCallback : DiffUtil.ItemCallback<Post>() {
        override fun areItemsTheSame(oldItem: Post, newItem: Post) = oldItem.postId == newItem.postId
        override fun areContentsTheSame(oldItem: Post, newItem: Post) = oldItem == newItem
    }
}
