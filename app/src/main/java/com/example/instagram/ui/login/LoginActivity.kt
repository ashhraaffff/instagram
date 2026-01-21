package com.example.instagram.ui.login

import android.R.attr.onClick
import android.R.attr.value
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.instagram.R
import com.example.instagram.databinding.ActivityLoginBinding
import com.example.instagram.ui.app.ActivityTheme
import com.example.instagram.ui.feed.FeedActivity

class LoginActivity : ComponentActivity() {
    private lateinit var binding: ActivityLoginBinding



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        binding = ActivityLoginBinding.inflate(layoutInflater)
//        setContentView(binding.root)

        setContent {
            ActivityTheme()  {
                LoginScreen()
            }
        }
    }



    @Preview
    @Composable
    fun LoginScreen() {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.instagram_transparent),
                    contentDescription = "Instagram logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .padding(bottom = 10.dp)
                )

                var email by rememberSaveable() { mutableStateOf("") }
                OutlinedTextField(
                    modifier = Modifier.padding(10.dp),
                    value = email,
                    label = {Text("Email")},
                    shape = RoundedCornerShape(12.dp),
                    onValueChange = { email = it }
                )

                var pass by rememberSaveable() { mutableStateOf("") }
                OutlinedTextField(
                    modifier = Modifier.padding(10.dp),
                    value = pass,
                    label = {Text("Password")},
                    visualTransformation = PasswordVisualTransformation(),
                    shape = RoundedCornerShape(12.dp),
                    onValueChange = { pass = it }
                )


                val context = LocalContext.current
                val sharedPref = context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
                if (sharedPref.getBoolean("IS_LOGGED_IN", false)) {
                    navigateToFeed()
                }

                androidx.compose.material3.Button(
                    onClick = {
                        //check if already logged in
                        if (email == "ashraf@meesho.com" && pass == "password123") {
                            //save session
                            sharedPref.edit().putBoolean("IS_LOGGED_IN", true).apply()
                            navigateToFeed()
                        } else {
                            // Error handling
                            Toast.makeText(context, "Invalid credentials. Please try again.", Toast.LENGTH_SHORT).show()

                        }
                    },
                    modifier = Modifier.padding(5.dp),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Text ("Submit")
                }

            }
        }

    }



    private fun navigateToFeed() {
        startActivity(Intent(this, FeedActivity::class.java))
        finish()
    }
}


