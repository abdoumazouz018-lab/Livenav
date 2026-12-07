package com.abdou.livenav

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/** شاشة بسيطة لاختيار المظهر. تتوسع في المرحلة 2. */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val ctx = this
        val pad = (20 * resources.displayMetrics.density).toInt()

        val root = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad * 2, pad, pad)
        }
        root.addView(TextView(ctx).apply {
            text = "اختر مظهر الودجت"
            textSize = 22f
            gravity = Gravity.CENTER
        })

        val options = listOf(
            "dark" to "داكن (Dark)",
            "light" to "فاتح (Light)",
            "glass" to "زجاجي (Glass)"
        )
        for ((key, label) in options) {
            root.addView(Button(ctx).apply {
                text = label
                setOnClickListener {
                    Prefs.setTheme(ctx, key)
                    CoroutineScope(Dispatchers.Main).launch { NavWidget().updateAll(ctx) }
                    Toast.makeText(ctx, "تم: $label", Toast.LENGTH_SHORT).show()
                }
            })
        }

        root.addView(TextView(ctx).apply {
            text = "\nلإضافة الودجت: اضغط مطولاً على فراغ في الشاشة الرئيسية ← الأدوات (Widgets) ← Live Navigation."
            textSize = 15f
        })
        setContentView(root)
    }
}
