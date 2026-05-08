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

import android.net.Uri
import android.util.Log

import java.io.IOException
import java.net.HttpURLConnection
import java.net.MalformedURLException
import java.net.URL
import java.util.Scanner

object NetworkUtils {

    private val TAG = NetworkUtils::class.java.simpleName

    private const val DYNAMIC_WEATHER_URL =
        "https://andfun-weather.udacity.com/weather"

    private const val STATIC_WEATHER_URL =
        "https://andfun-weather.udacity.com/staticweather"

    private const val FORECAST_BASE_URL = STATIC_WEATHER_URL

    private const val format = "json"
    private const val units = "metric"
    private const val numDays = 14

    private const val QUERY_PARAM = "q"
    private const val LAT_PARAM = "lat"
    private const val LON_PARAM = "lon"
    private const val FORMAT_PARAM = "mode"
    private const val UNITS_PARAM = "units"
    private const val DAYS_PARAM = "cnt"

    @JvmStatic
    fun buildUrl(locationQuery: String): URL? {
        val builtUri = Uri.parse(FORECAST_BASE_URL).buildUpon()
            .appendQueryParameter(QUERY_PARAM, locationQuery)
            .appendQueryParameter(FORMAT_PARAM, format)
            .appendQueryParameter(UNITS_PARAM, units)
            .appendQueryParameter(DAYS_PARAM, numDays.toString())
            .build()

        var url: URL? = null
        try {
            url = URL(builtUri.toString())
        } catch (e: MalformedURLException) {
            e.printStackTrace()
        }

        Log.v(TAG, "Built URI $url")

        return url
    }

    @JvmStatic
    fun buildUrl(lat: Double?, lon: Double?): URL? {
        /** This will be implemented in a future lesson **/
        return null
    }

    @JvmStatic
    @Throws(IOException::class)
    fun getResponseFromHttpUrl(url: URL): String? {
        val urlConnection = url.openConnection() as HttpURLConnection
        try {
            val `in` = urlConnection.inputStream

            val scanner = Scanner(`in`)
            scanner.useDelimiter("\\A")

            return if (scanner.hasNext()) {
                scanner.next()
            } else {
                null
            }
        } finally {
            urlConnection.disconnect()
        }
    }
}
