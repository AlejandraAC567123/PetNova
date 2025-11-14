package com.example.petcollarapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.petcollarapp.data.local.entities.Routine
import com.example.petcollarapp.data.local.dao.RoutineDao
import com.example.petcollarapp.data.local.dao.ConfigDao
import com.example.petcollarapp.data.local.dao.RecommendationDao

@Database(
    entities = [User::class, Pet::class, Alarm::class, Routine::class, com.example.petcollarapp.data.local.entities.Config::class, com.example.petcollarapp.data.local.entities.Recommendation::class],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun petDao(): PetDao
    abstract fun alarmDao(): AlarmDao

    // Nuevos DAOs
    abstract fun routineDao(): RoutineDao
    abstract fun configDao(): ConfigDao
    abstract fun recommendationDao(): RecommendationDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "petcollar_database"
                )
                    // En desarrollo puede quedarse, en producción usar migraciones específicas
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


