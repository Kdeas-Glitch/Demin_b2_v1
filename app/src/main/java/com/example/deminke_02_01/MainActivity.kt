package com.example.deminke_02_01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val mainFrag = MainFragment();
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_container,mainFrag)
            .addToBackStack(null)
            .commit()
    }
}