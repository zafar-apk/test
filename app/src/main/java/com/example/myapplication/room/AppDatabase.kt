package com.example.myapplication.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [WeatherEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun weatherDao(): WeatherDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(ctx: Context): AppDatabase = instance ?: Room.databaseBuilder(
            context = ctx,
            klass = AppDatabase::class.java,
            name = "database-name"
        ).build()
    }
}