package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.UserAccount
import com.example.ui.components.SnowCanvas

@Composable
fun LoginRegisterScreen(
    onLoginSuccess: (UserAccount) -> Unit,
    onRegisterSuccess: (UserAccount) -> Unit,
    findUser: (String) -> UserAccount?,
    registerUser: (UserAccount) -> Unit
) {
    var showLoginDialog by remember { mutableStateOf(false) }
    var showRegisterDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF071426),
                        Color(0xFF0D2545),
                        Color(0xFF050D1A)
                    )
                )
            )
    ) {
        SnowCanvas()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F294A).copy(alpha = 0.85f)),
                border = BorderStroke(3.dp, Color(0xFFFACC15)),
                elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "PG",
                            fontSize = 64.sp,
                            fontWeight = FontWeight.Black,
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                            color = Color.White
                        )
                        Text(
                            text = "777",
                            fontSize = 64.sp,
                            fontWeight = FontWeight.Black,
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                            color = Color(0xFFFACC15)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFDC2626),
                        border = BorderStroke(2.dp, Color(0xFFFACC15))
                    ) {
                        Text(
                            text = "  SLOT CLOUD GAMING  ",
                            color = Color.White,
                            fontWeight = FontWeight.Black,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterHorizontally)
            ) {
                Button(
                    onClick = { showLoginDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB)),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(2.5.dp, Color(0xFF93C5FD)),
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                ) {
                    Icon(Icons.Default.Login, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("MASUK", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color.White)
                }

                Button(
                    onClick = { showRegisterDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A)),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(2.5.dp, Color(0xFF86EFAC)),
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                ) {
                    Icon(Icons.Default.PersonAdd, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("DAFTAR", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF0F294A).copy(alpha = 0.9f),
                border = BorderStroke(1.5.dp, Color(0xFF38BDF8)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showRegisterDialog = true }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFF0284C7),
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Headset, contentDescription = null, tint = Color.White)
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "WAJIB DAFTAR AKUN & REKENING/E-WALLET\nUNTUK MASUK KE LOBI & CLOUD GAMING",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Start
                    )
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }

        if (showLoginDialog) {
            LoginDialog(
                onDismiss = { showLoginDialog = false },
                onLogin = { username, password ->
                    val user = findUser(username)
                    if (user != null && user.password == password) {
                        showLoginDialog = false
                        onLoginSuccess(user)
                        true
                    } else {
                        false
                    }
                },
                onSwitchToRegister = {
                    showLoginDialog = false
                    showRegisterDialog = true
                }
            )
        }

        if (showRegisterDialog) {
            RegisterDialog(
                onDismiss = { showRegisterDialog = false },
                onRegister = { newUser ->
                    registerUser(newUser)
                    showRegisterDialog = false
                    onRegisterSuccess(newUser)
                },
                onSwitchToLogin = {
                    showRegisterDialog = false
                    showLoginDialog = true
                },
                findUser = findUser
            )
        }
    }
}

@Composable
fun LoginDialog(
    onDismiss: () -> Unit,
    onLogin: (String, String) -> Boolean,
    onSwitchToRegister: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F294A)),
            border = BorderStroke(2.5.dp, Color(0xFFFACC15)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Login, contentDescription = null, tint = Color(0xFFFDE047))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("MASUK AKUN", color = Color(0xFFFDE047), fontWeight = FontWeight.Black, fontSize = 18.sp)
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (errorMsg != null) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFEF4444).copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, Color(0xFFEF4444)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = errorMsg ?: "",
                            color = Color(0xFFFCA5A5),
                            fontSize = 12.sp,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Nama Pengguna (Terdaftar)") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFDE047),
                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                        focusedLabelColor = Color(0xFFFDE047),
                        unfocusedLabelColor = Color(0xFFBAE6FD),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Kata Sandi") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFDE047),
                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                        focusedLabelColor = Color(0xFFFDE047),
                        unfocusedLabelColor = Color(0xFFBAE6FD),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (username.isBlank() || password.isBlank()) {
                            errorMsg = "Semua kolom wajib diisi."
                        } else {
                            val success = onLogin(username.trim(), password)
                            if (!success) {
                                errorMsg = "Akun belum terdaftar atau kata sandi salah!"
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFACC15)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text("MASUK KE LOBBY", color = Color(0xFF0F172A), fontWeight = FontWeight.Black, fontSize = 15.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Belum punya akun? ", color = Color.White, fontSize = 12.sp)
                    TextButton(onClick = onSwitchToRegister) {
                        Text("Daftar Akun Di Sini", color = Color(0xFFFDE047), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun RegisterDialog(
    onDismiss: () -> Unit,
    onRegister: (UserAccount) -> Unit,
    onSwitchToLogin: () -> Unit,
    findUser: (String) -> UserAccount?
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var paymentType by remember { mutableStateOf("E-WALLET") }
    var provider by remember { mutableStateOf("DANA") }
    var accountNumber by remember { mutableStateOf("") }
    var accountHolder by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    val ewalletList = listOf("DANA", "OVO", "GoPay", "ShopeePay")
    val bankList = listOf("BCA", "BRI", "BNI", "Mandiri", "SeaBank")
    val currentProviders = if (paymentType == "E-WALLET") ewalletList else bankList

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F294A)),
            border = BorderStroke(2.5.dp, Color(0xFFFACC15)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.PersonAdd, contentDescription = null, tint = Color(0xFFFDE047))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("DAFTAR AKUN BARU", color = Color(0xFFFDE047), fontWeight = FontWeight.Black, fontSize = 18.sp)
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (errorMsg != null) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFEF4444).copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, Color(0xFFEF4444)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = errorMsg ?: "",
                            color = Color(0xFFFCA5A5),
                            fontSize = 12.sp,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }

                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Nama Pengguna (Min 3 Karakter)") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFDE047),
                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                        focusedLabelColor = Color(0xFFFDE047),
                        unfocusedLabelColor = Color(0xFFBAE6FD),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Kata Sandi (Min 4 Karakter)") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFDE047),
                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                        focusedLabelColor = Color(0xFFFDE047),
                        unfocusedLabelColor = Color(0xFFBAE6FD),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            paymentType = "E-WALLET"
                            provider = "DANA"
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (paymentType == "E-WALLET") Color(0xFF2563EB) else Color(0xFF1E3A8A)
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("E-Wallet", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = {
                            paymentType = "BANK"
                            provider = "BCA"
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (paymentType == "BANK") Color(0xFF2563EB) else Color(0xFF1E3A8A)
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Rekening Bank", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text("Pilih $paymentType:", color = Color(0xFFBAE6FD), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    currentProviders.forEach { prov ->
                        FilterChip(
                            selected = provider == prov,
                            onClick = { provider = prov },
                            label = { Text(prov, fontSize = 11.sp) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = accountNumber,
                    onValueChange = { accountNumber = it.filter { c -> c.isDigit() } },
                    label = { Text(if (paymentType == "BANK") "Nomor Rekening Bank" else "Nomor E-Wallet / No. HP") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFDE047),
                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                        focusedLabelColor = Color(0xFFFDE047),
                        unfocusedLabelColor = Color(0xFFBAE6FD),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = accountHolder,
                    onValueChange = { accountHolder = it },
                    label = { Text("Nama Pemilik (Opsional)") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFDE047),
                        unfocusedBorderColor = Color(0xFF93C5FD).copy(alpha = 0.5f),
                        focusedLabelColor = Color(0xFFFDE047),
                        unfocusedLabelColor = Color(0xFFBAE6FD),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        val cleanUser = username.trim()
                        if (cleanUser.length < 3) {
                            errorMsg = "Nama pengguna minimal 3 karakter."
                            return@Button
                        }
                        if (password.length < 4) {
                            errorMsg = "Kata sandi minimal 4 karakter."
                            return@Button
                        }
                        if (accountNumber.length < 6) {
                            errorMsg = "Nomor akun/rekening minimal 6 digit."
                            return@Button
                        }
                        if (findUser(cleanUser) != null) {
                            errorMsg = "Nama pengguna sudah terdaftar. Gunakan nama lain."
                            return@Button
                        }

                        val holderName = if (accountHolder.isBlank()) cleanUser.uppercase() else accountHolder.uppercase()
                        val paymentAccStr = "$provider - $accountNumber ($holderName)"
                        val userId = (10000000..99000000).random().toString()

                        val newUser = UserAccount(
                            username = cleanUser,
                            password = password,
                            id = userId,
                            fullName = holderName,
                            paymentType = paymentType,
                            paymentProvider = provider,
                            accountNumber = accountNumber,
                            paymentAccount = paymentAccStr,
                            balance = 2250000L
                        )
                        onRegister(newUser)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text("DAFTAR & MASUK LOBBY", color = Color.White, fontWeight = FontWeight.Black, fontSize = 15.sp)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Sudah punya akun? ", color = Color.White, fontSize = 12.sp)
                    TextButton(onClick = onSwitchToLogin) {
                        Text("Masuk di sini", color = Color(0xFFFDE047), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
