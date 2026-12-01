
package com.liquidglass.launcher

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.BatteryManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LiquidGlassHome() }
    }
}

@Composable
fun LiquidGlassHome() {
    val context = LocalContext.current
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var battery by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        while (true) {
            now = System.currentTimeMillis()
            val bm = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
            battery = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY).coerceIn(0, 100)
            delay(1000)
        }
    }

    fun open(intent: Intent) {
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "This app isn't available", Toast.LENGTH_SHORT).show()
        } catch (_: Exception) {
            Toast.makeText(context, "Couldn't open that app", Toast.LENGTH_SHORT).show()
        }
    }

    fun webSearch() {
        val q = query.trim().ifEmpty { "Google" }
        open(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=" + Uri.encode(q))))
    }

    val glass = Brush.linearGradient(
        listOf(Color.White.copy(.29f), Color.White.copy(.08f), Color(0xFFB8F3FF).copy(.14f))
    )
    val outline = Color.White.copy(alpha = .38f)
    val shape = RoundedCornerShape(30.dp)

    Box(
        Modifier.fillMaxSize().background(
            Brush.verticalGradient(
                listOf(Color(0xFF52634A), Color(0xFF263A32), Color(0xFF111A20))
            )
        )
    ) {
        Box(Modifier.offset((-70).dp, 180.dp).size(260.dp).background(Color(0xFFB3C76C).copy(.28f), CircleShape))
        Box(Modifier.align(Alignment.CenterEnd).offset(95.dp, 20.dp).size(230.dp).background(Color(0xFF7AB8A8).copy(.25f), CircleShape))

        Column(
            Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()
                .padding(horizontal = 22.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(22.dp))

            Column(
                Modifier.fillMaxWidth().shadow(18.dp, shape).clip(shape)
                    .background(glass).border(BorderStroke(1.dp, outline), shape)
                    .padding(vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    SimpleDateFormat("h:mm", Locale.getDefault()).format(Date(now)),
                    color = Color.White, fontSize = 76.sp, fontWeight = FontWeight.Bold
                )
                Text(
                    SimpleDateFormat("EEE, MMMM d", Locale.getDefault()).format(Date(now)),
                    color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold
                )
                Text("☾   Your day, beautifully in view", color = Color.White.copy(.9f), fontSize = 14.sp)
            }

            Spacer(Modifier.height(18.dp))

            Row(
                Modifier.fillMaxWidth().shadow(18.dp, shape).clip(shape)
                    .background(glass).border(BorderStroke(1.dp, outline), shape).padding(15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier.size(82.dp).clip(RoundedCornerShape(18.dp))
                        .background(Brush.linearGradient(listOf(Color(0xFFB77C4C), Color(0xFF554334)))),
                    contentAlignment = Alignment.Center
                ) {
                    Text("♫", color = Color.White, fontSize = 42.sp)
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text("Your music", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Text("Open your music player", color = Color.White.copy(.8f), fontSize = 12.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "▶   PLAY MUSIC", color = Color.White, fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable {
                            open(Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_MUSIC))
                        }.padding(4.dp)
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppTile("✉", "Messages", Modifier.weight(1f)) {
                    open(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_MESSAGING))
                }
                AppTile("▣", "Camera", Modifier.weight(1f)) {
                    open(Intent("android.media.action.IMAGE_CAPTURE"))
                }
                Column(
                    Modifier.weight(2f).height(88.dp).shadow(16.dp, RoundedCornerShape(24.dp))
                        .clip(RoundedCornerShape(24.dp)).background(glass)
                        .border(1.dp, outline, RoundedCornerShape(24.dp))
                        .clickable { open(Intent(android.provider.Settings.ACTION_BATTERY_SAVER_SETTINGS)) }
                        .padding(12.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("ϟ  $battery%", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("BATTERY", color = Color.White.copy(.75f), fontSize = 10.sp, letterSpacing = 2.sp)
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AppTile("♪", "Music", Modifier.weight(1f)) {
                    open(Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_MUSIC))
                }
                AppTile("◎", "Browser", Modifier.weight(1f)) {
                    open(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")))
                }
                AppTile("⚙", "Settings", Modifier.weight(1f)) {
                    open(Intent(android.provider.Settings.ACTION_SETTINGS))
                }
                AppTile("▦", "Apps", Modifier.weight(1f)) {
                    open(Intent(Intent.ACTION_ALL_APPS))
                }
            }

            Spacer(Modifier.height(14.dp))

            Row(
                Modifier.fillMaxWidth().shadow(16.dp, shape).clip(shape)
                    .background(glass).border(BorderStroke(1.dp, outline), shape)
                    .clickable { webSearch() }.padding(horizontal = 18.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("⌕", color = Color.White, fontSize = 25.sp)
                Spacer(Modifier.width(10.dp))
                BasicTextField(
                    query,
                    { query = it },
                    Modifier.weight(1f),
                    singleLine = true,
                    textStyle = TextStyle(color = Color.White, fontSize = 15.sp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { webSearch() }),
                    decorationBox = { inner ->
                        Box {
                            if (query.isEmpty()) Text("Smart search", color = Color.White.copy(.85f), fontSize = 15.sp)
                            inner()
                        }
                    }
                )
                Text("GO", color = Color.White, fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { webSearch() }.padding(6.dp))
            }

            Spacer(Modifier.height(14.dp))

            Row(
                Modifier.fillMaxWidth().shadow(18.dp, RoundedCornerShape(40.dp))
                    .clip(RoundedCornerShape(40.dp)).background(glass)
                    .border(BorderStroke(1.dp, outline), RoundedCornerShape(40.dp))
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                DockItem("☎") { open(Intent(Intent.ACTION_DIAL)) }
                DockItem("✉") { open(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_MESSAGING)) }
                DockItem("◎") { open(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))) }
                DockItem("⚙") { open(Intent(android.provider.Settings.ACTION_SETTINGS)) }
            }
        }
    }
}

@Composable
private fun AppTile(icon: String, label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier.height(92.dp).shadow(14.dp, RoundedCornerShape(23.dp))
            .clip(RoundedCornerShape(23.dp))
            .background(Brush.linearGradient(listOf(Color.White.copy(.26f), Color.White.copy(.08f))))
            .border(1.dp, Color.White.copy(.32f), RoundedCornerShape(23.dp))
            .clickable(onClick = onClick).padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(icon, color = Color.White, fontSize = 28.sp)
        Text(label, color = Color.White, fontSize = 11.sp)
    }
}

@Composable
private fun DockItem(icon: String, onClick: () -> Unit) {
    Box(
        Modifier.size(58.dp).clip(CircleShape)
            .background(Color.White.copy(.16f)).clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(icon, color = Color.White, fontSize = 28.sp)
    }
}
