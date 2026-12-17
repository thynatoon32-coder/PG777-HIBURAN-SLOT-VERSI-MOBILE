package com.example.data

import java.text.NumberFormat
import java.util.Locale

data class UserAccount(
    val username: String,
    val password: String,
    val id: String,
    val fullName: String,
    val paymentType: String,
    val paymentProvider: String,
    val accountNumber: String,
    val paymentAccount: String,
    var balance: Long = 2250000L
)

data class TransactionEntry(
    val id: String,
    val user: String,
    val type: String, // deposit, withdraw, transfer, bonus, game
    val direction: String, // in, out, neutral
    val title: String,
    val amount: Long,
    val note: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class GameItem(
    val id: Int,
    val title: String,
    val provider: String,
    val badge: String?,
    val players: Int,
    val tag: String,
    val imageUrl: String
)

object GameCatalog {
    val games = listOf(
        GameItem(3, "Mahjong Ways 2", "PG Soft", "HOT", 10000, "hot", "https://ik.imagekit.io/gjytmmsqq/Mahjong%20Ways%204_KmsXSVhwU.png"),
        GameItem(104, "Wild Bounty Showdown", "PG Soft", "HOT", 6387, "hot", "https://ik.imagekit.io/gjytmmsqq/wild-bounty-showdown(1).webp"),
        GameItem(105, "Lucky Neko", "PG Soft", "HOT", 6580, "hot", "https://ik.imagekit.io/gjytmmsqq/lucky-neko(1).webp"),
        GameItem(202, "Sweet Bonanza 1000", "Pragmatic Play", "TOP", 1000, "top", "https://ik.imagekit.io/gjytmmsqq/sweet-bonanza-1000(1)_JMq56K99NQ.webp"),
        GameItem(106, "Aztec Gems", "Pragmatic Play", "NEW", 10000, "new", "https://ik.imagekit.io/gjytmmsqq/Aztec-Gems(1)_euGeFHrMq.webp"),
        GameItem(107, "Mahjong Wins 3", "Pragmatic Play", "HOT", 7203, "hot", "https://ik.imagekit.io/gjytmmsqq/mahjong-wins-3_f8BouQj9PM.webp"),
        GameItem(5, "Gates Of Gatot Kaca 1000", "Pragmatic Play", "HOT", 5927, "hot", "https://ik.imagekit.io/gjytmmsqq/vs20gatotx.jpg_v=611241030"),
        GameItem(203, "Starlight Princess 1000", "Pragmatic Play", "NEW", 4011, "new", "https://ik.imagekit.io/gjytmmsqq/starlight-princess-1000.webp"),
        GameItem(204, "Joker's Jewels", "Pragmatic Play", "TOP", 6200, "top", "https://ik.imagekit.io/gjytmmsqq/gates-of-Olympus%201000"),
        GameItem(502, "Fortune Tiger", "PG Soft", "NEW", 8032, "new", "https://ik.imagekit.io/gjytmmsqq/vs20gatotx.jpg_v=611241030")
    )
}

fun formatRupiah(amount: Long): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
    return formatter.format(amount).replace("Rp", "Rp ").replace(",00", "")
}
