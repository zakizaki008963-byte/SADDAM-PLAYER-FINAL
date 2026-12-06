package com.saddam.player

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SaddamTheme {
                SaddamMainScreen()
            }
        }
    }
}

val DarkNavy = Color(0xFF0A1128)
val RoyalGold = Color(0xFFD4AF37)
val DarkerNavy = Color(0xFF141E30)
val TextWhite = Color(0xFFFFFFFF)
val TextGray = Color(0xFFB0B0B0)

@Composable
fun SaddamTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = RoyalGold,
            background = DarkNavy,
            surface = DarkNavy,
            onPrimary = DarkNavy,
            onBackground = TextWhite
        ),
        content = content
    )
}

@Composable
fun SaddamMainScreen() {
    var selectedScreen by remember { mutableStateOf("Home") }

    Row(modifier = Modifier.fillMaxSize().background(DarkNavy)) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .width(120.dp)
                .background(DarkerNavy)
                .padding(vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SADDAM\nPLAYER",
                color = RoyalGold,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.padding(bottom = 40.dp)
            )

            SidebarItem(Icons.Default.Home, "الرئيسية", selectedScreen == "Home") { selectedScreen = "Home" }
            Spacer(modifier = Modifier.height(24.dp))
            SidebarItem(Icons.Default.Star, "TV مباشر", selectedScreen == "TV") { selectedScreen = "TV" }
            Spacer(modifier = Modifier.height(24.dp))
            SidebarItem(Icons.Default.Search, "بحث", selectedScreen == "Search") { selectedScreen = "Search" }
            Spacer(modifier = Modifier.height(24.dp))
            SidebarItem(Icons.Default.Settings, "إعدادات", selectedScreen == "Settings") { selectedScreen = "Settings" }
        }

        Box(modifier = Modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
            Text(
                text = "مرحباً بك في SADDAM PLAYER\nالقسم الحالي: $selectedScreen",
                color = TextWhite,
                fontSize = 28.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun SidebarItem(icon: ImageVector, title: String, isSelected: Boolean, onClick: () -> Unit) {
    val color = if (isSelected) RoyalGold else TextGray
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }.padding(8.dp)
    ) {
        Icon(imageVector = icon, contentDescription = title, tint = color)
        Text(text = title, color = color, fontSize = 12.sp)
    }
}
