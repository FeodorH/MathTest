package com.holkins.soccerquiz

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.renderscript.ScriptGroup.Binding
import androidx.databinding.DataBindingUtil
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.navigation.ui.NavigationUI
import com.holkins.soccerquiz.databinding.ActivityMainBinding

//private lateinit var activityMainBinding: ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout:DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//activityMainBinding = DataBindingUtil.setContentView(this,R.layout.activity_main)
        val binding = DataBindingUtil.setContentView<ActivityMainBinding>(this,R.layout.activity_main)

        drawerLayout = binding.drawerLayout



         val navController = this.findNavController(R.id.appNawHostFragment)
        NavigationUI.setupActionBarWithNavController(this,navController,drawerLayout)

        NavigationUI.setupWithNavController(binding.navigationView,navController)
        }

    override fun onSupportNavigateUp(): Boolean {
        val navController = this.findNavController(R.id.appNawHostFragment)
        return NavigationUI.navigateUp(navController,drawerLayout)
    }
}