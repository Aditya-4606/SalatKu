package com.example.shalatku.`data`

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class PrayerLogDao_Impl(
  __db: RoomDatabase,
) : PrayerLogDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfPrayerLogEntry: EntityInsertAdapter<PrayerLogEntry>
  init {
    this.__db = __db
    this.__insertAdapterOfPrayerLogEntry = object : EntityInsertAdapter<PrayerLogEntry>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `prayer_log` (`prayerName`,`date`,`isDone`) VALUES (?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PrayerLogEntry) {
        statement.bindText(1, entity.prayerName)
        statement.bindText(2, entity.date)
        val _tmp: Int = if (entity.isDone) 1 else 0
        statement.bindLong(3, _tmp.toLong())
      }
    }
  }

  public override suspend fun upsert(entry: PrayerLogEntry): Unit = performSuspending(__db, false,
      true) { _connection ->
    __insertAdapterOfPrayerLogEntry.insert(_connection, entry)
  }

  public override fun observeByDate(date: String): Flow<List<PrayerLogEntry>> {
    val _sql: String = "SELECT * FROM prayer_log WHERE date = ?"
    return createFlow(__db, false, arrayOf("prayer_log")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _columnIndexOfPrayerName: Int = getColumnIndexOrThrow(_stmt, "prayerName")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfIsDone: Int = getColumnIndexOrThrow(_stmt, "isDone")
        val _result: MutableList<PrayerLogEntry> = mutableListOf()
        while (_stmt.step()) {
          val _item: PrayerLogEntry
          val _tmpPrayerName: String
          _tmpPrayerName = _stmt.getText(_columnIndexOfPrayerName)
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpIsDone: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsDone).toInt()
          _tmpIsDone = _tmp != 0
          _item = PrayerLogEntry(_tmpPrayerName,_tmpDate,_tmpIsDone)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearDate(date: String) {
    val _sql: String = "DELETE FROM prayer_log WHERE date = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
