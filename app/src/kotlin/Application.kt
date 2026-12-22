package ezek.ezekstranslator

import android.content.Context
import android.app.Application

import ezek.ezekstranslator.storage.DataStoreManager

class Translator : Application() {
    // use to init globals
    override fun onCreate() {
        super.onCreate()

        // The context is the Application
        userPrefs = DataStoreManager(this);
    }

}
