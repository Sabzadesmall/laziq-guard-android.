package com.laziq.guard

import android.content.Context
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object Store {

    private const val PREFS = "laziq_guard"
    private const val START_DATE = "start_date"

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun getDays(context: Context): Long {
        val p = prefs(context)

        if (!p.contains(START_DATE)) {
            p.edit().putString(
                START_DATE,
                LocalDate.now().toString()
            ).apply()
        }

        val start = LocalDate.parse(
            p.getString(START_DATE, LocalDate.now().toString())
        )

        return ChronoUnit.DAYS.between(start, LocalDate.now()) + 1
    }

    fun getEscapes(context: Context) =
        prefs(context).getInt("escapes", 0)

    fun getMissions(context: Context) =
        prefs(context).getInt("missions", 0)

    fun completedMission(context: Context) {
        prefs(context).edit()
            .putInt("missions", getMissions(context) + 1)
            .apply()
    }

    fun escapedUrge(context: Context) {
        prefs(context).edit()
            .putInt("escapes", getEscapes(context) + 1)
            .apply()
    }
}
