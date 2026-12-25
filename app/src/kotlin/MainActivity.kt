package ezek.ezekstranslator

/* Ref:
 * https://github.com/android/nowinandroid/blob/main/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt
 *
 * https://developer.android.com/reference/kotlin/androidx/activity/compose/package-summary#composables-summary
 * https://developer.android.com/guide/navigation/navigation-3
 *
 * 'DSL' is 'Domain-specific language' and is a non-general language focused for a specific task.
 *  Looks like the most common example of what can be referred to as a DSL is custom structs/classes, whose props
 *  are then set via the DSL with an initialiser list
 *
 * Navigation 3 needs the keys identifying views to be defined manually. 'deeplinking' allows external apps to
 * open one of your app's views via a URI
 */

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import android.os.Bundle

import ezek.ezekstranslator.ui.setup.InitialDownloadSelectionScreen
import ezek.ezekstranslator.ui.translator.TranslatorScreen

import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import ezek.ezekstranslator.theme.ColorSchemes
import ezek.ezekstranslator.utils.NavHost
import ezek.ezekstranslator.utils.navigateTo

class MainActivity : ComponentActivity() {

    // TODO: dynamic themeing

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);

        enableEdgeToEdge();

        lifecycleScope.launch {
            val setupCompleted = userPrefs.isSetupCompleted();

            if (setupCompleted) navigateTo(Destinations.DEST_TRANSLATOR_SCREEN);
            else navigateTo(Destinations.DEST_SETUP_INIT_DOWNLOAD_SCREEN);

            setContent {
                // https://developer.android.com/develop/ui/compose/system/insets-uis
                // two boxes here since I still need the backgroun to draw under the system bars
                Box(modifier = Modifier.fillMaxSize().background(ColorSchemes.dark.windowBackground)) {
                    Box (Modifier.fillMaxSize().safeDrawingPadding()) {
                        NavHost();
                    }
                }
            }
        }
    }
}
