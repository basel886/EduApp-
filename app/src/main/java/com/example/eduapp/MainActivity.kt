package com.example.eduapp

import android.content.Context
import android.os.Bundle
import android.util.TypedValue
import android.view.View
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val prefsName = "edu_prefs"
    private val keyLang = "pref_lang"
    private val keySize = "pref_text_size"

    private lateinit var tvScreenTitle: TextView
    private lateinit var tvLanguageLabel: TextView
    private lateinit var rgLanguage: RadioGroup
    private lateinit var rbEnglish: RadioButton
    private lateinit var rbArabic: RadioButton
    private lateinit var tvTextSizeLabel: TextView
    private lateinit var rgTextSize: RadioGroup
    private lateinit var rbSmall: RadioButton
    private lateinit var rbMedium: RadioButton
    private lateinit var rbLarge: RadioButton
    private lateinit var btnSave: Button
    private lateinit var tvLessonTitle: TextView
    private lateinit var tvLessonBody: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvScreenTitle = findViewById(R.id.tvScreenTitle)
        tvLanguageLabel = findViewById(R.id.tvLanguageLabel)
        rgLanguage = findViewById(R.id.rgLanguage)
        rbEnglish = findViewById(R.id.rbEnglish)
        rbArabic = findViewById(R.id.rbArabic)
        tvTextSizeLabel = findViewById(R.id.tvTextSizeLabel)
        rgTextSize = findViewById(R.id.rgTextSize)
        rbSmall = findViewById(R.id.rbSmall)
        rbMedium = findViewById(R.id.rbMedium)
        rbLarge = findViewById(R.id.rbLarge)
        btnSave = findViewById(R.id.btnSave)
        tvLessonTitle = findViewById(R.id.tvLessonTitle)
        tvLessonBody = findViewById(R.id.tvLessonBody)

        val prefs = getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val savedLang = prefs.getString(keyLang, "en") ?: "en"
        val savedSize = prefs.getString(keySize, "Medium") ?: "Medium"

        applyPreferences(savedLang, savedSize)

        btnSave.setOnClickListener {
            val selectedLang = if (rbArabic.isChecked) "ar" else "en"
            val selectedSize = when {
                rbSmall.isChecked -> "Small"
                rbLarge.isChecked -> "Large"
                else -> "Medium"
            }

            prefs.edit()
                .putString(keyLang, selectedLang)
                .putString(keySize, selectedSize)
                .apply()

            applyPreferences(selectedLang, selectedSize)
            Toast.makeText(
                this,
                if (selectedLang == "ar") "تم حفظ الإعدادات" else "Preferences saved",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun applyPreferences(lang: String, sizeMode: String) {
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        @Suppress("DEPRECATION")
        resources.updateConfiguration(config, resources.displayMetrics)

        window.decorView.layoutDirection =
            if (lang == "ar") View.LAYOUT_DIRECTION_RTL else View.LAYOUT_DIRECTION_LTR

        if (lang == "ar") {
            rbEnglish.isChecked = false
            rbArabic.isChecked = true
            tvScreenTitle.text = "تفضيلات المحتوى التعليمي"
            tvLanguageLabel.text = "اللغة"
            tvTextSizeLabel.text = "حجم النص"
            btnSave.text = "حفظ التفضيلات"
            tvLessonTitle.text = "نص تجريبي"
            tvLessonBody.text = "أهلا وسهلا بكم في مادة تطوير تطبيقات الموبايل  , معكم المهندس باسل "
        } else {
            rbArabic.isChecked = false
            rbEnglish.isChecked = true
            tvScreenTitle.text = "Educational Preferences"
            tvLanguageLabel.text = "Language"
            tvTextSizeLabel.text = "Text Size"
            btnSave.text = "Save Preferences"
            tvLessonTitle.text = "Text Sample"
            tvLessonBody.text = "Welcome to the Mobile App Development course, with Engineer Basel"
        }

        when (sizeMode) {
            "Small" -> rbSmall.isChecked = true
            "Large" -> rbLarge.isChecked = true
            else -> rbMedium.isChecked = true
        }

        val bodySizeSp = when (sizeMode) {
            "Small" -> 14f
            "Large" -> 22f
            else -> 18f
        }
        val titleSizeSp = bodySizeSp + 4f

        tvLessonTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, titleSizeSp)
        tvLessonBody.setTextSize(TypedValue.COMPLEX_UNIT_SP, bodySizeSp)
    }
}