package com.example.wetherapp

import android.telecom.Call
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import kotlin.time.DurationUnit

interface ApiInterFace {

    @GET("weather")
    fun getWeatherData(
        @Query("q") city: String,
        @Query("appid") appid : String,
        @Query("units") units:String
    ) : retrofit2.Call<WetherApp>
}