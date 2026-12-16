package dev.section.cirrus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dagger.hilt.android.AndroidEntryPoint
import dev.section.cirrus.ui.theme.CirrusTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val appViewModel: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val appearance by appViewModel.appearance.collectAsStateWithLifecycle()
            CirrusTheme(appearance = appearance) {
                CirrusApp()
            }
        }
    }

    override fun onStart() {
        super.onStart()

        println("onStart called")
    }

    override fun onResume() {
        super.onResume()

        println("onResume called")
    }

    override fun onPause() {
        super.onPause()

        println("onPause called")
    }

    override fun onStop() {
        super.onStop()

        println("onStop called")
    }

    override fun onRestart() {
        super.onRestart()

        println("onRestart called")
    }

    override fun onDestroy() {
        super.onDestroy()

        println("onRestart called")
    }
}
