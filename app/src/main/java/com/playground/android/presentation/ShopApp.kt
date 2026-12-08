package com.playground.android.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.rememberNavController
import com.playground.android.ShopApplication
import com.playground.android.presentation.common.LocalAppContainer
import com.playground.android.presentation.navigation.Routes
import com.playground.android.presentation.navigation.ShopNavHost

@Composable
fun ShopApp() {
    val context = LocalContext.current
    val container = remember(context) {
        (context.applicationContext as ShopApplication).container
    }
    val navController = rememberNavController()
    val startDestination = remember(container) {
        if (container.loginInteractor.currentSession() != null) {
            Routes.Catalog
        } else {
            Routes.Login
        }
    }

    CompositionLocalProvider(LocalAppContainer provides container) {
        Surface(modifier = Modifier.fillMaxSize()) {
            ShopNavHost(
                navController = navController,
                startDestination = startDestination,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
