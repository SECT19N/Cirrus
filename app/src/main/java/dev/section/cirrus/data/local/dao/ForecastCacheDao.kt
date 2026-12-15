package dev.section.cirrus.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import dev.section.cirrus.data.local.entity.ForecastCacheEntity

@Dao
interface ForecastCacheDao {
    @Query("SELECT * FROM forecast_cache WHERE `query` = :query")
    suspend fun get(query: String): ForecastCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: ForecastCacheEntity)

    @Query("DELETE FROM forecast_cache")
    suspend fun clear()
}
