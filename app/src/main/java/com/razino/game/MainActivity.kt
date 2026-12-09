package com.razino.game

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF09071B)
private val Panel = Color(0xFF17112F)
private val Panel2 = Color(0xFF211744)
private val Violet = Color(0xFF7C22F5)
private val Purple = Color(0xFF4A16C8)
private val Gold = Color(0xFFFFC83D)
private val Muted = Color(0xFFB7A9D9)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(9, 7, 27)
        window.navigationBarColor = android.graphics.Color.rgb(9, 7, 27)
        setContent { RazinoApp() }
    }
}

private enum class Screen { HOME, GAME, SCORES, SAVED }

@Composable
private fun RazinoApp() {
    var screen by remember { mutableStateOf(Screen.HOME) }
    var showSetup by remember { mutableStateOf(false) }
    var showModerator by remember { mutableStateOf(false) }
    var players by remember { mutableStateOf(listOf("علی", "محمد", "رضا", "سینا")) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Night, surface = Panel, primary = Violet,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFF100A2B), Night, Color(0xFF080615)))
            )
        ) {
            Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 14.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text("RAZINO", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                        letterSpacing = 4.sp)
                    Surface(color = Panel2, shape = CircleShape,
                        modifier = Modifier.border(1.dp, Violet.copy(alpha = .55f), CircleShape)) {
                        Text("بیرون ماجرا", Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                            color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    Icon(Icons.Default.Settings, null, tint = Muted,
                        modifier = Modifier.clickable { showModerator = true })
                }
                Spacer(Modifier.height(12.dp))
                when (screen) {
                    Screen.HOME -> HomeScreen(
                        onStart = { showSetup = true },
                        onSaved = { screen = Screen.SAVED },
                        onScores = { screen = Screen.SCORES }
                    )
                    Screen.GAME -> GameScreen(players, onModerator = { showModerator = true },
                        onHome = { screen = Screen.HOME })
                    Screen.SCORES -> ScoresScreen(players)
                    Screen.SAVED -> SavedScreen(onResume = { screen = Screen.GAME })
                }
                Spacer(Modifier.weight(1f))
                if (screen != Screen.GAME) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        BottomItem("خانه", Icons.Default.Home, screen == Screen.HOME) { screen = Screen.HOME }
                        BottomItem("امتیازها", Icons.Default.EmojiEvents, screen == Screen.SCORES) { screen = Screen.SCORES }
                        BottomItem("ذخیره‌شده‌ها", Icons.Default.Bookmarks, screen == Screen.SAVED) { screen = Screen.SAVED }
                    }
                }
            }
            if (showSetup) {
                SetupDialog(players, onPlayers = { players = it }, onDismiss = { showSetup = false }) {
                    showSetup = false
                    screen = Screen.GAME
                }
            }
            if (showModerator) {
                ModeratorDialog(players, onPlayers = { players = it }, onDismiss = { showModerator = false })
            }
        }
    }
}

@Composable
private fun HomeScreen(onStart: () -> Unit, onSaved: () -> Unit, onScores: () -> Unit) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(18.dp))
        Box(
            Modifier.fillMaxWidth().height(255.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFF382078), Color(0xFF140D35), Night)))
                .border(1.dp, Violet.copy(alpha = .8f), RoundedCornerShape(28.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(116.dp).clip(CircleShape)
                    .background(Brush.radialGradient(listOf(Color(0xFFFFE6B8), Color(0xFFB69AFB), Color(0xFF4C2699)))),
                    contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.DarkMode, null, tint = Color(0xFF35205F), modifier = Modifier.size(66.dp))
                }
                Spacer(Modifier.height(12.dp))
                Text("بیرون ماجرا", fontSize = 36.sp, fontWeight = FontWeight.Black,
                    color = Color.White, textAlign = TextAlign.Center)
                Text("Razino", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp)
                Text("Play • Think • Enjoy", color = Muted, fontSize = 10.sp)
            }
        }
        Spacer(Modifier.height(22.dp))
        NeonButton("شروع بازی", Icons.Default.PlayArrow, Modifier.fillMaxWidth(), onStart)
        Spacer(Modifier.height(10.dp))
        NeonButton("بازی‌های ذخیره‌شده", Icons.Default.FormatListBulleted,
            Modifier.fillMaxWidth(), onSaved, secondary = true)
        Spacer(Modifier.height(14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SmallTile("جدول امتیازها", Icons.Default.EmojiEvents, Modifier.weight(1f), onScores)
            SmallTile("آموزش بازی", Icons.Default.MenuBook, Modifier.weight(1f)) {}
            SmallTile("درباره بازی", Icons.Default.Star, Modifier.weight(1f)) {}
        }
    }
}

@Composable
private fun GameScreen(players: List<String>, onModerator: () -> Unit, onHome: () -> Unit) {
    var seconds by remember { mutableIntStateOf(105) }
    var reveal by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Text("●  ${players.size} / 10", color = Color.White, fontWeight = FontWeight.Bold)
            Text("دور ۱ از ۵", color = Gold, fontWeight = FontWeight.Bold)
            Text("◷  ${seconds / 60}:${(seconds % 60).toString().padStart(2, '0')}",
                color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(18.dp))
        NeonPanel(Modifier.fillMaxWidth()) {
            Text("نوبت بازیکن:", color = Muted, fontSize = 14.sp)
            Text(players.firstOrNull() ?: "بازیکن", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.height(22.dp))
        Box(Modifier.size(width = 210.dp, height = 265.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF5123A9), Color(0xFF1B1248), Color(0xFF3B1A82))))
            .border(2.dp, Color(0xFFB58BFF), RoundedCornerShape(22.dp))
            .clickable { reveal = !reveal }, contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(if (reveal) "کلمه مخفی" else "؟", color = Color.White, fontSize = 74.sp,
                    fontWeight = FontWeight.Black)
                Text(if (reveal) "شیرینی" else "برای مشاهده لمس کنید", color = Muted, fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(22.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            NeonButton("مدیریت گرداننده", Icons.Default.Security, Modifier.weight(1f), onModerator, secondary = true)
            NeonButton("لغو این دور", Icons.Default.Refresh, Modifier.weight(1f), onHome)
        }
    }
}

@Composable
private fun ScoresScreen(players: List<String>) {
    Column {
        Text("جدول امتیازها", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.height(14.dp))
        NeonPanel(Modifier.fillMaxWidth()) {
            (players + "امیر").forEachIndexed { index, name ->
                Row(Modifier.fillMaxWidth().padding(vertical = 9.dp),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("${index + 1}.  $name", color = if (name == "امیر") Color(0xFFFF637B) else Color.White)
                    Text("${12 - index * 2}", color = Gold, fontWeight = FontWeight.Bold)
                }
                if (index != players.size) HorizontalDivider(color = Violet.copy(alpha = .25f))
            }
        }
    }
}

@Composable
private fun SavedScreen(onResume: () -> Unit) {
    Column {
        Text("بازی‌های ذخیره‌شده", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.height(16.dp))
        NeonPanel(Modifier.fillMaxWidth()) {
            Text("بازی دوستان", color = Color.White, fontWeight = FontWeight.Bold)
            Text("۴ بازیکن • دور ۲", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(10.dp))
            NeonButton("ادامه بازی", Icons.Default.PlayArrow, Modifier.fillMaxWidth(), onResume)
        }
    }
}

@Composable
private fun SetupDialog(players: List<String>, onPlayers: (List<String>) -> Unit,
                        onDismiss: () -> Unit, onStart: () -> Unit) {
    var name by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Panel,
        title = { Text("آماده‌سازی بازی", color = Gold, fontWeight = FontWeight.Bold) },
        text = {
            Column {
                Text("بازیکنان (${players.size}/10)", color = Muted)
                players.forEach { Text("•  $it", color = Color.White, modifier = Modifier.padding(vertical = 3.dp)) }
                OutlinedTextField(value = name, onValueChange = { name = it },
                    label = { Text("نام بازیکن جدید") }, singleLine = true)
                TextButton(onClick = {
                    if (name.isNotBlank() && players.size < 10) {
                        onPlayers(players + name.trim()); name = ""
                    }
                }) { Text("افزودن بازیکن") }
            }
        },
        confirmButton = { TextButton(onClick = onStart) { Text("شروع", color = Gold) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("انصراف", color = Muted) } }
    )
}

@Composable
private fun ModeratorDialog(players: List<String>, onPlayers: (List<String>) -> Unit, onDismiss: () -> Unit) {
    var pin by remember { mutableStateOf("") }
    var authenticated by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(setOf<String>()) }
    AlertDialog(
        onDismissRequest = onDismiss, containerColor = Panel,
        title = { Text("مدیریت گرداننده", color = Gold, fontWeight = FontWeight.Bold) },
        text = {
            Column {
                if (!authenticated) {
                    Text("برای انجام عملیات، رمز دو رقمی را وارد کنید.", color = Muted)
                    OutlinedTextField(value = pin, onValueChange = { pin = it.take(2).filter(Char::isDigit) },
                        label = { Text("رمز گرداننده") }, singleLine = true)
                } else {
                    Text("حذف بازیکن", color = Color.White, fontWeight = FontWeight.Bold)
                    players.forEach { player ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = player in selected, onCheckedChange = {
                                selected = if (it) selected + player else selected - player
                            })
                            Text(player, color = Color.White)
                        }
                    }
                    TextButton(onClick = { onPlayers(players.filterNot { it in selected }); selected = emptySet() }) {
                        Text("حذف انتخاب‌شده‌ها", color = Color(0xFFFF536D))
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (authenticated) onDismiss()
                else if (pin.length == 2) authenticated = true
            }) { Text(if (authenticated) "بستن" else "تأیید", color = Gold) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("انصراف", color = Muted) } }
    )
}

@Composable
private fun NeonPanel(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier.clip(RoundedCornerShape(20.dp))
        .background(Brush.verticalGradient(listOf(Panel2, Panel)))
        .border(1.dp, Violet.copy(alpha = .65f), RoundedCornerShape(20.dp))
        .padding(16.dp), content = content)
}

@Composable
private fun NeonButton(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector,
                       modifier: Modifier = Modifier, onClick: () -> Unit, secondary: Boolean = false) {
    Row(modifier.height(58.dp).clip(RoundedCornerShape(17.dp))
        .background(if (secondary) Brush.horizontalGradient(listOf(Panel2, Color(0xFF21153F)))
            else Brush.horizontalGradient(listOf(Color(0xFF8A22F8), Color(0xFF4A12C8))))
        .border(1.dp, if (secondary) Violet.copy(alpha = .45f) else Color(0xFFB37BFF).copy(alpha = .6f),
            RoundedCornerShape(17.dp))
        .clickable(onClick = onClick).padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
        Icon(icon, null, tint = Color.White, modifier = Modifier.size(23.dp))
        Spacer(Modifier.width(10.dp))
        Text(label, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}

@Composable
private fun SmallTile(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector,
                      modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(modifier.height(88.dp).clip(RoundedCornerShape(17.dp))
        .background(Panel).border(1.dp, Violet.copy(alpha = .3f), RoundedCornerShape(17.dp))
        .clickable(onClick = onClick).padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Icon(icon, null, tint = Gold, modifier = Modifier.size(25.dp))
        Spacer(Modifier.height(5.dp))
        Text(label, color = Color.White, fontSize = 11.sp, textAlign = TextAlign.Center)
    }
}

@Composable
private fun BottomItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector,
                       selected: Boolean, onClick: () -> Unit) {
    Column(Modifier.clickable(onClick = onClick).padding(7.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, tint = if (selected) Gold else Muted)
        Text(label, color = if (selected) Gold else Muted, fontSize = 10.sp)
    }
}
