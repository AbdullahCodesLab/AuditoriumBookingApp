package com.example.abdullah.ui.user.mainactivity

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
import com.example.abdullah.databinding.ActivityUsermainactivityBinding
import com.example.abdullah.onlinefile.CloudinaryUploadHelper.Companion.initializeCloudinary
import com.example.abdullah.ui.aboutus
import com.example.abdullah.ui.opening.roles
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.google.android.material.navigation.NavigationView.OnNavigationItemSelectedListener
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class usermainactivity : AppCompatActivity(), OnNavigationItemSelectedListener {

    lateinit var binding: ActivityUsermainactivityBinding
    lateinit var viewModel: usermainviewmodel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUsermainactivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = usermainviewmodel()
        initializeCloudinary(this)

        val toolbar: Toolbar = findViewById(R.id.ctoolbar)
        setSupportActionBar(toolbar)

        val drawer = findViewById<DrawerLayout>(R.id.cdrawer_layout)
        val navigationView = findViewById<NavigationView>(R.id.cnav_view)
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
            supportFragmentManager.findFragmentById(R.id.cus_nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.cbottomNavigation)
        bottomNavigationView.setupWithNavController(navController)

        lifecycleScope.launch {
            viewModel.currentUser.collect {
                if (it == null) {
                    val intent = Intent(this@usermainactivity, roles::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            }
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        val drawer = findViewById<DrawerLayout>(R.id.cdrawer_layout)
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.cus_nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        when (item.itemId) {
            R.id.c_logout -> {
                drawer.closeDrawer(GravityCompat.START)
                FirebaseAuth.getInstance().signOut()

                val intent = Intent(this, roles::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finishAffinity()
                return true
            }

            R.id.c_aboutus -> {
                startActivity(Intent(this, aboutus::class.java))
            }

            R.id.c_home -> {
                navController.navigate(R.id.c_home)
            }

            R.id.c_orders -> {
                navController.navigate(R.id.c_orders)
            }

            R.id.c_favourites -> {
                navController.navigate(R.id.c_favourites)
            }

            R.id.c_profile -> {
                navController.navigate(R.id.c_profile)
            }
        }

        drawer.closeDrawer(GravityCompat.START)
        return true
    }
}