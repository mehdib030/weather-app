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
package com.example.android.sunshine.data

import android.content.Context

object SunshinePreferences {

    const val PREF_CITY_NAME = "city_name"
    const val PREF_COORD_LAT = "coord_lat"
    const val PREF_COORD_LONG = "coord_long"

    private const val DEFAULT_WEATHER_LOCATION = "94043,USA"
    private val DEFAULT_WEATHER_COORDINATES = doubleArrayOf(37.4284, 122.0724)

    private const val DEFAULT_MAP_LOCATION =
        "1600 Amphitheatre Parkway, Mountain View, CA 94043"

    @JvmStatic
    fun setLocationDetails(c: Context, cityName: String, lat: Double, lon: Double) {
        /** This will be implemented in a future lesson **/
    }

    @JvmStatic
    fun setLocation(c: Context, locationSetting: String, lat: Double, lon: Double) {
        /** This will be implemented in a future lesson **/
    }

    @JvmStatic
    fun resetLocationCoordinates(c: Context) {
        /** This will be implemented in a future lesson **/
    }

    @JvmStatic
    fun getPreferredWeatherLocation(context: Context): String {
        /** This will be implemented in a future lesson **/
        return getDefaultWeatherLocation()
    }

    @JvmStatic
    fun isMetric(context: Context): Boolean {
        /** This will be implemented in a future lesson **/
        return true
    }

    @JvmStatic
    fun getLocationCoordinates(context: Context): DoubleArray {
        return getDefaultWeatherCoordinates()
    }

    @JvmStatic
    fun isLocationLatLonAvailable(context: Context): Boolean {
        /** This will be implemented in a future lesson **/
        return false
    }

    private fun getDefaultWeatherLocation(): String {
        /** This will be implemented in a future lesson **/
        return DEFAULT_WEATHER_LOCATION
    }

    @JvmStatic
    fun getDefaultWeatherCoordinates(): DoubleArray {
        /** This will be implemented in a future lesson **/
        return DEFAULT_WEATHER_COORDINATES
    }
}
