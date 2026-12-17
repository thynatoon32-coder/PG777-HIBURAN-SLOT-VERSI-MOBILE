
@Composable
fun LuckySpinDialog(
    lastSpinTimestamp: Long,
    onDismiss: () -> Unit,
    onClaimReward: (Long, String) -> Unit
) {
    var spinning by remember { mutableStateOf(false) }
    var resultPrize by remember { mutableStateOf<Pair<Long, String>?>(null) }
    var errorNotice by remember { mutableStateOf<String?>(null) }

    val currentTime = System.currentTimeMillis()
    val cooldownMs = 24L * 60L * 60L * 1000L
    val canSpin = (currentTime - lastSpinTimestamp) >= cooldownMs || lastSpinTimestamp == 0L

    val prizes = listOf(
        Pair(50000L, "Rp 50.000 Koin Hoki"),
        Pair(100000L, "Rp 100.000 Koin Hoki"),
        Pair(250000L, "Rp 250.000 Koin Hoki"),
        Pair(500000L, "Rp 500.000 Koin Hoki"),
        Pair(0L, "Booster Item (Mega Wilds)"),
        Pair(1000000L, "JACKPOT Rp 1.000.000")
    )

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F294A)),
            border = BorderStroke(3.dp, Color(0xFFFACC15)),
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Casino, contentDescription = null, tint = Color(0xFFFDE047))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("PUTAR HOKI LUCKY SPIN", color = Color(0xFFFDE047), fontWeight = FontWeight.Black, fontSize = 16.sp)
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text("Menangkan koin gratis atau item booster setiap 24 jam sekali!", color = Color(0xFF93C5FD), fontSize = 12.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center)

                Spacer(modifier = Modifier.height(20.dp))

                // Wheel Box Simulation
                Surface(
                    shape = CircleShape,
                    color = Color(0xFF071426),
                    border = BorderStroke(4.dp, Color(0xFF38BDF8)),
                    modifier = Modifier.size(160.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFACC15), modifier = Modifier.size(40.dp))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (spinning) "MEMUTAR..." else if (resultPrize != null) resultPrize!!.second else "HOKI WHEEL",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (errorNotice != null) {
                    Text(errorNotice ?: "", color = Color(0xFFFCA5A5), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(10.dp))
                }

                Button(
                    onClick = {
                        if (!canSpin) {
                            errorNotice = "Putar Hoki sudah digunakan hari ini! Silakan coba lagi setelah 24 jam."
                            return@Button
                        }
                        if (spinning) return@Button

                        spinning = true
                        errorNotice = null

                        kotlinx.coroutines.MainScope().launch {
                            for (i in 1..10) {
                                resultPrize = prizes.random()
                                kotlinx.coroutines.delay(100)
                            }
                            val won = prizes.random()
                            resultPrize = won
                            spinning = false
                            onClaimReward(won.first, won.second)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A)),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(2.dp, Color(0xFF86EFAC)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (spinning) "SEDANG BERPUTAR..." else "PUTAR SEKARANG", color = Color.White, fontWeight = FontWeight.Black, fontSize = 14.sp)
                }
            }
        }
    }
}
