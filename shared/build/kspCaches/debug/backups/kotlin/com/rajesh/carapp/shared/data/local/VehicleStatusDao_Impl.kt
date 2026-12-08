package com.rajesh.carapp.shared.`data`.local

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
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
public class VehicleStatusDao_Impl(
  __db: RoomDatabase,
) : VehicleStatusDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfVehicleStatusEntity: EntityInsertAdapter<VehicleStatusEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfVehicleStatusEntity = object : EntityInsertAdapter<VehicleStatusEntity>()
        {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `vehicle_status` (`id`,`label`,`value`,`detail`) VALUES (?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: VehicleStatusEntity) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.label)
        statement.bindText(3, entity.value)
        statement.bindText(4, entity.detail)
      }
    }
  }

  public override suspend fun insertAll(items: List<VehicleStatusEntity>): Unit =
      performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfVehicleStatusEntity.insert(_connection, items)
  }

  public override fun observeAll(): Flow<List<VehicleStatusEntity>> {
    val _sql: String = "SELECT * FROM vehicle_status ORDER BY id"
    return createFlow(__db, false, arrayOf("vehicle_status")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfLabel: Int = getColumnIndexOrThrow(_stmt, "label")
        val _columnIndexOfValue: Int = getColumnIndexOrThrow(_stmt, "value")
        val _columnIndexOfDetail: Int = getColumnIndexOrThrow(_stmt, "detail")
        val _result: MutableList<VehicleStatusEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: VehicleStatusEntity
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpLabel: String
          _tmpLabel = _stmt.getText(_columnIndexOfLabel)
          val _tmpValue: String
          _tmpValue = _stmt.getText(_columnIndexOfValue)
          val _tmpDetail: String
          _tmpDetail = _stmt.getText(_columnIndexOfDetail)
          _item = VehicleStatusEntity(_tmpId,_tmpLabel,_tmpValue,_tmpDetail)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun count(): Int {
    val _sql: String = "SELECT COUNT(*) FROM vehicle_status"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
