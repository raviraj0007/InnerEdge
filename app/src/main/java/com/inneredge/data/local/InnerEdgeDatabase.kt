package com.inneredge.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [TradeEntity::class], version = 2, exportSchema = false)
abstract class InnerEdgeDatabase : RoomDatabase() {
    abstract fun tradeDao(): TradeDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE trades ADD COLUMN pnl REAL NOT NULL DEFAULT 0.0")
                db.execSQL("ALTER TABLE trades ADD COLUMN quantity REAL NOT NULL DEFAULT 0.0")
                db.execSQL("ALTER TABLE trades ADD COLUMN notes TEXT")
            }
        }
    }
}
