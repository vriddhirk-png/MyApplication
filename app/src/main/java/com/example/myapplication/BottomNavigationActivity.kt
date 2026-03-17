package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.myapplication.Home
import com.example.myapplication.ProductsFragment
import com.example.myapplication.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bottom_navigation)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        loadFragment(Home())

        bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> loadFragment(HomeFragment())

                R.id.nav_scanner -> loadFragment(ScannerFragment())

                R.id.nav_products -> loadFragment(ProductsFragment())

                R.id.nav_profile -> loadFragment(ProfileFragment())

            }

            true
        }
    }

    private fun loadFragment(fragment: Fragment) {

        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_container, fragment)
            .commit()

    }
}