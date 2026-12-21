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

class MainActivity : ComponentActivity() {

    // TODO: dynamic themeing

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);

        enableEdgeToEdge();

        // compose the given composable into the given Activity, this comosable will become the root view
        SetContent {
            if (userPrefs.isSetupCompleted()) TranslatorScreen();
            else InitialDownloadSelectionScreen();
        }
    }
}
