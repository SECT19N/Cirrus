package dev.section.cirrus.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "forecast_cache")
data class ForecastCacheEntity(
    @PrimaryKey val query: String,
    val json: String,
    val fetchedAt: Long,
)
