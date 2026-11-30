package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.ai.configureAppCheck
import com.example.data.repository.LanguagePreferencesRepository
import com.example.ui.ZaxxStudioApp
import com.example.ui.viewmodel.ZaxxStudioViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before ViewModels or UI.
        configureAppCheck(this, intent)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        val viewModel = ViewModelProvider(
            this,
            ZaxxStudioViewModel.Factory(
                languagePreferences = LanguagePreferencesRepository(applicationContext)
            )
        )[ZaxxStudioViewModel::class.java]

        setContent {
            ZaxxStudioApp(viewModel = viewModel)
        }
    }
}
