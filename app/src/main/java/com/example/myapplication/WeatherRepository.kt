package com.example.myapplication

import com.example.myapplication.data.WeatherApi
import com.example.myapplication.data.WeatherLocalStorage
import java.util.Calendar

class WeatherRepository(
    private val api: WeatherApi,
    private val localStorage: WeatherLocalStorage
) {

    suspend fun getWeather(city: String): Result<String> {
        val date = System.currentTimeMillis().toDayStart()
        // Сначала пробуем получить данные из локального хранилища
        val localWeather = localStorage.getWeather(city, date)
        return if (localWeather != null) {
            Result.Data(localWeather)
        } else {
            // Если данных нет или они устарели, запрашиваем их из API
            val weather = api.getWeather(city)
            if (weather is Result.Data) {
                localStorage.saveWeather(city, weather.data, date)
            }
            weather
        }
    }

    private fun Long.toDayStart(): Long {
        return Calendar.getInstance().apply {
            timeInMillis = this@toDayStart
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }
}