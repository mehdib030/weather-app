/*
 * Copyright (C) 2016 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.android.sunshine.utilities

import android.content.ContentValues
import android.content.Context

import org.json.JSONException
import org.json.JSONObject

import java.net.HttpURLConnection

object OpenWeatherJsonUtils {

    @JvmStatic
    @Throws(JSONException::class)
    fun getSimpleWeatherStringsFromJson(context: Context, forecastJsonStr: String): Array<String>? {
        val OWM_LIST = "list"
        val OWM_TEMPERATURE = "temp"
        val OWM_MAX = "max"
        val OWM_MIN = "min"
        val OWM_WEATHER = "weather"
        val OWM_DESCRIPTION = "main"
        val OWM_MESSAGE_CODE = "cod"

        val forecastJson = JSONObject(forecastJsonStr)

        if (forecastJson.has(OWM_MESSAGE_CODE)) {
            val errorCode = forecastJson.getInt(OWM_MESSAGE_CODE)

            when (errorCode) {
                HttpURLConnection.HTTP_OK -> { }
                HttpURLConnection.HTTP_NOT_FOUND -> return null
                else -> return null
            }
        }

        val weatherArray = forecastJson.getJSONArray(OWM_LIST)

        val parsedWeatherData = Array(weatherArray.length()) { "" }

        val localDate = System.currentTimeMillis()
        val utcDate = SunshineDateUtils.getUTCDateFromLocal(localDate)
        val startDay = SunshineDateUtils.normalizeDate(utcDate)

        for (i in 0 until weatherArray.length()) {
            val dateTimeMillis = startDay + SunshineDateUtils.DAY_IN_MILLIS * i
            val date = SunshineDateUtils.getFriendlyDateString(context, dateTimeMillis, false)

            val dayForecast = weatherArray.getJSONObject(i)

            val weatherObject = dayForecast.getJSONArray(OWM_WEATHER).getJSONObject(0)
            val description = weatherObject.getString(OWM_DESCRIPTION)

            val temperatureObject = dayForecast.getJSONObject(OWM_TEMPERATURE)
            val high = temperatureObject.getDouble(OWM_MAX)
            val low = temperatureObject.getDouble(OWM_MIN)
            val highAndLow = SunshineWeatherUtils.formatHighLows(context, high, low)

            parsedWeatherData[i] = "$date - $description - $highAndLow"
        }

        return parsedWeatherData
    }

    @JvmStatic
    fun getFullWeatherDataFromJson(context: Context, forecastJsonStr: String): Array<ContentValues>? {
        /** This will be implemented in a future lesson **/
        return null
    }
}
