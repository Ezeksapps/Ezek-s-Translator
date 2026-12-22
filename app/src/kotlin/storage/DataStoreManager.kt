package ezek.ezekstranslator.storage

/* Ref:
 * https://developer.android.com/topic/libraries/architecture/datastore
 * https://kotlinlang.org/docs/coroutines-flow.html
 *
 */

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.first

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore : DataStore<Preferences> by preferencesDataStore(name = "userPrefs");

class DataStoreManager (private val context : Context) {
    private object Keys {

        val SETUP_COMPLETED     = booleanPreferencesKey("setup_completed");
        val MODELS_REPO_URL     = stringPreferencesKey("models_repo_url");

        // This exists because of the way github & potentially other git services handle JSON file vs model zips,
        // my model zips & metadata were all uploaded through LFS, but metadata is on raw.githubusercontent & zips
        // on media.githubusercontent, meaning that a single root repo setting is no longer viable, they are configured
        // as if they are in separate repos instead. With this change, the app should hopefully be compatible with any repo on any service
        // so long as the service is git-based
        val METADATA_REPO_URL = stringPreferencesKey("metadata_repo_url")

        const val DEFAULT_MODEL_REPO_URL    = "https://media.githubusercontent.com/media/Ezeksapps/Android-NLP/refs/heads/main/models"
        const val DEFAULT_METADATA_REPO_URL = "https://raw.githubusercontent.com/Ezeksapps/Android-NLP/refs/heads/main"
    };

    suspend fun setSetupCompleted(isCompleted : Boolean) {
        context.dataStore.edit({
            prefs ->
            prefs[Keys.SETUP_COMPLETED] = isCompleted;
        });
    }

    suspend fun isSetupCompleted() : Boolean {
        return context.dataStore.data.first()[Keys.SETUP_COMPLETED] ?: false;
    }
}


