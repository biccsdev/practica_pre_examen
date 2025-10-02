package torres.victor.pre_examen

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import torres.victor.pre_examen.R


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navView: BottomNavigationView = findViewById(R.id.nav_view)
        val navController = findNavController(R.id.nav_host_fragment_activity_main)

        // Pasar cada ID de menú como un conjunto de IDs porque cada
        // menú debe considerarse como destinos de nivel superior.
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_registrar_contacto, R.id.navigation_mostrar_contactos
            )
        )
        // Configura la ActionBar (si la tienes y la quieres) para que funcione con NavController
        setupActionBarWithNavController(navController, appBarConfiguration)
        // Conecta BottomNavigationView con NavController
        navView.setupWithNavController(navController)
    }

    // Opcional: Para manejar el botón de "atrás" de la ActionBar correctamente con la navegación
    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
