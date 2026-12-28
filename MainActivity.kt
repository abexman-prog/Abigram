
package com.abigram.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AbigramApp()
        }
    }
}

private val Black = Color(0xFF101014)
private val Purple = Color(0xFF8957FF)
private val White = Color.White

@Composable
fun AbigramApp() {
    var selectedTab by remember { mutableStateOf("Home") }
    var newPost by remember { mutableStateOf("") }
    var posts by remember {
        mutableStateOf(listOf("Welcome to Abigram!"))
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Black)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Abigram",
                    color = Purple,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("⚙", color = White, fontSize = 25.sp)
            }

            when (selectedTab) {
                "Home" -> {
                    LazyColumn(
                        modifier = Modifier.weight(1f).padding(14.dp)
                    ) {
                        item {
                            Text("Stories", color = White, fontSize = 20.sp)
                            Row(
                                modifier = Modifier.padding(vertical = 15.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                listOf("You", "Abi", "Alex", "Sam").forEach {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Box(
                                            modifier = Modifier
                                                .size(55.dp)
                                                .background(Purple, CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(it.take(1), color = White)
                                        }
                                        Text(it, color = White, fontSize = 12.sp)
                                    }
                                }
                            }
                            HorizontalDivider(color = Color.DarkGray)
                            Spacer(Modifier.height(15.dp))
                        }

                        items(posts.size) { index ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 15.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFF22222A)
                                ),
                                shape = RoundedCornerShape(15.dp)
                            ) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(
                                        "Abigram user",
                                        color = Purple,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    Text(posts[index], color = White, fontSize = 17.sp)
                                    Spacer(Modifier.height(15.dp))
                                    Text("♡ Like       Comment       Share",
                                        color = White)
                                }
                            }
                        }
                    }
                }

                "Create" -> {
                    Column(
                        modifier = Modifier.weight(1f).padding(20.dp)
                    ) {
                        Text("Create a post", color = White, fontSize = 24.sp)
                        Spacer(Modifier.height(20.dp))
                        OutlinedTextField(
                            value = newPost,
                            onValueChange = { newPost = it },
                            label = { Text("What's happening?") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(15.dp))
                        Button(
                            onClick = {
                                if (newPost.isNotBlank()) {
                                    posts = listOf(newPost) + posts
                                    newPost = ""
                                    selectedTab = "Home"
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Purple
                            )
                        ) {
                            Text("Publish post")
                        }
                    }
                }

                else -> {
                    Column(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(selectedTab, color = Purple, fontSize = 26.sp)
                        Text("Welcome to Abigram $selectedTab",
                            color = White)
                    }
                }
            }

            HorizontalDivider(color = Color.DarkGray)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF19191F))
                    .padding(vertical = 15.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                listOf("Home", "Search", "Create", "Chat", "Profile")
                    .forEach { tab ->
                        TextButton(onClick = { selectedTab = tab }) {
                            Text(
                                tab,
                                color = if (selectedTab == tab) Purple else White,
                                fontWeight = if (selectedTab == tab)
                                    FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
            }
        }
    }
}
