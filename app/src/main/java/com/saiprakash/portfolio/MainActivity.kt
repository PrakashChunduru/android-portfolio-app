package com.saiprakash.portfolio

import android.content.Intent; import android.net.Uri; import android.os.Bundle; import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val skills = listOf(
        "Kotlin" to 90, "Java" to 80, "Android SDK" to 88, "Jetpack Compose" to 72,
        "Firebase" to 78, "REST APIs" to 85, "Room Database" to 82, "MVVM" to 86, "Git" to 90
    )
    private val projects = listOf(
        Triple("🛒 E-Commerce App", "Full shopping app with cart, Stripe payments & product search", "Kotlin · Firebase · Stripe · Room"),
        Triple("☁️ Weather App", "7-day forecast with location detection & animated weather icons", "Kotlin · Retrofit · OpenWeather API"),
        Triple("💬 Real-time Chat", "Firebase messaging with push notifications & image sharing", "Kotlin · Firebase · FCM · Glide"),
        Triple("💪 Fitness Tracker", "Step counter, calorie tracker, workout log & BMI calculator", "Kotlin · SensorManager · Room · Charts"),
        Triple("📰 News Reader", "Aggregated news with offline caching & bookmarking feature", "Kotlin · NewsAPI · Room · Retrofit")
    )
    private val experience = listOf(
        Triple("Android Developer", "Tech Innovations Pvt. Ltd · Hyderabad", "Jan 2025 – Present"),
        Triple("Junior Android Developer", "AppStudio India · Bangalore", "Jun 2023 – Dec 2024"),
        Triple("Android Intern", "MobileFirst Labs · Remote", "Jan 2023 – May 2023")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setupHeader(); setupSkills(); setupProjects(); setupExperience(); setupContact()
    }

    private fun setupHeader() {
        findViewById<TextView>(R.id.tvName).text = "Sai Prakash Chunduru"
        findViewById<TextView>(R.id.tvRole).text = "Android Developer  |  Kotlin Enthusiast"
        findViewById<TextView>(R.id.tvBio).text  =
            "3+ years building Android apps used by 10,000+ users. Passionate about clean architecture, " +
            "beautiful UI design, and performance optimization. Open source contributor."
    }
    private fun setupSkills() {
        val c = findViewById<LinearLayout>(R.id.skillsContainer)
        skills.forEach { (name, level) ->
            c.addView(TextView(this).apply { text = "$name  ($level%)"; setPadding(0,8,0,2); textSize = 14f })
            c.addView(ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
                max = 100; progress = level
                layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 24).apply { bottomMargin = 10 }
            })
        }
    }
    private fun setupProjects() {
        val c = findViewById<LinearLayout>(R.id.projectsContainer)
        projects.forEach { (t, desc, tech) ->
            LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL; setPadding(0, 14, 0, 14)
                addView(TextView(context).apply { text = t; textSize = 16f; setTypeface(null, android.graphics.Typeface.BOLD) })
                addView(TextView(context).apply { text = desc; textSize = 13f; setTextColor(0xFF444444.toInt()) })
                addView(TextView(context).apply { text = "🛠  $tech"; textSize = 12f; setTextColor(0xFF1565C0.toInt()) })
                setOnClickListener { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/PrakashChunduru"))) }
            }.also { c.addView(it) }
        }
    }
    private fun setupExperience() {
        val c = findViewById<LinearLayout>(R.id.expContainer)
        experience.forEach { (role, co, per) ->
            LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL; setPadding(0, 10, 0, 10)
                addView(TextView(context).apply { text = role; textSize = 15f; setTypeface(null, android.graphics.Typeface.BOLD) })
                addView(TextView(context).apply { text = "$co  •  $per"; textSize = 13f; setTextColor(0xFF555555.toInt()) })
            }.also { c.addView(it) }
        }
    }
    private fun setupContact() {
        findViewById<Button>(R.id.btnGitHub).setOnClickListener   { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/PrakashChunduru"))) }
        findViewById<Button>(R.id.btnLinkedIn).setOnClickListener { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://linkedin.com/in/saiprakash"))) }
        findViewById<Button>(R.id.btnEmail).setOnClickListener    { startActivity(Intent(Intent.ACTION_SENDTO).apply { data = Uri.parse("mailto:saiprakash2216@gmail.com") }) }
    }
}
