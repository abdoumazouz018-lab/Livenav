package com.abdou.livenav

import android.content.Context

/** حفظ اختيارات المستخدم (المظهر حالياً). */
object Prefs {
    private const val FILE = "nav_prefs"

    fun getTheme(c: Context): String =
        c.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString("theme", "dark") ?: "dark"

    fun setTheme(c: Context, value: String) {
        c.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString("theme", value).apply()
    }
}
