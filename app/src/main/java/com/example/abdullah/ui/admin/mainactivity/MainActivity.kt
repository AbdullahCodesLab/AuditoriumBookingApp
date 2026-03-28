package com.example.abdullah.ui.admin.mainactivity

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.abdullah.R
import com.example.abdullah.databinding.ActivityMainBinding
import com.example.abdullah.onlinefile.CloudinaryUploadHelper.Companion.initializeCloudinary
import com.example.abdullah.ui.aboutus
import com.example.abdullah.ui.opening.roles
import com.example.abdullah.viewmodels.authviewmodel
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.google.android.material.navigation.NavigationView.OnNavigationItemSelectedListener
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity(), OnNavigationItemSelectedListener {

    lateinit var binding: ActivityMainBinding
    lateinit var viewmodel: adminmainviewmodel
    lateinit var authViewModel: authviewmodel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewmodel = adminmainviewmodel()
        authViewModel = authviewmodel()

        initializeCloudinary(this)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
        val navigationView = findViewById<NavigationView>(R.id.nav_view)
        navigationView.setNavigationItemSelectedListener(this)

        val imageView = findViewById<ImageView>(R.id.drawer_icon)
        imageView.setOnClickListener { _: View? ->
            if (drawer.isDrawerVisible(GravityCompat.START)) {
                drawer.closeDrawer(GravityCompat.START)
            } else {
                drawer.openDrawer(GravityCompat.START)
            }
        }

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigationView.setupWithNavController(navController)

        lifecycleScope.launch {
            viewmodel.currentUser.collect {
                if (it == null) {
                    val intent = Intent(this@MainActivity, roles::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            }
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        when (item.itemId) {
            R.id.item_logout -> {
                drawer.closeDrawer(GravityCompat.START)

                com.google.firebase.auth.FirebaseAuth.getInstance().signOut()

                val intent = Intent(this, roles::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finishAffinity()

                return true
            }

            R.id.item_about_us -> {
                startActivity(Intent(this, aboutus::class.java))
            }

            R.id.item_home -> {
                navController.navigate(R.id.item_home)
            }

            R.id.item_orders -> {
                navController.navigate(R.id.item_orders)
            }

            R.id.item_profile -> {
                navController.navigate(R.id.item_profile)
            }
        }

        drawer.closeDrawer(GravityCompat.START)
        return true
    }
}