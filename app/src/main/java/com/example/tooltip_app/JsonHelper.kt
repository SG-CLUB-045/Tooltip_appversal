package com.example.tooltip_app

import android.content.Context
import com.google.gson.Gson

object JsonHelper {

    fun loadTooltips(context: Context): TooltipResponse {

        val json = context.assets
            .open("tooltips.json")
            .bufferedReader()
            .use { it.readText() }

        return Gson().fromJson(
            json,
            TooltipResponse::class.java
        )
    }
}