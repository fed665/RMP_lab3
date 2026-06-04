package com.example.lab3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), MainFragment.OnNavigationListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, MainFragment())
                .commit()
        }
    }

    override fun openLinearFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, LinearFragment())
            .addToBackStack("linear")
            .commit()
    }

    override fun openConstraintFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ConstraintFragment())
            .addToBackStack("constraint")
            .commit()
    }

    override fun openFrameFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, FrameFragment())
            .addToBackStack("frame")
            .commit()
    }
}