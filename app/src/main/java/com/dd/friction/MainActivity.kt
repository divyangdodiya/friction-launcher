package com.dd.friction

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.core.graphics.drawable.toDrawable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dd.friction.ui.MainViewModel
import com.dd.friction.ui.navigation.FrictionNavHost
import com.dd.friction.ui.navigation.HomeRoute
import com.dd.friction.ui.theme.FrictionTheme
import com.dd.friction.ui.theme.frictionColorScheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    private var navController: NavHostController? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
        )
        super.onCreate(savedInstanceState)

        setContent {
            val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
            val systemIsDark = isSystemInDarkTheme()
            // Until settings load, the window background from the XML theme shows instead.
            val mode = themeMode ?: return@setContent
            val darkTheme = mode.isDark(systemIsDark)

            DisposableEffect(darkTheme) {
                applySystemBars(darkTheme)
                onDispose {}
            }

            FrictionTheme(darkTheme = darkTheme) {
                val controller = rememberNavController()
                DisposableEffect(controller) {
                    navController = controller
                    onDispose { navController = null }
                }
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    FrictionNavHost(navController = controller)
                }
            }
        }
    }

    /** Matches the status and navigation bar icons, and the window behind the keyboard, to the theme. */
    private fun applySystemBars(darkTheme: Boolean) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) { darkTheme },
            navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) { darkTheme },
        )
        window.setBackgroundDrawable(frictionColorScheme(darkTheme).background.toArgb().toDrawable())
    }

    /** The home button while the launcher is already showing returns to the home screen. */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        navController?.popBackStack(HomeRoute, inclusive = false)
    }
}
