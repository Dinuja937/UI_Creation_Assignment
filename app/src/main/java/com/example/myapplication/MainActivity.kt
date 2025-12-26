package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                UI_App()
            }
        }
    }
}

@Composable
fun UI_App() {

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(R.drawable.background),
            contentDescription = "Background Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, end = 16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            repeat(4) { index ->
                Box(
                    modifier = Modifier
                        .size(40.dp, 4.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (index == 0) Color(0xFFFFC107) else Color.LightGray
                        )
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(24.dp)
                .padding(bottom = 90.dp)
        ) {

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFFFFC107))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "TECH",
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "The Future of Urban Living",
                fontSize = 32.sp,
                color = Color.White,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.ic_user),
                    contentDescription = "User Icon",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Sarah Chen", color = Color.LightGray)

                Spacer(modifier = Modifier.width(16.dp))

                Image(
                    painter = painterResource(R.drawable.ic_clock),
                    contentDescription = "Time Icon",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("8 min read", color = Color.LightGray)
            }

        }

        NavigationBar(
            containerColor = Color.Black,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .height(80.dp)
        ) {
            NavigationBarItem(
                selected = true,
                onClick = {},
                icon = {
                    Image(
                        painter = painterResource(R.drawable.ic_news),
                        contentDescription = "News Icon",
                        modifier = Modifier.size(28.dp)
                    )
                },
                label = { Text("NEWS", color = Color.White) }
            )

            NavigationBarItem(
                selected = false,
                onClick = {},
                icon = {
                    Image(
                        painter = painterResource(R.drawable.ic_promos),
                        contentDescription = "Promos Icon",
                        modifier = Modifier.size(28.dp)
                    )
                },
                label = { Text("PROMOS", color = Color.White) }
            )

            NavigationBarItem(
                selected = false,
                onClick = {},
                icon = {
                    Image(
                        painter = painterResource(R.drawable.ic_settings),
                        contentDescription = "Settings Icon",
                        modifier = Modifier.size(28.dp)
                    )
                },
                label = { Text("SETTINGS", color = Color.White) }
            )
        }

    }
}
