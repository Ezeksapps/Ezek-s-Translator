package ezek.ezekstranslator.utils

import ezek.ezekstranslator.Destinations // these are the screens available to navigate to

import androidx.compose.animation.MutableContentTransform

import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.metadata
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.compose.runtime.*

import ezek.ezekstranslator.ui.translator.TranslatorScreen
import ezek.ezekstranslator.ui.setup.*

// https://developer.android.com/reference/kotlin/androidx/navigation3/ui/NavDisplay


val backStack =  mutableStateListOf<Destinations>();

fun navigateTo(dest : Destinations) { backStack.add(dest); }

@Composable
fun NavHost() {
    NavDisplay(
        backStack     = backStack,
        onBack        = { backStack.removeLastOrNull(); },
        entryProvider = { key ->
            when (key) {
                Destinations.DEST_SETUP_INIT_DOWNLOAD_SCREEN -> NavEntry(key) { InitialDownloadSelectionScreen(); }
                Destinations.DEST_SETUP_DOWNLOADING_SCREEN   -> NavEntry(key) { InitialDownloadScreen(); }
                Destinations.DEST_TRANSLATOR_SCREEN          -> NavEntry(key) { TranslatorScreen(); }
                else -> NavEntry(key) { TranslatorScreen(); }
            }
        }
    )
}

