package com.example.stateapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CounterApp()
                        ColorToggleBox()
                        ProfileCard()
                    }
                }
            }
        }
    }
}

/* ----------------- 1. Counter Plus-Minus ----------------- */
@Composable
fun CounterApp() {
    var count by remember { mutableStateOf(0) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Counter: $count",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { if (count > 0) count-- }) {
                Text(text = "–")
            }
            Button(onClick = { count++ }) {
                Text(text = "+")
            }
        }
    }
}

/* ----------------- 2. Toggle Warna ----------------- */
@Composable
fun ColorToggleBox() {
    var isRed by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .size(200.dp)
            .background(if (isRed) Color.Red else Color.Green)
            .clickable { isRed = !isRed },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (isRed) "Merah" else "Hijau",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

/* ----------------- 3. Profile Card ----------------- */
@Composable
fun ProfileCard() {
    var isFollowed by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        // Gambar dari drawable (profile.png)
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Foto Profil",
            modifier = Modifier
                .size(100.dp)
                .background(Color.Gray, CircleShape),
            contentScale = ContentScale.Crop
        )

        Text(
            text = "Gladys",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Mahasiswa Teknik Informatika.",
            fontSize = 14.sp
        )

        Button(onClick = { isFollowed = !isFollowed }) {
            Text(text = if (isFollowed) "Unfollow" else "Follow")
        }

        Text(
            text = if (isFollowed) "Anda mengikuti akun ini"
            else "Anda belum mengikuti akun ini"
        )
    }
}
