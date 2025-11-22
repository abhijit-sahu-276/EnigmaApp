package com.example.enigmaapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.EnigmaApp.Achievement

class AchievementActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_achievement)

        val rvAchievements = findViewById<RecyclerView>(R.id.rv_achievements)
        rvAchievements.layoutManager = LinearLayoutManager(this)

        val achievementsList = listOf(
            Achievement("Won Hackathon 2024", "Our team secured 1st place in National Hackathon."),
            Achievement("Best Club Award", "VSSUT recognized Enigma as the best coding club."),
            Achievement("50+ Projects Completed"),
            Achievement("Hosted Tech Workshops"),
            Achievement("Published Blogs & Articles")
        )

        val adapter = AchievementAdapter(achievementsList)
        rvAchievements.adapter = adapter
    }
}
