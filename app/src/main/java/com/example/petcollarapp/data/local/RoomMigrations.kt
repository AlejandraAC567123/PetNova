package com.example.petcollarapp.data.local

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object RoomMigrations {
    val MIGRATION_1_2 = object: Migration(1,2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            // add configs table if missing
            database.execSQL("CREATE TABLE IF NOT EXISTS `configs` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, PRIMARY KEY(`key`))")
            // add recommendations
            database.execSQL(
                "CREATE TABLE IF NOT EXISTS `recommendations` (`id` TEXT NOT NULL, `title` TEXT, `content` TEXT, `category` TEXT, `updatedAt` INTEGER, PRIMARY KEY(`id`))"
            )
            // add needSync column to routines if not exists (be careful — adapt to your current schema)
            try {
                database.execSQL("ALTER TABLE `routines` ADD COLUMN `needsSync` INTEGER DEFAULT 1")
            } catch (e: Exception) { /* might already exist */ }
        }
    }
}
