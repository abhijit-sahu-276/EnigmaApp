package com.example.enigmaapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.enigmaapp.databinding.ContentMainBinding
import com.google.android.material.navigation.NavigationView

class TeamActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var contentBinding: ContentMainBinding
    private lateinit var toggle: ActionBarDrawerToggle

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_team)

        val rvTeam = findViewById<RecyclerView>(R.id.rv_team)
        rvTeam.layoutManager = LinearLayoutManager(this)

        val members = listOf(
            Team("Srinibas Das", "Co-ordinator", "AI/ML", "https://github.com/aryanrajguru", "https://www.linkedin.com/in/srinibas-das-473898189/", R.drawable.ic_launcher_foreground),
            Team("Sonakshi Pradhan", "Co-ordinator", "Web Dev", "https://github.com/aryanrajguru", "https://www.linkedin.com/in/sonakshi-pradhan-008b23297/", R.drawable.ic_launcher_foreground),
            Team("Aryan Rajguru", "Assistant Co-ordinator", "Web Dev", "https://github.com/aryanrajguru", "https://www.linkedin.com/in/aryan-rajguru-a1333230a/", R.drawable.ic_launcher_foreground),
            Team("Subhashree Sahu", "Assistant Co-ordinator", "Web Dev", "https://github.com/subhashree", "https://www.linkedin.com/in/subhashree-sahu-95116b371/", R.drawable.ic_launcher_foreground)
            // Add remaining members
        )

        val adapter = TeamAdapter(this, members)
        rvTeam.adapter = adapter

        // 🔹 Setup Navigation Drawer
        drawerLayout = findViewById(R.id.drawer_layout)
        val navView = findViewById<NavigationView>(R.id.nav_view)

        toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            R.string.open_drawer,
            R.string.close_drawer
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Enable the hamburger icon
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // 🔹 Handle Navigation item clicks
        navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    contentBinding.scrollMain.smoothScrollTo(0, 0)
                }
                R.id.nav_domains -> {
                    startActivity(Intent(this, DomainActivity::class.java))
                }
                R.id.nav_projects -> {
                    startActivity(Intent(this, ProjectActivity::class.java))
                }
                R.id.nav_team -> {
                    startActivity(Intent(this, TeamActivity::class.java))
                }
                R.id.nav_achievements -> {
                    startActivity(Intent(this, AchievementActivity::class.java))
                }
            }
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }
    }

    // 🔹 Make the drawer toggle work
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (toggle.onOptionsItemSelected(item)) {
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
