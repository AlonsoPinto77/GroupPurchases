package com.switchcasetech.grouppurchases

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

import com.switchcasetech.grouppurchases.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNav.setOnItemSelectedListener {
            when(it.itemId) {
                /*R.id.home_menu -> replaceFragment(HomeFragment())
                R.id.favorites_menu -> replaceFragment(ProfileFragment())
                R.id.setting_menu -> replaceFragment(SettingsFragment())*/
            }
            true
        }

        viewModel.isBottomBar.observe(this){ flag ->
            if(flag)
                binding.bottomNav.visibility = View.VISIBLE
            else
                binding.bottomNav.visibility = View.GONE
        }

    }

    private fun replaceFragment(homeFragment: Fragment) {

    }


}