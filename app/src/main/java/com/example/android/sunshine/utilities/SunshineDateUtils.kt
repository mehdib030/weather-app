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

import android.content.Context
import android.text.format.DateUtils

import com.example.android.sunshine.R

import java.text.SimpleDateFormat
import java.util.TimeZone

object SunshineDateUtils {

    const val SECOND_IN_MILLIS = 1000L
    const val MINUTE_IN_MILLIS = SECOND_IN_MILLIS * 60
    const val HOUR_IN_MILLIS = MINUTE_IN_MILLIS * 60
    const val DAY_IN_MILLIS = HOUR_IN_MILLIS * 24

    @JvmStatic
    fun getDayNumber(date: Long): Long {
        val tz = TimeZone.getDefault()
        val gmtOffset = tz.getOffset(date).toLong()
        return (date + gmtOffset) / DAY_IN_MILLIS
    }

    @JvmStatic
    fun normalizeDate(date: Long): Long {
        return date / DAY_IN_MILLIS * DAY_IN_MILLIS
    }

    @JvmStatic
    fun getLocalDateFromUTC(utcDate: Long): Long {
        val tz = TimeZone.getDefault()
        val gmtOffset = tz.getOffset(utcDate).toLong()
        return utcDate - gmtOffset
    }

    @JvmStatic
    fun getUTCDateFromLocal(localDate: Long): Long {
        val tz = TimeZone.getDefault()
        val gmtOffset = tz.getOffset(localDate).toLong()
        return localDate + gmtOffset
    }

    @JvmStatic
    fun getFriendlyDateString(context: Context, dateInMillis: Long, showFullDate: Boolean): String {
        val localDate = getLocalDateFromUTC(dateInMillis)
        val dayNumber = getDayNumber(localDate)
        val currentDayNumber = getDayNumber(System.currentTimeMillis())

        if (dayNumber == currentDayNumber || showFullDate) {
            val dayName = getDayName(context, localDate)
            val readableDate = getReadableDateString(context, localDate)
            return if (dayNumber - currentDayNumber < 2) {
                val localizedDayName = SimpleDateFormat("EEEE").format(localDate)
                readableDate.replace(localizedDayName, dayName)
            } else {
                readableDate
            }
        } else if (dayNumber < currentDayNumber + 7) {
            return getDayName(context, localDate)
        } else {
            val flags = (DateUtils.FORMAT_SHOW_DATE
                    or DateUtils.FORMAT_NO_YEAR
                    or DateUtils.FORMAT_ABBREV_ALL
                    or DateUtils.FORMAT_SHOW_WEEKDAY)

            return DateUtils.formatDateTime(context, localDate, flags)
        }
    }

    private fun getReadableDateString(context: Context, timeInMillis: Long): String {
        val flags = (DateUtils.FORMAT_SHOW_DATE
                or DateUtils.FORMAT_NO_YEAR
                or DateUtils.FORMAT_SHOW_WEEKDAY)

        return DateUtils.formatDateTime(context, timeInMillis, flags)
    }

    private fun getDayName(context: Context, dateInMillis: Long): String {
        val dayNumber = getDayNumber(dateInMillis)
        val currentDayNumber = getDayNumber(System.currentTimeMillis())
        return when {
            dayNumber == currentDayNumber -> context.getString(R.string.today)
            dayNumber == currentDayNumber + 1 -> context.getString(R.string.tomorrow)
            else -> SimpleDateFormat("EEEE").format(dateInMillis)
        }
    }
}
