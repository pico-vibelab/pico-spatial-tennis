package com.example.spatialtennis

import android.content.res.Configuration
import androidx.test.platform.app.InstrumentationRegistry
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Test

class EnglishResourcesTest {
    @Test
    fun englishDefaultsAndFormattedMessagesWorkAcrossSystemLocales() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        for (tag in listOf("en-US", "zh-CN", "ja-JP")) {
            val configuration = Configuration(context.resources.configuration).apply {
                setLocale(Locale.forLanguageTag(tag))
            }
            val localized = context.createConfigurationContext(configuration)
            assertEquals("PICO Spatial Tennis", localized.getString(R.string.app_name))
            assertEquals("Tyger, pick a challenger", localized.getString(R.string.tennis_choose_challenger))
            assertEquals("Selected · Ruby", localized.getString(R.string.tennis_selected_opponent, "Ruby"))
            assertEquals("Titles 2 · Best stage 3/3", localized.getString(R.string.tennis_cup_progress, 2, 3))
            assertEquals("First to 7 · Win by 2", localized.getString(R.string.tennis_score_rule, 7))
            assertEquals("Skill 75%", localized.getString(R.string.tennis_skill_energy, 75))
            assertEquals("Best rally (shots): 8", localized.getString(R.string.tennis_best_rally, 8))
        }
    }
}
