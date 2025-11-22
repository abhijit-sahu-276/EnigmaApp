package com.example.enigmaapp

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

class DomainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var contentBinding: ContentMainBinding
    private lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_domain)

        val rvDomains = findViewById<RecyclerView>(R.id.rv_domains)
        rvDomains.layoutManager = LinearLayoutManager(this)

        // Domain list with 3–4 line descriptions
        val domainsList = listOf(
            Domain(
                "Web Development",
                "Comprised of expert developers, we specialize in building the future of the web. Our passion lies in leveraging cutting-edge technologies to create robust, scalable, and truly exceptional web solutions",
                R.drawable.ic_web
            ),
            Domain(
                "App Development",
                "Our talented development team is dedicated to crafting cutting-edge mobile experiences across iOS and Android. We leverage modern toolchains to seamlessly integrate flawless, engaging user interfaces with robust, secure, and highly scalable cloud infrastructure.",
                R.drawable.ic_app
            ),
            Domain(
                "AI & ML",
                "Fueled by a passion for innovation, we're not just exploring AI/ML—we're shaping it. We push the boundaries by building custom, high-performance models and bringing complex ideas to life, such as crafting next-generation intelligent chatbots.",
                R.drawable.ic_aiml
            ),
            Domain(
                "Competitive Programming",
                "Let's forge our skills in the crucible of competitive programming, honing our algorithms and data structures to reach the next echelon of programming mastery",
                R.drawable.ic_cp
            ),
            Domain(
                "Cybersecurity",
                "We are a vibrant community where like-minded peers fuel each other's growth in Cyber Security. Our collective development spans the spectrum—from architecting robust, secure systems to executing rigorous ethical hacking exercises.",
                R.drawable.ic_cyber
            ),
            Domain(
                "Game Development",
                "Fueled by the latest in game development technology, the team at Enigma specializes in the core of the experience: creating addictive game mechanics and building stunningly immersive worlds.",
                R.drawable.ic_game
            ),
            Domain(
                "UI/UX Design",
                "Explore the crucial intersection of design and human behavior. At the heart of our focus is applied UI/UX: we don't just design screens; we architect seamless interactions and build memorable, high-impact user experiences using the latest design thinking.",
                R.drawable.ic_uiux
            ),
            Domain(
                "Cloud Computing",
                "We are a team of expert architects dedicated to transforming infrastructure through cloud computing. Our mission is to leverage the latest cloud technologies to deliver hyper-scalable architecture and cost-optimized, resilient deployment strategies.",
                R.drawable.ic_cloud
            ),
            Domain(
                "Outreach",
                "We strategically amplify awareness, drive community engagement, and foster collaboration through expert management of social media channels, impactful events, and compelling creative communications.",
                R.drawable.ic_gd
            )
        )

        // ✅ Adapter without click lambda — expansion handled internally
        val adapter = DomainAdapter(domainsList)
        rvDomains.adapter = adapter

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
