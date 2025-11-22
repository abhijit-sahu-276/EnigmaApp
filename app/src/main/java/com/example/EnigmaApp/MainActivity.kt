package com.example.enigmaapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.enigmaapp.databinding.ActivityMainBinding
import com.example.enigmaapp.databinding.ContentMainBinding
import com.google.android.material.navigation.NavigationView
import com.google.android.material.snackbar.Snackbar
import android.net.Uri


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var contentBinding: ContentMainBinding
    private lateinit var toggle: ActionBarDrawerToggle

    // Sample Tech Tuesdays data
    private val techList = listOf(
        TechTuesday("Beyond Dijkstra: Tsinghua's Algorithmic Breakthrough",
            "The algorithm underpinning shortest-path computation and network routing just received a paradigm-shifting upgrade. In August 2025, researchers at Tsinghua University unveiled a method that challenges the long-standing efficiency of Dijkstra's Algorithm.",
            "1. The new algorithm reduces computational overhead by circumventing conventional sorting mechanisms, achieving substantially faster shortest-path computation and improved asymptotic performance on large, dense and weighted graphs.\n" +
                    "2. Spearheaded by Professor Duan Ran and his research team, the work was recognized with the Best Paper Award at STOC 2025, cementing its landmark contribution significance as a algorithmic graph theory. to\n" +
                    "3. Leveraging intelligent node clustering and representative frontier selection, the algorithm enables enhanced scalability, optimized memory utilization and accelerated network potential applications in Al pathfinding, dynamic routing protocols and large-scale graph analytics."),
        TechTuesday("AI supercomputer in low Earth orbit", "China has launched Star Compute, the world's first wireless AI supercomputer in low Earth orbit (LEO). It marks the rise of autonomous orbital computation, capable of processing large-scale satellite data directly in space using embedded AI accelerators without downlinking to Earth.",
            "1. Star Compute features onboard GPUs, NPUs and AI accelerators, enabling it to execute tasks such as object recognition, hyperspectral imaging and RF signal classification. It forms a low-latency, mm-Wave-enabled mesh network among LEO satellites for distributed AI processing.\n" +
                "2. By shifting computation to the orbital edge, it reduces dependency on ground stations, saves downlink bandwidth and enables real-time inference. This enhances system resilience and supports autonomous operation in data-congested or denied environments.\n" +
                "3. Applications include ISR (Intelligence, Surveillance, Reconnaissance), climate analytics, disaster monitoring and satellite-based communication routing. Star Compute transforms outer space into an active AI computing domain, with broad implications for defense, telecommunications and planetary scale intelligence."),
        TechTuesday("Future quantum computers", "Future quantum computers are capable of breaking into today's strongest encryption methods in just minutes.",
            "1. Most of our current digital systems like Aadhaar authentication, ATM transactions and WhatsApp chats uses a special encryption \"RSA\" (Rivest Shamir Adleman). But it is not built to handle the insane speed and power of quantum computers. Once quantum tech becomes mainstream then these systems can be cracked almost instantly.\n" +
                "2. In present for protection, experts are developing new cryptographic methods like hash based signatures which are designed to resist quantum attacks. In India, top institutions like the Defence Research and Development Organisation (DRDO) and leading banks have already begun testing these advanced systems.\n" +
                "3. The new generation Cybercriminals are using a strategy called \"Harvest Now, Decrypt Later.\" They steal encrypted data today including chats, IDs or financial info so they can break it in the future using quantum tools. That's why tech giants like Google and several governments are already shifting to quantum resistant encryption.")
    )

    // Sample Blogs data
    private val blogList = listOf(
        Blog("Understanding Kotlin Coroutines", "Coroutines simplify async programming.", "Full post explaining how coroutines work, including suspend functions, scopes, and structured concurrency..."),
        Blog("Mastering Jetpack Compose", "Declarative UI in Android.", "Full post covering layouts, recomposition, and state management in Jetpack Compose..."),
        Blog("Room Database Deep Dive", "Offline data made easy.", "Full post about Room setup, DAOs, entities, and LiveData integration...")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layouts
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        contentBinding = ContentMainBinding.bind(binding.contentMain.root)

        // -----------------------------
        // Toolbar & Drawer Toggle
        // -----------------------------
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setTitleTextColor(ContextCompat.getColor(this, R.color.neon_green))

        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // -----------------------------
        // Navigation Drawer Listener (object syntax)
        // -----------------------------
        binding.navView.setNavigationItemSelectedListener { menuItem ->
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
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            true
        }


        // -----------------------------
        // Splash Screen
        // -----------------------------
        binding.splashContainer.visibility = View.VISIBLE
        Handler(Looper.getMainLooper()).postDelayed({
            val fadeOut = AnimationUtils.loadAnimation(this, R.anim.fade_out)
            binding.splashContainer.startAnimation(fadeOut)
            binding.splashContainer.postDelayed({
                binding.splashContainer.visibility = View.GONE
            }, fadeOut.duration)
        }, 1000)

        // -----------------------------
        // Tech Tuesdays RecyclerView
        // -----------------------------
        contentBinding.rvTech.layoutManager = LinearLayoutManager(this)
        contentBinding.rvTech.adapter = TechTuesdayAdapter(techList)

        // -----------------------------
        // Blogs RecyclerView
        // -----------------------------
        contentBinding.rvBlogs.layoutManager = LinearLayoutManager(this)
        contentBinding.rvBlogs.adapter = BlogAdapter(blogList)

        // -----------------------------
        // Floating Action Button
        // -----------------------------
        var isFabOpen = false

        binding.fab.setOnClickListener {
            if (!isFabOpen) {
                showMiniFabs()
            } else {
                hideMiniFabs()
            }
            isFabOpen = !isFabOpen
        }

// 🔹 Handle clicks for mini FABs
        binding.fabInsta.setOnClickListener {
            openLink("https://www.instagram.com/enigma_vssut/")
        }
        binding.fabLinkedin.setOnClickListener {
            openLink("https://www.linkedin.com/company/enigma-vssut/")
        }
        binding.fabWebsite.setOnClickListener {
            openLink("https://enigma-dev-web.web.app/")
        }

    }

    // -----------------------------
    // Handle Back Press
    // -----------------------------
    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }

    private fun showMiniFabs() {
        binding.fabInsta.show()
        binding.fabLinkedin.show()
        binding.fabWebsite.show()

        binding.fabInsta.animate().translationY(-200f).alpha(1f).setDuration(200).start()
        binding.fabLinkedin.animate().translationY(-350f).alpha(1f).setDuration(200).start()
        binding.fabWebsite.animate().translationY(-500f).alpha(1f).setDuration(200).start()
    }

    private fun hideMiniFabs() {
        binding.fabInsta.animate().translationY(0f).alpha(0f).setDuration(200).withEndAction {
            binding.fabInsta.hide()
        }.start()

        binding.fabLinkedin.animate().translationY(0f).alpha(0f).setDuration(200).withEndAction {
            binding.fabLinkedin.hide()
        }.start()

        binding.fabWebsite.animate().translationY(0f).alpha(0f).setDuration(200).withEndAction {
            binding.fabWebsite.hide()
        }.start()
    }

    private fun openLink(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }


    // Optional toast helper
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    // Toolbar menu
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (toggle.onOptionsItemSelected(item)) true
        else super.onOptionsItemSelected(item)
    }
}
