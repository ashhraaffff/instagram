package com.example.instagram.ui.feed

import android.R.attr.fontWeight
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowCircleLeft
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import coil.compose.rememberAsyncImagePainter
import com.example.instagram.data.model.Post
import com.example.instagram.databinding.ActivityFeedBinding
import com.example.instagram.ui.app.ActivityTheme
import com.example.instagram.ui.login.LoginActivity

class FeedActivity : ComponentActivity() {
//    private lateinit var binding: ActivityFeedBinding
    private val viewModel: FeedViewModel by viewModels()
    private lateinit var adapter: FeedAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        binding = ActivityFeedBinding.inflate(layoutInflater)
//        setContentView(binding.root)
          setContent {
              ActivityTheme {
                  Surface(
                      modifier = Modifier.fillMaxSize(),
                      color = colorScheme.background
                  ) {
                      FeedScreen(
                          viewModel = viewModel,
                          onLogout = { logout() }
                      )
                  }
              }

          }
    }

    private fun logout() {
        val sharedPref = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        sharedPref.edit().putBoolean("IS_LOGGED_IN", false).apply()
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

//        setupRecyclerView()
//
//        //observe data
//        viewModel.feed.observe(this) { posts ->
//            adapter.submitList(posts)
//        }

//    private fun setupRecyclerView() {
//        adapter = FeedAdapter { post ->
//            //handle likes
//            viewModel.onLikeClicked(post.postId, post.likeCount, post.isLikedByCurrentUser)
//        }
//        binding.rvFeed.layoutManager = LinearLayoutManager(this)
//        binding.rvFeed.adapter = adapter
//    }
}

@Composable
fun FeedScreen(
    viewModel: FeedViewModel,
    onLogout: () -> Unit
) {

    val posts by viewModel.feed.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    Scaffold(
        bottomBar = {
            FeedBottomBar(onLogout = onLogout)
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // 👈 VERY IMPORTANT
        ) {
            items(
                items = posts,
                key = { it.postId }
            ) { post ->
                PostItem(
                    post = post,
                    onLikeClick = {
                        viewModel.onLikeClicked(
                            post.postId,
                            post.likeCount,
                            post.isLikedByCurrentUser
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun FeedBottomBar(onLogout: () -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = {
                Icon(Icons.Default.Home, contentDescription = "Home")
            },
            label = {Text("Home")}
        )
        NavigationBarItem(
            selected = false,
            vsconClick = { },
            icon = {
                Icon(Icons.Default.PlayCircle, contentDescription = "Search")
            },
            label = {Text("Reels")}
        )
        NavigationBarItem(
            selected = false,
            onClick = onLogout,
            icon = {
                Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Profile")
            },
            label = {Text("Logout")}
        )
    }
}



@Composable
fun PostItem(post: Post, onLikeClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        shape = RoundedCornerShape(6.dp)
    ) {
        Column(modifier = Modifier
            .padding(4.dp)
            .background(Color.White)
        ) {

            Text(
                text = post.userName,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 5.dp, bottom = 5.dp)
            )

            Image(
                painter = rememberAsyncImagePainter(post.postImage),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(onClick = onLikeClick) {
                    Icon(
                        painter = painterResource(
                            id = if (post.isLikedByCurrentUser) {
                                android.R.drawable.btn_star_big_on
                            } else {
                                android.R.drawable.btn_star_big_off
                            }
                        ),
                        contentDescription = "Like",
                        modifier = Modifier.size(24.dp)
                    )
                }

                Text(
                    text = "${post.likeCount} likes",
                    modifier = Modifier.padding(start = 2.dp)
                )
            }
        }
    }
}

