package net.iessochoa.sergiocontreras.los_100_severitos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import net.iessochoa.sergiocontreras.los_100_severitos.ui.Los100SeveritosApp
import net.iessochoa.sergiocontreras.los_100_severitos.ui.theme.Los100SeveritosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Los100SeveritosTheme {
                Los100SeveritosApp()
            }
        }
    }
}
