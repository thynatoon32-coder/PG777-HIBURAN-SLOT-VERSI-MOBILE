package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.TransactionEntry
import com.example.data.UserAccount
import com.example.data.formatRupiah
import com.example.ui.components.SnowCanvas

@Composable
fun WalletScreen(
    currentUser: UserAccount,
    currentBalance: Long,
    registeredUsers: List<UserAccount>,
    transactions: List<TransactionEntry>,
    onBackToLobby: () -> Unit,
    onDeposit: (Long) -> Unit,
    onWithdraw: (Long) -> Unit,
    onTransfer: (String, Long, String) -> Pair<Boolean, String>,
    onShowToast: (String) -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) } // 0: Wallet & Topup, 1: Peer Transfer, 2: History

    var depositAmountStr by remember { mutableStateOf("1000000") }
    var withdrawAmountStr by remember { mutableStateOf("250000") }

    var targetUser by remember { mutableStateOf("") }
    var transferAmountStr by remember { mutableStateOf("") }
    var transferNote by remember { mutableStateOf("") }
    var transferMsg by remember { mutableStateOf<Pair<Boolean, String>?>(null) }

    val otherPlayers = registeredUsers.filter { it.username.trim().lowercase() != currentUser.username.trim().lowercase() }
    val userTransactions = transactions.filter { it.user.equals(currentUser.username, ignoreCase = true) }

    val totalIn = userTransactions.filter { it.direction == "in" }.sumOf { it.amount }
    val totalOut = userTransactions.filter { it.direction == "out" }.sumOf { it.amount }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF071426),
                        Color(0xFF0D2342),
                        Color(0xFF050D1A)
                    )
                )
            )
    ) {
        SnowCanvas()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            // Top Bar
            Surface(
                color = Color(0xFF0F172A).copy(alpha = 0.95f),
                border = BorderStroke(1.dp, Color(0xFFFACC15).copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        IconButton(onClick = onBackToLobby) {
                            Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                        }
                        Column {
                            Text("Manajemen Wallet & Koin", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Black)
                            Text("Akun: ${currentUser.username} (${currentUser.paymentAccount})", color = Color(0xFF93C5FD), fontSize = 11.sp)
                        }
                    }
                }
            }

            // Wallet Summary Card
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F294A)),
                border = BorderStroke(2.dp, Color(0xFFFACC15)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("SALDO AKTIF DOMPET", color = Color(0xFF93C5FD), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(formatRupiah(currentBalance), color = Color(0xFFFDE047), fontSize = 26.sp, fontWeight = FontWeight.Black)

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatBox("Total Masuk", "+${formatRupiah(totalIn)}", Color(0xFF4ADE80), Modifier.weight(1f))
                        StatBox("Total Keluar", "-${formatRupiah(totalOut)}", Color(0xFFF87171), Modifier.weight(1f))
                    }
                }
            }

            // Sub-tabs
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color(0xFF09192F),
                contentColor = Color.White
            ) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Top Up & WD", fontSize = 12.sp, fontWeight = FontWeight.Bold) })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Kirim Koin", fontSize = 12.sp, fontWeight = FontWeight.Bold) })
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Riwayat", fontSize = 12.sp, fontWeight = FontWeight.Bold) })
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                when (selectedTab) {
                    0 -> {
                        // Deposit & Withdraw Management
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                                border = BorderStroke(1.5.dp, Color(0xFF4ADE80))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.ArrowDownward, contentDescription = null, tint = Color(0xFF4ADE80))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Simulasi Deposit Virtual", color = Color(0xFF4ADE80), fontWeight = FontWeight.Black, fontSize = 15.sp)
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    OutlinedTextField(
                                        value = depositAmountStr,
                                        onValueChange = { depositAmountStr = it.filter { c -> c.isDigit() } },
                                        label = { Text("Nominal Deposit (Rp)") },
                                        singleLine = true,
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = Color(0xFF4ADE80),
                                            unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                                            focusedLabelColor = Color(0xFF4ADE80),
                                            unfocusedLabelColor = Color(0xFFBAE6FD),
                                            focusedTextColor = Color.White,
                                            unfocusedTextColor = Color.White
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Button(
                                        onClick = {
                                            val amt = depositAmountStr.toLongOrNull() ?: 0L
                                            if (amt > 0L) {
                                                onDeposit(amt)
                                                onShowToast("Deposit ${formatRupiah(amt)} berhasil!")
                                            }
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A)),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth().height(44.dp)
                                    ) {
                                        Text("PROSES DEPOSIT SEKARANG", color = Color.White, fontWeight = FontWeight.Black)
                                    }
                                }
                            }

                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                                border = BorderStroke(1.5.dp, Color(0xFFF87171))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.ArrowUpward, contentDescription = null, tint = Color(0xFFF87171))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Withdraw / Penarikan", color = Color(0xFFF87171), fontWeight = FontWeight.Black, fontSize = 15.sp)
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    OutlinedTextField(
                                        value = withdrawAmountStr,
                                        onValueChange = { withdrawAmountStr = it.filter { c -> c.isDigit() } },
                                        label = { Text("Nominal Withdraw (Rp)") },
                                        singleLine = true,
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = Color(0xFFF87171),
                                            unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                                            focusedLabelColor = Color(0xFFF87171),
                                            unfocusedLabelColor = Color(0xFFBAE6FD),
                                            focusedTextColor = Color.White,
                                            unfocusedTextColor = Color.White
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Button(
                                        onClick = {
                                            val amt = withdrawAmountStr.toLongOrNull() ?: 0L
                                            if (amt > currentBalance) {
                                                onShowToast("Saldo aktif tidak mencukupi untuk withdraw!")
                                            } else if (amt > 0L) {
                                                onWithdraw(amt)
                                                onShowToast("Withdraw ${formatRupiah(amt)} berhasil dicatat!")
                                            }
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626)),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth().height(44.dp)
                                    ) {
                                        Text("AJUKAN WITHDRAW", color = Color.White, fontWeight = FontWeight.Black)
                                    }
                                }
                            }
                        }
                    }
                    1 -> {
                        // Peer-to-peer Transfer
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                            border = BorderStroke(1.5.dp, Color(0xFF38BDF8))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            ) {
                                Text("Kirim Koin ke Player Lain", color = Color(0xFF38BDF8), fontWeight = FontWeight.Black, fontSize = 16.sp)
                                Spacer(modifier = Modifier.height(12.dp))

                                if (transferMsg != null) {
                                    val (success, text) = transferMsg!!
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (success) Color(0xFF16A34A).copy(alpha = 0.2f) else Color(0xFFEF4444).copy(alpha = 0.2f),
                                        border = BorderStroke(1.dp, if (success) Color(0xFF4ADE80) else Color(0xFFEF4444)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(text, color = if (success) Color(0xFF86EFAC) else Color(0xFFFCA5A5), fontSize = 12.sp, modifier = Modifier.padding(10.dp))
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                }

                                OutlinedTextField(
                                    value = targetUser,
                                    onValueChange = { targetUser = it },
                                    label = { Text("Username Player Tujuan") },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFF38BDF8),
                                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                                        focusedLabelColor = Color(0xFF38BDF8),
                                        unfocusedLabelColor = Color(0xFFBAE6FD),
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )

                                if (otherPlayers.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text("Pilih cepat player terdaftar:", color = Color(0xFF93C5FD), fontSize = 11.sp)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        otherPlayers.take(3).forEach { p ->
                                            AssistChip(
                                                onClick = { targetUser = p.username },
                                                label = { Text(p.username, fontSize = 11.sp) }
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                OutlinedTextField(
                                    value = transferAmountStr,
                                    onValueChange = { transferAmountStr = it.filter { c -> c.isDigit() } },
                                    label = { Text("Nominal Koin (Min Rp 1.000)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFF38BDF8),
                                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                                        focusedLabelColor = Color(0xFF38BDF8),
                                        unfocusedLabelColor = Color(0xFFBAE6FD),
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )

                                Spacer(modifier = Modifier.height(6.dp))
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    listOf(50000L, 100000L, 250000L, 500000L).forEach { add ->
                                        AssistChip(
                                            onClick = {
                                                val current = transferAmountStr.toLongOrNull() ?: 0L
                                                transferAmountStr = (current + add).toString()
                                            },
                                            label = { Text("+${add / 1000}K", fontSize = 10.sp) }
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                OutlinedTextField(
                                    value = transferNote,
                                    onValueChange = { transferNote = it },
                                    label = { Text("Catatan Transfer (Opsional)") },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFF38BDF8),
                                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                                        focusedLabelColor = Color(0xFF38BDF8),
                                        unfocusedLabelColor = Color(0xFFBAE6FD),
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Button(
                                    onClick = {
                                        val cleanTarget = targetUser.trim()
                                        val amt = transferAmountStr.toLongOrNull() ?: 0L
                                        if (cleanTarget.isEmpty()) {
                                            transferMsg = false to "Masukkan username tujuan."
                                            return@Button
                                        }
                                        if (cleanTarget.lowercase() == currentUser.username.lowercase()) {
                                            transferMsg = false to "Tidak dapat mengirim koin ke akun sendiri."
                                            return@Button
                                        }
                                        if (amt < 1000L) {
                                            transferMsg = false to "Minimal transfer Rp 1.000."
                                            return@Button
                                        }
                                        if (amt > currentBalance) {
                                            transferMsg = false to "Saldo dompet tidak mencukupi."
                                            return@Button
                                        }

                                        val res = onTransfer(cleanTarget, amt, transferNote.trim())
                                        transferMsg = res
                                        if (res.first) {
                                            targetUser = ""
                                            transferAmountStr = ""
                                            transferNote = ""
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7)),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth().height(48.dp)
                                ) {
                                    Icon(Icons.Default.Send, contentDescription = null, tint = Color.White)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("KIRIM KOIN SEKARANG", color = Color.White, fontWeight = FontWeight.Black)
                                }
                            }
                        }
                    }
                    2 -> {
                        // Transaction History list
                        if (userTransactions.isEmpty()) {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("Belum ada riwayat transaksi.", color = Color.Gray, fontSize = 13.sp)
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(userTransactions) { tx ->
                                    TransactionItemCard(tx)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
