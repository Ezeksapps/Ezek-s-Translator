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
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth()) { Text("Select translation model(s) to download, then press 'continue' to start the download(s)"); }

        val scrollState = rememberScrollState();

        Box(Modifier.fillMaxWidth()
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
                    AvailableModelCard(model);
                });
            }
        }
    }
}

/*
@Composable
fun InitialDownloadSelectionScreen() {
    Column() {
        Row(
            Modifier.fillMaxWidth()
        ) {

            var editBoxState : TextFieldState = rememberTextFieldState();

            Button({}, "Test");
            EditBox("Type here", editBoxState, Modifier.weight(1.0f));

        }
        Row (Modifier.fillMaxWidth()) {

            var selectedLang by remember { mutableStateOf(AutoLang) }

            LangDropdown(
                selectedLang,
                listOf( Lang("en", "English"), Lang("es", "Spanish"), Lang("ja", "Japanese") ),
                onLangSelected = {
                    lang ->
                    selectedLang = lang;
            });
            IconButton({}, R.drawable.swap_horiz, false);
        }
    }
}*/
