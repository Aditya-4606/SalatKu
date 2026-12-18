package com.example.shalatku.`data`

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class SalatKuDatabase_Impl : SalatKuDatabase() {
  private val _prayerLogDao: Lazy<PrayerLogDao> = lazy {
    PrayerLogDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1,
        "696cfbfd0f1f9990966da1b210e28419", "5cfc623177e9d6c07c2f238cf120664b") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `prayer_log` (`prayerName` TEXT NOT NULL, `date` TEXT NOT NULL, `isDone` INTEGER NOT NULL, PRIMARY KEY(`prayerName`, `date`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '696cfbfd0f1f9990966da1b210e28419')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `prayer_log`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsPrayerLog: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPrayerLog.put("prayerName", TableInfo.Column("prayerName", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsPrayerLog.put("date", TableInfo.Column("date", "TEXT", true, 2, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsPrayerLog.put("isDone", TableInfo.Column("isDone", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPrayerLog: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPrayerLog: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPrayerLog: TableInfo = TableInfo("prayer_log", _columnsPrayerLog,
            _foreignKeysPrayerLog, _indicesPrayerLog)
        val _existingPrayerLog: TableInfo = read(connection, "prayer_log")
        if (!_infoPrayerLog.equals(_existingPrayerLog)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |prayer_log(com.example.shalatku.data.PrayerLogEntry).
              | Expected:
              |""".trimMargin() + _infoPrayerLog + """
              |
              | Found:
              |""".trimMargin() + _existingPrayerLog)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "prayer_log")
  }

  public override fun clearAllTables() {
    super.performClear(false, "prayer_log")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(PrayerLogDao::class, PrayerLogDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun prayerLogDao(): PrayerLogDao = _prayerLogDao.value
}
