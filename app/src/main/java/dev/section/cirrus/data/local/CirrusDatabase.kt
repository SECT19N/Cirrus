package dev.section.cirrus.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import dev.section.cirrus.data.local.dao.ForecastCacheDao
import dev.section.cirrus.data.local.entity.ForecastCacheEntity

@Database(entities = [ForecastCacheEntity::class], version = 1, exportSchema = false)
abstract class CirrusDatabase : RoomDatabase() {
    abstract fun forecastCacheDao(): ForecastCacheDao
}
