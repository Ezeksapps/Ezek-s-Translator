package ezek.ezekstranslator.ui.setup

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState

import ezek.ezekstranslator.R
import ezek.ezekstranslator.structs.Lang
import ezek.ezekstranslator.structs.AvailableModel
import ezek.ezekstranslator.structs.AutoLang

import ezek.ezekstranslator.ui.components.IconButton
import ezek.ezekstranslator.ui.components.Button
import ezek.ezekstranslator.ui.components.Text
import ezek.ezekstranslator.ui.components.EditBox
import ezek.ezekstranslator.ui.components.LangDropdown
import ezek.ezekstranslator.ui.components.AvailableModelCard

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import ezek.ezekstranslator.Destinations
import ezek.ezekstranslator.utils.navigateTo

/*
 * Will later request the list of available models from the remote repo handler, for now use placeholder
 */

val placeholderModels : List<AvailableModel> = listOf(
    AvailableModel(Lang("en", "English"), Lang("ja", "Japanese"), "TEST", 2048),
    AvailableModel(Lang("en", "English"), Lang("es", "Spanish"), "TEST", 2048),
    AvailableModel(Lang("en", "English"), Lang("it", "Italian"), "TEST", 2048)
);

@Composable
fun InitialDownloadSelectionScreen() {
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth()) { Text("Select translation model(s) to download. If you don't want to install any right now, you can skip by pressing 'continue'"); }

        /* --- Model list --- */

        // https://stackoverflow.com/questions/68695461

        var selectedModels  = remember { mutableStateListOf<AvailableModel>(); } // empty initially

        val scrollState = rememberScrollState();

        Box(Modifier.fillMaxWidth()
                    .weight(1.0f)
                    .verticalScroll(
                        scrollState,
                        true,
                        null, // fling behaviour (if scroll ends with velocity)
                        false // reverse direction of scrolling
                    )
            ) {

            Column(Modifier.fillMaxSize()) {
                placeholderModels.forEach({
                    model ->
                    AvailableModelCard(
                        model,
                        selectedModels.contains(model),
                        {
                            ticked ->
                            if (ticked) selectedModels.add(model);
                            else selectedModels.remove(model);
                        }
                    );
                });
            }
        }

        Row() {
            if (selectedModels.size > 0) {
                Button({}, "Download selected", true);
            }
            else Button({ navigateTo(Destinations.DEST_TRANSLATOR_SCREEN); }, "Continue", true);
        }

    }
}
