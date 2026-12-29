package com.example.alquimaq

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.example.alquimaq.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // La cabecera azul llega hasta arriba, por detrás de la hora y la batería
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            binding.toolbar.setPadding(0, systemBars.top, 0, 0)
            insets
        }

        // 1. Configuramos la toolbar
        setSupportActionBar(binding.toolbar)

        // 2. Obtenemos el NavController
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // 3. Pantallas principales: muestran el icono del menú en vez de la flecha
        appBarConfiguration = AppBarConfiguration.Builder(
            R.id.dashboardFragment,
            R.id.inventarioFragment,
            R.id.finanzasFragment,
            R.id.proyectosFragment,
            R.id.ventasFragment,
            R.id.operacionesFragment
        ).setOpenableLayout(binding.drawerLayout)
            .build()

        // 4. Vinculamos la toolbar y el menú lateral con el NavController
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration)
        NavigationUI.setupWithNavController(binding.navigationView, navController)

        // 5. El login no lleva cabecera, y en login y registro no se abre el menú
        navController.addOnDestinationChangedListener { _, destino, _ ->
            val esLogin = destino.id == R.id.loginFragment
            val esRegistro = destino.id == R.id.registroFragment

            binding.toolbar.visibility = if (esLogin) View.GONE else View.VISIBLE
            binding.ivAvatar.visibility = if (esRegistro) View.GONE else View.VISIBLE

            if (esLogin || esRegistro) {
                binding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED)
            } else {
                binding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)
            }
        }
    }

    // Se ejecuta al pulsar la flecha de volver o el icono del menú
    override fun onSupportNavigateUp(): Boolean {
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}
