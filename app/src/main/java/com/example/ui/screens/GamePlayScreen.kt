package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.GameItem
import com.example.data.formatRupiah
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

@Composable
fun GamePlayScreen(
    game: GameItem,
    currentBalance: Long,
    onBackToLobby: () -> Unit,
    onLogout: () -> Unit,
    onSpin: (Long, Long) -> Unit, // cost, win
    onShowToast: (String) -> Unit
) {
    var showExitMenu by remember { mutableStateOf(false) }
    var reel1 by remember { mutableStateOf("🀄") }
    var reel2 by remember { mutableStateOf("🐉") }
    var reel3 by remember { mutableStateOf("🪙") }
    var resultText by remember { mutableStateOf("Cloud Gaming Langsung Siap Dimainkan") }
    var isSpinning by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    val slotIcons = listOf("🀄", "🐉", "🪙", "💎", "7️⃣", "👑", "⚡")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050B16))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            // Game Top HUD
            Surface(
                color = Color(0xFF0F294A),
                border = BorderStroke(2.dp, Color(0xFFFACC15)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFF0284C7)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Default.Cloud, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
                                Text("CLOUD LIVE", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Black)
                            }
                        }
                        Text(
                            text = game.title,
                            color = Color(0xFFFDE047),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            maxLines = 1
                        )
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color(0xFF0F172A),
                            border = BorderStroke(1.dp, Color(0xFF38BDF8).copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "📶 SG-01 • 14ms • 60 FPS",
                                color = Color(0xFF7DD3FC),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color(0xFF0F172A),
                            border = BorderStroke(1.5.dp, Color(0xFFFACC15))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = Color(0xFFFACC15), modifier = Modifier.size(16.dp))
                                Text(formatRupiah(currentBalance), color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Black)
                            }
                        }

                        Box {
                            Button(
                                onClick = { showExitMenu = !showExitMenu },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                                shape = RoundedCornerShape(999.dp),
                                border = BorderStroke(1.5.dp, Color(0xFFFECACA)),
                                modifier = Modifier.height(36.dp)
                            ) {
                                Icon(Icons.Default.Menu, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("MENU", fontSize = 11.sp, fontWeight = FontWeight.Black)
                            }

                            DropdownMenu(
                                expanded = showExitMenu,
                                onDismissRequest = { showExitMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = {
                                        Column {
                                            Text("Keluar ke Lobby", fontWeight = FontWeight.Bold, color = Color.Black)
                                            Text("Pilih permainan lain", fontSize = 10.sp, color = Color.Gray)
                                        }
                                    },
                                    leadingIcon = { Icon(Icons.Default.MeetingRoom, contentDescription = null, tint = Color(0xFF0284C7)) },
                                    onClick = {
                                        showExitMenu = false
                                        onBackToLobby()
                                    }
                                )
                                DropdownMenuItem(
                                    text = {
                                        Column {
                                            Text("Exit ke Login", fontWeight = FontWeight.Bold, color = Color(0xFFB91C1C))
                                            Text("Keluar dari akun", fontSize = 10.sp, color = Color.Gray)
                                        }
                                    },
                                    leadingIcon = { Icon(Icons.Default.Logout, contentDescription = null, tint = Color(0xFFB91C1C)) },
                                    onClick = {
                                        showExitMenu = false
                                        onLogout()
                                    }
                                )
                            }
                        }
                    }
                }
            }

            // Game Stage Body (Interactive Cloud Slot Simulator)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(Color(0xFF132C52), Color(0xFF060D1A))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF102A4C)),
                    border = BorderStroke(3.dp, Color(0xFFFACC15)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "☁️ CLOUD ENGINE • ${game.provider.uppercase()}",
                            color = Color(0xFF7DD3FC),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = game.title,
                            color = Color(0xFFFDE047),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = resultText,
                            color = Color(0xFFE2E8F0),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF040B14), RoundedCornerShape(16.dp))
                                .border(2.dp, Color(0xFF38BDF8), RoundedCornerShape(16.dp))
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            ReelCell(reel1, Modifier.weight(1f))
                            ReelCell(reel2, Modifier.weight(1f))
                            ReelCell(reel3, Modifier.weight(1f))
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Taruhan Spin: Rp 10.000",
                            color = Color(0xFF4ADE80),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = {
                                    if (isSpinning) return@Button
                                    val bet = 10000L
                                    if (currentBalance < bet) {
                                        onShowToast("Saldo tidak cukup untuk spin! Top up di Lobby.")
                                        return@Button
                                    }

                                    isSpinning = true
                                    resultText = "Memutar Reel Cloud..."

                                    coroutineScope.launch {
                                        for (i in 1..8) {
                                            reel1 = slotIcons.random()
                                            reel2 = slotIcons.random()
                                            reel3 = slotIcons.random()
                                            delay(80)
                                        }

                                        val r1 = slotIcons.random()
                                        val r2 = if (Random.nextFloat() < 0.3f) r1 else slotIcons.random()
                                        val r3 = if (r1 == r2 && Random.nextFloat() < 0.4f) r1 else slotIcons.random()

                                        reel1 = r1
                                        reel2 = r2
                                        reel3 = r3

                                        var win = 0L
                                        if (r1 == r2 && r2 == r3) {
                                            win = 100000L
                                            resultText = "JACKPOT! Menang +${formatRupiah(win)}"
                                        } else if (r1 == r2 || r2 == r3 || r1 == r3) {
                                            win = 20000L
                                            resultText = "Menang +${formatRupiah(win)}!"
                                        } else {
                                            resultText = "Coba lagi! (-Rp 10.000)"
                                        }

                                        onSpin(bet, win)
                                        isSpinning = false
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A)),
                                shape = RoundedCornerShape(999.dp),
                                border = BorderStroke(2.dp, Color(0xFFFEF9C3)),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.White)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (isSpinning) "SPINNING..." else "SPIN (Rp 10K)", color = Color.White, fontWeight = FontWeight.Black, fontSize = 14.sp)
                            }

                            Button(
                                onClick = onBackToLobby,
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                                shape = RoundedCornerShape(999.dp),
                                border = BorderStroke(2.dp, Color(0xFFFECACA)),
                                modifier = Modifier.height(50.dp)
                            ) {
                                Icon(Icons.Default.ExitToApp, contentDescription = null, tint = Color.White)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("LOBBY", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReelCell(symbol: String, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFF0F172A),
        border = BorderStroke(1.5.dp, Color(0xFFFDE047)),
        modifier = modifier.height(84.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(symbol, fontSize = 38.sp)
        }
    }
}
