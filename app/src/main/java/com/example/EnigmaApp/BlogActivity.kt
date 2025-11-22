package com.example.enigmaapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BlogActivity : AppCompatActivity() {

    companion object {
        val blogsList = listOf(
            Blog(
                "Understanding Kotlin Coroutines",
                "Coroutines simplify async programming.",
                "Full post explaining how coroutines work, including suspend functions, scopes, and structured concurrency..."
            ),
            Blog(
                "Mastering Jetpack Compose",
                "Declarative UI in Android.",
                "Full post covering layouts, recomposition, and state management in Jetpack Compose..."
            ),
            Blog(
                "Room Database Deep Dive",
                "Offline data made easy.",
                "Full post about Room setup, DAOs, entities, and LiveData integration..."
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_blog)

        val rvBlogs = findViewById<RecyclerView>(R.id.rv_blogs)
        rvBlogs.layoutManager = LinearLayoutManager(this)
        rvBlogs.adapter = BlogAdapter(blogsList)
    }
}
