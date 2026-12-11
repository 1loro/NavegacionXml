package com.example.navegacionxml

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupActionBarWithNavController

/**
 * La única Activity. No sabe nada de las pantallas: solo aloja el NavHostFragment
 * (ver activity_main.xml) y conecta la ActionBar con Navigation.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navHost = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHost.navController

        // La ActionBar muestra el android:label de cada pantalla y la flecha "atrás".
        setupActionBarWithNavController(navController)
    }

    // Que la flecha de la ActionBar haga lo mismo que el botón atrás.
    override fun onSupportNavigateUp(): Boolean =
        navController.navigateUp() || super.onSupportNavigateUp()
}
