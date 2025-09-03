package com.example.casasaofracisco

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.example.casasaofracisco.model.navigation.AppNavGraph
import com.example.casasaofracisco.viewModel.splashScreen.SplashScreenViewModel
import com.example.casasaofracisco.viewModel.ui.theme.CasaSaoFraciscoTheme

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<SplashScreenViewModel>()

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen().apply {
            setKeepOnScreenCondition {
                !viewModel.isReady.value
            }
        }

        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            CasaSaoFraciscoTheme {
                Scaffold { PaddingValues ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(PaddingValues)
                            .background(Color.White)
                    ) {
                        AppNavGraph(navController)
                    }
                }
            }
        }
        
    }
}
