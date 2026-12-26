package com.example.myapplication

import android.content.Context
import android.content.SharedPreferences
import android.widget.Toast
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.MutableData
import com.google.firebase.database.Transaction

internal object StreakPawRewards {
    private const val PREFS = "streak_paw_rewards"
    private val syncing = mutableSetOf<String>()

    fun amountFor(streak: Int): Int = when (streak) {
        3 -> 3
        7 -> 7
        10 -> 10
        14 -> 15
        30 -> 45
        60 -> 90
        90 -> 120
        180 -> 180
        365 -> 300
        730 -> 500
        else -> if (streak > 90 && streak % 30 == 0) 120 else 0
    }

    fun nextAfter(streak: Int): Pair<Int, Int> {
        var day = streak.coerceAtLeast(0) + 1
        while (amountFor(day) == 0) day++
        return day to amountFor(day)
    }

    fun enqueue(context: Context, nickname: String, date: String, streak: Int) {
        val paws = amountFor(streak)
        if (paws == 0) return
        val appContext = context.applicationContext
        val prefs = appContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val key = "pending_$nickname"
        val pending = prefs.getStringSet(key, emptySet()).orEmpty().toMutableSet()
        pending.add("$date:$streak:$paws")
        prefs.edit().putStringSet(key, pending).commit()
        sync(appContext, nickname)
    }

    fun sync(context: Context, nickname: String) {
        if (nickname.isBlank()) return
        synchronized(syncing) { if (!syncing.add(nickname)) return }
        processNext(context.applicationContext, nickname)
    }

    private fun processNext(context: Context, nickname: String) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val key = "pending_$nickname"
        val record = prefs.getStringSet(key, emptySet()).orEmpty().sorted().firstOrNull()
        if (record == null) {
            synchronized(syncing) { syncing.remove(nickname) }
            return
        }
        val parts = record.split(':')
        val date = parts.getOrNull(0).orEmpty()
        val streak = parts.getOrNull(1)?.toIntOrNull()
        val paws = parts.getOrNull(2)?.toIntOrNull()
        if (!date.matches(Regex("\\d{4}-\\d{2}-\\d{2}")) ||
            streak == null || streak <= 0 || paws == null || paws !in 1..1000) {
            removePending(prefs, key, record)
            processNext(context, nickname)
            return
        }
        FirebaseDatabase.getInstance().getReference("users/$nickname")
            .runTransaction(object : Transaction.Handler {
                override fun doTransaction(user: MutableData): Transaction.Result {
                    val rewards = user.child("streak_paw_rewards")
                    if (rewards.child(date).value != null || rewards.children.any {
                            it.child("date").value == date
                        }) return Transaction.abort()
                    val oldBalance = (user.child("currency_balance").value as? Number)?.toLong() ?: 0L
                    rewards.child(date).value =
                        mapOf("streak" to streak, "paws" to paws, "date" to date)
                    user.child("currency_balance").value = oldBalance + paws
                    return Transaction.success(user)
                }

                override fun onComplete(error: DatabaseError?, committed: Boolean, snapshot: DataSnapshot?) {
                    val paid = snapshot?.child("streak_paw_rewards")?.children?.any {
                        it.key == date || it.child("date").value == date
                    } == true
                    if (error == null && paid) {
                        removePending(prefs, key, record)
                        val balance = ((snapshot.child("currency_balance").value as? Number)?.toLong() ?: 0L)
                            .coerceIn(0L, Int.MAX_VALUE.toLong()).toInt()
                        context.getSharedPreferences("currency_balances", Context.MODE_PRIVATE)
                            .edit().putInt(nickname, balance).apply()
                        if (committed) Toast.makeText(context,
                            context.getString(R.string.streak_paw_awarded, paws, streak),
                            Toast.LENGTH_SHORT).show()
                        processNext(context, nickname)
                    } else {
                        synchronized(syncing) { syncing.remove(nickname) }
                    }
                }
            }, false)
    }

    private fun removePending(prefs: SharedPreferences, key: String, record: String) {
        val pending = prefs.getStringSet(key, emptySet()).orEmpty().toMutableSet()
        pending.remove(record)
        prefs.edit().putStringSet(key, pending).apply()
    }
}
