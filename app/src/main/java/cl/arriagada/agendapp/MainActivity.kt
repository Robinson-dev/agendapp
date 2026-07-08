package cl.arriagada.agendapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import cl.arriagada.agendapp.presentation.navigation.AppNavigation
import cl.arriagada.agendapp.presentation.theme.AgendappTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgendappTheme {
                AppNavigation()
            }
        }
    }
}
