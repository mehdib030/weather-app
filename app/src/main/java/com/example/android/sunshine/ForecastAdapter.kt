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
package com.example.android.sunshine

import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class ForecastAdapter(private val mClickHandler: ForecastAdapterOnClickHandler) :
    RecyclerView.Adapter<ForecastAdapter.ForecastAdapterViewHolder>() {

    private var mWeatherData: Array<String>? = null

    interface ForecastAdapterOnClickHandler {
        fun onClick(weatherForDay: String)
    }

    inner class ForecastAdapterViewHolder(view: View) :
        RecyclerView.ViewHolder(view), View.OnClickListener {

        val mWeatherTextView: TextView = view.findViewById(R.id.tv_weather_data)

        init {
            view.setOnClickListener(this)
        }

        override fun onClick(v: View) {
            val adapterPosition = adapterPosition
            val weatherForDay = mWeatherData!![adapterPosition]
            mClickHandler.onClick(weatherForDay)
        }
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ForecastAdapterViewHolder {
        val context = viewGroup.context
        val layoutIdForListItem = R.layout.forecast_list_item
        val inflater = LayoutInflater.from(context)

        val view = inflater.inflate(layoutIdForListItem, viewGroup, false)
        return ForecastAdapterViewHolder(view)
    }

    override fun onBindViewHolder(forecastAdapterViewHolder: ForecastAdapterViewHolder, position: Int) {
        val weatherForThisDay = mWeatherData!![position]
        forecastAdapterViewHolder.mWeatherTextView.text = weatherForThisDay
    }

    override fun getItemCount(): Int {
        return mWeatherData?.size ?: 0
    }

    fun setWeatherData(weatherData: Array<String>?) {
        mWeatherData = weatherData
        notifyDataSetChanged()
    }
}
