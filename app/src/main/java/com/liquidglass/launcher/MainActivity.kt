
package com.liquidglass.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LiquidGlassHome()
        }
    }
}

@Composable
fun LiquidGlassHome() {
    val white = Color.White

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF182B46),
                        Color(0xFF101827),
                        Color(0xFF05080F)
                    )
                )
            )
            .padding(22.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(65.dp))

            Text(
                text = "MONDAY, DECEMBER 1",
                color = white.copy(alpha = 0.7f),
                fontSize = 12.sp,
                letterSpacing = 3.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "09:41",
                color = white,
                fontSize = 76.sp,
                fontWeight = FontWeight.Light
            )

            Text(
                text = "Liquid Glass Launcher",
                color = white.copy(alpha = 0.8f),
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(65.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        white.copy(alpha = 0.12f),
                        RoundedCornerShape(28.dp)
                    )
                    .padding(18.dp)
            ) {
                Text(
                    text = "⌕   Search your apps...",
                    color = white.copy(alpha = 0.75f),
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "FAVOURITES",
                color = white.copy(alpha = 0.6f),
                fontSize = 11.sp,
                letterSpacing = 3.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        white.copy(alpha = 0.12f),
                        RoundedCornerShape(30.dp)
                    )
                    .padding(vertical = 22.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppIcon("☎", "Phone")
                AppIcon("✉", "Messages")
                AppIcon("◎", "Browser")
                AppIcon("⚙", "Settings")
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "LIQUID GLASS  •  VERSION 1.0",
                color = white.copy(alpha = 0.4f),
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun AppIcon(symbol: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .background(
                    Color.White.copy(alpha = 0.17f),
                    RoundedCornerShape(18.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = symbol,
                color = Color.White,
                fontSize = 25.sp
            )
        }

        Spacer(modifier = Modifier.height(7.dp))

        Text(
            text = label,
            color = Color.White.copy(alpha = 0.85f),
            fontSize = 10.sp
        )
    }
}
