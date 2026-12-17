package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

class AppRepository(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("pg77_slot_prefs", Context.MODE_PRIVATE)
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()

    private val userListType = Types.newParameterizedType(List::class.java, UserAccount::class.java)
    private val txListType = Types.newParameterizedType(List::class.java, TransactionEntry::class.java)

    private val userAdapter = moshi.adapter<List<UserAccount>>(userListType)
    private val txAdapter = moshi.adapter<List<TransactionEntry>>(txListType)

    fun getUsers(): List<UserAccount> {
        val json = prefs.getString("users_list", null) ?: return emptyList()
        return try {
            userAdapter.fromJson(json) ?: emptyList()
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveUsers(users: List<UserAccount>) {
        try {
            val json = userAdapter.toJson(users)
            prefs.edit().putString("users_list", json).apply()
        } catch (_: Exception) {}
    }

    fun findUser(username: String): UserAccount? {
        val clean = username.trim().lowercase()
        return getUsers().find { it.username.trim().lowercase() == clean }
    }

    fun upsertUser(user: UserAccount) {
        val list = getUsers().toMutableList()
        val idx = list.indexOfFirst { it.username.trim().lowercase() == user.username.trim().lowercase() }
        if (idx >= 0) {
            list[idx] = user
        } else {
            list.add(user)
        }
        saveUsers(list)
    }

    fun getActiveUsername(): String? {
        return prefs.getString("active_username", null)
    }

    fun setActiveUsername(username: String?) {
        prefs.edit().putString("active_username", username).apply()
    }

    fun getBalance(): Long {
        val active = getActiveUsername()
        if (active != null) {
            val user = findUser(active)
            if (user != null) return user.balance
        }
        return prefs.getLong("virtual_coin_balance", 2250000L)
    }

    fun setBalance(amount: Long) {
        val safe = maxOf(0L, amount)
        prefs.edit().putLong("virtual_coin_balance", safe).apply()
        val active = getActiveUsername()
        if (active != null) {
            val users = getUsers().toMutableList()
            val idx = users.indexOfFirst { it.username.trim().lowercase() == active.trim().lowercase() }
            if (idx >= 0) {
                users[idx] = users[idx].copy(balance = safe)
                saveUsers(users)
            }
        }
    }

    fun getLastSpinTimestamp(): Long {
        val active = getActiveUsername() ?: "default"
        return prefs.getLong("last_spin_$active", 0L)
    }

    fun setLastSpinTimestamp(timestamp: Long) {
        val active = getActiveUsername() ?: "default"
        prefs.edit().putLong("last_spin_$active", timestamp).apply()
    }

    fun getTransactions(): List<TransactionEntry> {
        val json = prefs.getString("tx_list", null) ?: return emptyList()
        return try {
            txAdapter.fromJson(json) ?: emptyList()
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun recordTransaction(tx: TransactionEntry) {
        val list = getTransactions().toMutableList()
        list.add(0, tx)
        try {
            val json = txAdapter.toJson(list)
            prefs.edit().putString("tx_list", json).apply()
        } catch (_: Exception) {}
    }
}
