package com.playground.android.presentation.common

import androidx.compose.runtime.staticCompositionLocalOf
import com.playground.android.di.AppContainer

/**
 * CompositionLocal — ambient DI sem prop-drilling do AppContainer.
 * staticCompositionLocalOf: raramente muda; consumers não recompoem a cada write.
 */
val LocalAppContainer = staticCompositionLocalOf<AppContainer> {
    error("AppContainer não provido")
}
