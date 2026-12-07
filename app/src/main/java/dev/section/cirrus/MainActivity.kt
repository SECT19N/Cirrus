package dev.section.cirrus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dagger.hilt.android.AndroidEntryPoint
import dev.section.cirrus.ui.theme.CirrusTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CirrusTheme {
                Column() {
                    Text("Hi")
                }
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
