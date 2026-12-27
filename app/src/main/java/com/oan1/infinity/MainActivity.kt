package com.oan1.infinity

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(5, 10, 25)
    private val blue = Color.rgb(0, 170, 255)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 25, 22, 35)
        }

        fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                if (bold) setTypeface(null, Typeface.BOLD)
                setPadding(8, 12, 8, 12)
            }
        }

        fun panel(): LinearLayout {
            return LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(14, 12, 14, 12)
                background = GradientDrawable().apply {
                    setColor(Color.rgb(13, 25, 48))
                    cornerRadius = 24f
                    setStroke(2, Color.rgb(0, 95, 160))
                }
            }
        }

        content.addView(
            text("♾ OAN1 INFINITY", 27f, blue, true)
        )

        content.addView(
            text("TRANSCENDENCE Ω", 17f, white, true)
        )

        content.addView(
            text("ADVANCED ANDROID SECURITY", 12f, blue)
        )

        val status = panel()
        status.addView(text("مركز الحماية الرئيسي", 21f, white, true))
        status.addView(text("● التطبيق يعمل", 16f, Color.GREEN))
        status.addView(
            text(
                "لم يتم إجراء فحص أمني بعد",
                14f,
                Color.LTGRAY
            )
        )

        content.addView(status)

        content.addView(
            text("منظومات الحماية", 22f, white, true)
        )

        val modules = listOf(
            "🛡 فحص أمان التطبيقات",
            "🌐 مراقبة حالة الشبكة",
            "🔐 سلامة النظام",
            "🧠 تحليل الذكاء الاصطناعي",
            "🌍 الاستخبارات الأمنية العالمية",
            "📋 سجل الأحداث الأمنية",
            "🧪 مختبر الاختبارات",
            "♻ التحقق من الاستعادة"
        )

        modules.forEach { name ->
            val card = panel()
            card.addView(text(name, 17f, white, true))
            card.setOnClickListener {
                Toast.makeText(
                    this,
                    "هذه الوحدة قيد التطوير والاختبار",
                    Toast.LENGTH_SHORT
                ).show()
            }

            val params = LinearLayout.LayoutParams(
                -1, -2
            ).apply {
                setMargins(0, 8, 0, 8)
            }

            content.addView(card, params)
        }

        val footer = panel()
        footer.addView(
            text("OAN1 INFINITY", 18f, blue, true)
        )
        footer.addView(
            text("Security • Privacy • Integrity", 12f, white)
        )
        footer.addView(
            text("Version 1.0.0 — Initial Development", 11f, Color.LTGRAY)
        )

        content.addView(footer)

        scroll.addView(content)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        setContentView(root)
    }
}
