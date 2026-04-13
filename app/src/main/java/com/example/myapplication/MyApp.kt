package com.example.myapplication

import android.app.Application
import com.example.myapplication.room.AppDatabase

class MyApp: Application() {

    val database: AppDatabase by lazy {
        AppDatabase.getInstance(this)
    }
}