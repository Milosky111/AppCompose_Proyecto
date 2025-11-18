package com.inacap.appiot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.inacap.appiot.nav.AppNavGraph
import com.inacap.appiot.ui.theme.AppIotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppIotTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   // Pass innerPadding to AppNavGraph if needed, or just ignore for now as AppNavGraph doesn't take modifier
                   // But best practice is to respect padding or handle edge to edge inside screens.
                   // Given the simple nature of the app, I'll just place AppNavGraph inside a Box with padding or just invoke it.
                   // However, the previous code passed modifier to Greeting.
                   // AppNavGraph doesn't take a modifier.
                   // Let's look at AppNavGraph again.
                    
                   // AppNavGraph creates a NavHost.
                   // Screens usually handle their own scaffold or padding.
                   // The provided screens (LoginScreen, etc) seem to have content.
                   
                   // To keep it simple and working:
                   androidx.compose.foundation.layout.Box(modifier = Modifier.padding(innerPadding)) {
                       AppNavGraph()
                   }
                }
            }
        }
    }
}
