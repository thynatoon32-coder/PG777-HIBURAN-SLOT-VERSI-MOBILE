package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.GameCatalog
import com.example.data.GameItem
import com.example.data.UserAccount
import com.example.data.formatRupiah
import com.example.ui.components.SnowCanvas

@Composable
fun LobbyScreen(
    currentUser: UserAccount,
    currentBalance: Long,
    onLogout: () -> Unit,
    onLaunchGame: (GameItem) -> Unit,
    onQuickClaim: () -> Unit,
    onDailyGift: () -> Unit,
    onPromoClaim: () -> Unit,
    onDeposit: () -> Unit,
    onWithdraw: () -> Unit,
    onOpenTransfer: () -> Unit,
    onOpenTransactions: () -> Unit,
    onOpenLuckySpin: () -> Unit,
    onShowToast: (String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("populer") }
    var selectedGame by remember { mutableStateOf(GameCatalog.games.first()) }
    var showDetailsDialog by remember { mutableStateOf(false) }

    val filteredGames = remember(selectedCategory) {
        when (selectedCategory) {
            "new" -> GameCatalog.games.filter { it.tag == "new" }
            "favorit" -> GameCatalog.games.filter { it.id in listOf(3, 202, 204) }
            "game" -> GameCatalog.games
            "bandar" -> GameCatalog.games.filter { it.title.contains("Mahjong", ignoreCase = true) }
            else -> GameCatalog.games
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF071426).copy(alpha = 0.85f),
                        Color(0xFF0D2342).copy(alpha = 0.85f),
                        Color(0xFF050D1A).copy(alpha = 0.95f)
                    )
                )
            )
    ) {
        AsyncImage(
            model = "https://ik.imagekit.io/lljy9te3w/download(1)_VBLBPHxzd.png",
            contentDescription = "Winter Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF071426).copy(alpha = 0.35f))
        )

        SnowCanvas()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            // Top Bar matching reference image
            Surface(
                color = Color.Transparent,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color(0xFF103056).copy(alpha = 0.9f),
                            border = BorderStroke(2.dp, Color(0xFFFACC15))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFFDE047),
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF451A03), modifier = Modifier.size(18.dp))
                                    }
                                }
                                Column {
                                    Text(currentUser.username, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Black, maxLines = 1)
                                    Text("ID: ${currentUser.id}", color = Color(0xFFE2E8F0), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color(0xFF103056).copy(alpha = 0.9f),
                            border = BorderStroke(2.dp, Color(0xFFFACC15))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFEAB308),
                                    modifier = Modifier.size(26.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text("$", color = Color(0xFF78350F), fontWeight = FontWeight.Black, fontSize = 13.sp)
                                    }
                                }
                                Text(formatRupiah(currentBalance), color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Black)
                                IconButton(
                                    onClick = onQuickClaim,
                                    modifier = Modifier.size(26.dp)
                                ) {
                                    Surface(shape = CircleShape, color = Color(0xFF16A34A), border = BorderStroke(1.dp, Color.White)) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TopIconButton(icon = Icons.Default.Casino, label = "Putar", color = Color(0xFF2563EB), onClick = onOpenLuckySpin)
                        TopIconButton(icon = Icons.Default.Send, label = "Kirim", color = Color(0xFF059669), onClick = onOpenTransfer)
                        TopIconButton(icon = Icons.Default.CardGiftcard, label = "Inbox", color = Color(0xFFDB2777), badge = "1", onClick = { onShowToast("Inbox: 1 pesan bonus koin baru") })
                        TopIconButton(icon = Icons.Default.Event, label = "Event", color = Color(0xFFD97706), badge = "1", onClick = { onShowToast("Event Harian Tropis sedang berlangsung") })
                        TopIconButton(icon = Icons.Default.Notifications, label = "Hadiah", color = Color(0xFF7E22CE), onClick = onDailyGift)
                        TopIconButton(icon = Icons.Default.Receipt, label = "Transaksi", color = Color(0xFFCA8A04), onClick = onOpenTransactions)
                        TopIconButton(icon = Icons.Default.Logout, label = "Keluar", color = Color(0xFFB91C1C), onClick = onLogout)
                    }
                }
            }

            // Category Bar matching reference
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CategoryPill("⭐ Populer", selectedCategory == "populer") { selectedCategory = "populer" }
                    CategoryPill("⭐ New", selectedCategory == "new") { selectedCategory = "new" }
                    CategoryPill("💖 Favorite", selectedCategory == "favorit") { selectedCategory = "favorit" }
                    CategoryPill("🎮 Game", selectedCategory == "game") { selectedCategory = "game" }
                    CategoryPill("👤 Bandar & Poker", selectedCategory == "bandar") { selectedCategory = "bandar" }
                }

                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = Color(0xFF081934).copy(alpha = 0.9f),
                    border = BorderStroke(1.5.dp, Color(0xFF38BDF8))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF4ADE80))
                        )
                        Icon(Icons.Default.Cloud, contentDescription = null, tint = Color(0xFF7DD3FC), modifier = Modifier.size(14.dp))
                        Text("CLOUD GAMING LANGSUNG • 60 FPS", color = Color(0xFF7DD3FC), fontSize = 11.sp, fontWeight = FontWeight.Black)
                    }
                }
            }

            // Main Stage
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                Box(
                    modifier = Modifier
                        .width(220.dp)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.BottomStart
                ) {
                    AsyncImage(
                        model = "https://ik.imagekit.io/lljy9te3w/download_Q2zvu5gNT.png",
                        contentDescription = "Santa Girl Character",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxHeight()
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(5),
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filteredGames) { game ->
                            val isSelected = selectedGame.id == game.id
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                                border = BorderStroke(if (isSelected) 3.dp else 2.dp, if (isSelected) Color(0xFF38BDF8) else Color(0xFFFDE047)),
                                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                                modifier = Modifier
                                    .aspectRatio(0.92f)
                                    .clickable {
                                        selectedGame = game
                                        showDetailsDialog = true
                                    }
                            ) {
                                Box(modifier = Modifier.fillMaxSize()) {
                                    AsyncImage(
                                        model = game.imageUrl,
                                        contentDescription = game.title,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )

                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(
                                                Brush.verticalGradient(
                                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f)),
                                                    startY = 40f
                                                )
                                            )
                                    )

                                    if (game.badge != null) {
                                        Surface(
                                            shape = RoundedCornerShape(bottomEnd = 8.dp),
                                            color = Color(0xFFDC2626),
                                            modifier = Modifier.align(Alignment.TopStart)
                                        ) {
                                            Text(
                                                text = game.badge ?: "",
                                                color = Color.White,
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.Black,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = Color(0xFF0284C7).copy(alpha = 0.9f),
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(3.dp)
                                    ) {
                                        Text(
                                            text = "👤 ${game.players}",
                                            color = Color.White,
                                            fontSize = 7.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                        )
                                    }

                                    Column(
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .padding(4.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = game.title,
                                            color = Color.White,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Black,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = game.provider,
                                            color = Color(0xFFFDE047),
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Dock matching reference image exactly
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left: Live Chat & Promosi
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { onShowToast("Live Chat Customer Service aktif 24 jam") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFACC15)),
                            shape = RoundedCornerShape(999.dp),
                            border = BorderStroke(1.5.dp, Color.White),
                            modifier = Modifier.height(44.dp)
                        ) {
                            Icon(Icons.Default.HeadsetMic, contentDescription = null, tint = Color(0xFF1E1B4B), modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Live Chat", color = Color(0xFF1E1B4B), fontSize = 13.sp, fontWeight = FontWeight.Black)
                        }

                        Button(
                            onClick = onPromoClaim,
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB)),
                            shape = RoundedCornerShape(999.dp),
                            border = BorderStroke(1.5.dp, Color(0xFF93C5FD)),
                            modifier = Modifier.height(44.dp)
                        ) {
                            Icon(Icons.Default.Campaign, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Promosi", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Center: Navigation Dock (Beranda, Deposit, Withdraw, Profil)
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xFF1E40AF).copy(alpha = 0.95f),
                        border = BorderStroke(1.5.dp, Color(0xFF93C5FD))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            BottomNavItem(icon = Icons.Default.Home, label = "Beranda", active = true, onClick = {})
                            BottomNavItem(icon = Icons.Default.AccountBalanceWallet, label = "Deposit", active = false, onClick = onDeposit)
                            BottomNavItem(icon = Icons.Default.Sync, label = "Withdraw", active = false, onClick = onWithdraw)
                            BottomNavItem(icon = Icons.Default.Person, label = "Profil", active = false, onClick = { onShowToast("Profil: ${currentUser.username} | ID: ${currentUser.id}") })
                        }
                    }

                    // Right: Cloud Play Button
                    Button(
                        onClick = { onLaunchGame(selectedGame) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFDE047)),
                        shape = RoundedCornerShape(999.dp),
                        border = BorderStroke(2.5.dp, Color.White),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(Icons.Default.SportsEsports, contentDescription = null, tint = Color(0xFF1E1B4B), modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Column(horizontalAlignment = Alignment.Start) {
                            Text("CLOUD", color = Color(0xFF1E1B4B), fontSize = 11.sp, fontWeight = FontWeight.Black, lineHeight = 11.sp)
                            Text("PLAY", color = Color(0xFF1E1B4B), fontSize = 14.sp, fontWeight = FontWeight.Black, lineHeight = 14.sp)
                        }
                    }
                }
            }
        }

        if (showDetailsDialog) {
            GameDetailsDialog(
                game = selectedGame,
                onDismiss = { showDetailsDialog = false },
                onPlayNow = { onLaunchGame(selectedGame) }
            )
        }
    }
}

@Composable
fun TopIconButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, color: Color, badge: String? = null, onClick: () -> Unit) {
    Box(modifier = Modifier.clickable(onClick = onClick)) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(4.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = color,
                border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.7f)),
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(label, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        }

        if (badge != null) {
            Surface(
                shape = CircleShape,
                color = Color(0xFFEF4444),
                border = BorderStroke(1.dp, Color.White),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(16.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(badge, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
fun CategoryPill(text: String, active: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (active) Color(0xFFFDE047) else Color(0xFF2563EB)
        ),
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(2.dp, if (active) Color.White else Color(0xFF93C5FD)),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
        modifier = Modifier.height(36.dp)
    ) {
        Text(
            text = text,
            color = if (active) Color(0xFF1E1B4B) else Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
fun BottomNavItem(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, active: Boolean, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Icon(
            icon,
            contentDescription = label,
            tint = if (active) Color(0xFF7DD3FC) else Color.White,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            label,
            color = if (active) Color(0xFF7DD3FC) else Color.White,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
