package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.*
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

enum class AppScreen {
    LOGIN, LOBBY, GAME, WALLET
}

class MainActivity : ComponentActivity() {
    private lateinit var repository: AppRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        repository = AppRepository(applicationContext)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                var currentScreen by remember {
                    mutableStateOf(
                        if (repository.getActiveUsername() != null && repository.findUser(repository.getActiveUsername()!!) != null)
                            AppScreen.LOBBY
                        else
                            AppScreen.LOGIN
                    )
                }

                var currentBalance by remember { mutableStateOf(repository.getBalance()) }
                var activeGame by remember { mutableStateOf(GameCatalog.games.first()) }

                var showTransferDialog by remember { mutableStateOf(false) }
                var showTransactionsDialog by remember { mutableStateOf(false) }
                var showLuckySpinDialog by remember { mutableStateOf(false) }

                val activeUsername = repository.getActiveUsername() ?: ""
                val currentUser = repository.findUser(activeUsername) ?: UserAccount(
                    username = "User123",
                    password = "",
                    id = "42761864",
                    fullName = "USER123",
                    paymentType = "E-WALLET",
                    paymentProvider = "DANA",
                    accountNumber = "08123456789",
                    paymentAccount = "DANA - 08123456789",
                    balance = currentBalance
                )

                fun showToast(msg: String) {
                    Toast.makeText(applicationContext, msg, Toast.LENGTH_SHORT).show()
                }

                fun updateBalance(newBal: Long) {
                    val safe = maxOf(0L, newBal)
                    repository.setBalance(safe)
                    currentBalance = safe
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                        when (currentScreen) {
                            AppScreen.LOGIN -> {
                                LoginRegisterScreen(
                                    onLoginSuccess = { user ->
                                        repository.setActiveUsername(user.username)
                                        updateBalance(user.balance)
                                        currentScreen = AppScreen.LOBBY
                                        showToast("Berhasil masuk sebagai ${user.username}")
                                    },
                                    onRegisterSuccess = { user ->
                                        repository.setActiveUsername(user.username)
                                        updateBalance(user.balance)
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRX-" + (100000..999999).random(),
                                                user = user.username,
                                                type = "deposit",
                                                direction = "in",
                                                title = "Pendaftaran Akun Baru (${user.username}) • ${user.paymentAccount}",
                                                amount = 2250000L,
                                                note = "Saldo Awal"
                                            )
                                        )
                                        currentScreen = AppScreen.LOBBY
                                        showToast("Selamat datang ${user.username}! Akun berhasil didaftarkan.")
                                    },
                                    findUser = { username -> repository.findUser(username) },
                                    registerUser = { newUser -> repository.upsertUser(newUser) }
                                )
                            }
                            AppScreen.LOBBY -> {
                                LobbyScreen(
                                    currentUser = currentUser,
                                    currentBalance = currentBalance,
                                    onLogout = {
                                        repository.setActiveUsername(null)
                                        currentScreen = AppScreen.LOGIN
                                        showToast("Anda telah keluar.")
                                    },
                                    onLaunchGame = { game ->
                                        activeGame = game
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRX-" + (100000..999999).random(),
                                                user = currentUser.username,
                                                type = "game",
                                                direction = "neutral",
                                                title = "Cloud Play ${game.title} (${game.provider})",
                                                amount = 0L,
                                                note = "Cloud Aktif"
                                            )
                                        )
                                        currentScreen = AppScreen.GAME
                                    },
                                    onQuickClaim = {
                                        val add = 250000L
                                        updateBalance(currentBalance + add)
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRX-" + (100000..999999).random(),
                                                user = currentUser.username,
                                                type = "deposit",
                                                direction = "in",
                                                title = "Top Up Cepat Koin Virtual (+)",
                                                amount = add,
                                                note = "Berhasil"
                                            )
                                        )
                                        showToast("+Rp 250.000 Koin Virtual ditambahkan!")
                                    },
                                    onDailyGift = {
                                        val add = 100000L
                                        updateBalance(currentBalance + add)
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRX-" + (100000..999999).random(),
                                                user = currentUser.username,
                                                type = "bonus",
                                                direction = "in",
                                                title = "Klaim Hadiah Harian",
                                                amount = add,
                                                note = "Diklaim"
                                            )
                                        )
                                        showToast("Hadiah Harian +Rp 100.000 diklaim!")
                                    },
                                    onPromoClaim = {
                                        val add = 500000L
                                        updateBalance(currentBalance + add)
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRX-" + (100000..999999).random(),
                                                user = currentUser.username,
                                                type = "bonus",
                                                direction = "in",
                                                title = "Klaim Bonus Promosi Spesial",
                                                amount = add,
                                                note = "Diklaim"
                                            )
                                        )
                                        showToast("Bonus Promosi +Rp 500.000 diklaim!")
                                    },
                                    onDeposit = {
                                        currentScreen = AppScreen.WALLET
                                    },
                                    onWithdraw = {
                                        currentScreen = AppScreen.WALLET
                                    },
                                    onOpenTransfer = {
                                        currentScreen = AppScreen.WALLET
                                    },
                                    onOpenTransactions = { showTransactionsDialog = true },
                                    onShowToast = { showToast(it) }
                                )
                            }
                            AppScreen.GAME -> {
                                GamePlayScreen(
                                    game = activeGame,
                                    currentBalance = currentBalance,
                                    onBackToLobby = { currentScreen = AppScreen.LOBBY },
                                    onLogout = {
                                        repository.setActiveUsername(null)
                                        currentScreen = AppScreen.LOGIN
                                        showToast("Anda telah keluar.")
                                    },
                                    onSpin = { cost, win ->
                                        val newBal = currentBalance - cost + win
                                        updateBalance(newBal)
                                        if (win > 0) {
                                            repository.recordTransaction(
                                                TransactionEntry(
                                                    id = "TRX-" + (100000..999999).random(),
                                                    user = currentUser.username,
                                                    type = "bonus",
                                                    direction = "in",
                                                    title = "Kemenangan Game ${activeGame.title}",
                                                    amount = win,
                                                    note = "Jackpot/Win"
                                                )
                                            )
                                        }
                                    },
                                    onShowToast = { showToast(it) }
                                )
                            }
                            AppScreen.WALLET -> {
                                WalletScreen(
                                    currentUser = currentUser,
                                    currentBalance = currentBalance,
                                    registeredUsers = repository.getUsers(),
                                    transactions = repository.getTransactions(),
                                    onBackToLobby = { currentScreen = AppScreen.LOBBY },
                                    onDeposit = { amt ->
                                        updateBalance(currentBalance + amt)
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRX-" + (100000..999999).random(),
                                                user = currentUser.username,
                                                type = "deposit",
                                                direction = "in",
                                                title = "Deposit Koin Virtual",
                                                amount = amt,
                                                note = "Sukses"
                                            )
                                        )
                                    },
                                    onWithdraw = { amt ->
                                        updateBalance(currentBalance - amt)
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRX-" + (100000..999999).random(),
                                                user = currentUser.username,
                                                type = "withdraw",
                                                direction = "out",
                                                title = "Withdraw Koin Virtual",
                                                amount = amt,
                                                note = "Sukses"
                                            )
                                        )
                                    },
                                    onTransfer = { targetName, amount, noteText ->
                                        val recipient = repository.findUser(targetName)
                                        if (recipient == null) {
                                            false to "Player \"$targetName\" tidak ditemukan."
                                        } else {
                                            val newSenderBal = currentBalance - amount
                                            val newRecipientBal = recipient.balance + amount

                                            updateBalance(newSenderBal)
                                            repository.upsertUser(recipient.copy(balance = newRecipientBal))

                                            val lbl = if (noteText.isNotBlank()) " ($noteText)" else ""
                                            repository.recordTransaction(
                                                TransactionEntry(
                                                    id = "TRF-" + (100000..999999).random(),
                                                    user = currentUser.username,
                                                    type = "transfer",
                                                    direction = "out",
                                                    title = "Kirim Koin ke ${recipient.username}$lbl",
                                                    amount = amount,
                                                    note = "Terkirim"
                                                )
                                            )
                                            repository.recordTransaction(
                                                TransactionEntry(
                                                    id = "TRF-" + (100000..999999).random(),
                                                    user = recipient.username,
                                                    type = "transfer",
                                                    direction = "in",
                                                    title = "Terima Koin dari ${currentUser.username}$lbl",
                                                    amount = amount,
                                                    note = "Diterima"
                                                )
                                            )
                                            true to "Berhasil mengirim ${formatRupiah(amount)} ke ${recipient.username}!"
                                        }
                                    },
                                    onShowToast = { showToast(it) }
                                )
                            }
                        }

                        if (showTransferDialog) {
                            TransferCoinsDialog(
                                currentUser = currentUser.username,
                                currentBalance = currentBalance,
                                registeredUsers = repository.getUsers(),
                                onDismiss = { showTransferDialog = false },
                                onTransfer = { targetName, amount, noteText ->
                                    val recipient = repository.findUser(targetName)
                                    if (recipient == null) {
                                        false to "Player \"$targetName\" tidak ditemukan."
                                    } else {
                                        val newSenderBal = currentBalance - amount
                                        val newRecipientBal = recipient.balance + amount

                                        updateBalance(newSenderBal)
                                        repository.upsertUser(recipient.copy(balance = newRecipientBal))

                                        val lbl = if (noteText.isNotBlank()) " ($noteText)" else ""
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRF-" + (100000..999999).random(),
                                                user = currentUser.username,
                                                type = "transfer",
                                                direction = "out",
                                                title = "Kirim Koin ke ${recipient.username}$lbl",
                                                amount = amount,
                                                note = "Terkirim"
                                            )
                                        )
                                        repository.recordTransaction(
                                            TransactionEntry(
                                                id = "TRF-" + (100000..999999).random(),
                                                user = recipient.username,
                                                type = "transfer",
                                                direction = "in",
                                                title = "Terima Koin dari ${currentUser.username}$lbl",
                                                amount = amount,
                                                note = "Diterima"
                                            )
                                        )
                                        true to "Berhasil mengirim ${formatRupiah(amount)} ke ${recipient.username}!"
                                    }
                                }
                            )
                        }

                        if (showTransactionsDialog) {
                            TransactionHistoryDialog(
                                transactions = repository.getTransactions().filter { it.user.equals(currentUser.username, ignoreCase = true) },
                                currentBalance = currentBalance,
                                onDismiss = { showTransactionsDialog = false }
                            )
                        }
                    }
                }
            }
        }
    }
}
