package com.example.enigmaapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TechTuesdayActivity : AppCompatActivity() {

    companion object {
        val techTuesdaysList = listOf(
            TechTuesday(
                "Beyond Dijkstra: Tsinghua's Algorithmic Breakthrough",
                "The algorithm underpinning shortest-path computation and network routing just received a paradigm-shifting upgrade. In August 2025, researchers at Tsinghua University unveiled a method that challenges the long-standing efficiency of Dijkstra's Algorithm.",
                "1. The new algorithm reduces computational overhead by circumventing conventional sorting mechanisms, achieving substantially faster shortest-path computation and improved asymptotic performance on large, dense and weighted graphs.\n" +
                        "2. Spearheaded by Professor Duan Ran and his research team, the work was recognized with the Best Paper Award at STOC 2025, cementing its landmark contribution significance as a algorithmic graph theory. to\n" +
                        "3. Leveraging intelligent node clustering and representative frontier selection, the algorithm enables enhanced scalability, optimized memory utilization and accelerated network potential applications in Al pathfinding, dynamic routing protocols and large-scale graph analytics."
            ),
            TechTuesday(
                "Firebase Cloud Messaging",
                "Push notifications made easy.",
                "Full post about Firebase Cloud Messaging setup and usage..."
            ),
            TechTuesday(
                "RecyclerView Optimization",
                "Boost your app performance.",
                "Full post about optimizing RecyclerView, ViewHolders, DiffUtil..."
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tech_tuesday)

        val rvTech = findViewById<RecyclerView>(R.id.rv_tech_tuesday)
        rvTech.layoutManager = LinearLayoutManager(this)
        rvTech.adapter = TechTuesdayAdapter(techTuesdaysList)
    }
}
