package com.example.shalatku.data
import androidx.room.Entity

@Entity(tableName = "prayer_log", primaryKeys = ["prayerName", "date"])
data class PrayerLogEntry(
    val prayerName: String,
    val date: String, // ISO yyyy-MM-dd
    val isDone: Boolean
)