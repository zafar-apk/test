package com.example.myapplication.data

import com.example.myapplication.room.WeatherDao
import com.example.myapplication.room.WeatherEntity

class WeatherLocalStorage(val dao: WeatherDao) {

    suspend fun saveWeather(city: String, weather: String, date: Long) {
        val entity = WeatherEntity(city = city, weather = weather, date = date)
        dao.insert(entity)
    }

    suspend fun getWeather(city: String, date: Long): String? {
        val entity = dao.getByCity(city, date)
        return entity?.weather
    }
}