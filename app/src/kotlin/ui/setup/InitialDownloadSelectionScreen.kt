package ezek.ezekstranslator.ui.setup

import ezek.ezekstranslator.ui.components.Button
import ezek.ezekstranslator.ui.components.EditBox
import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier

@Composable
fun InitialDownloadSelectionScreen() {
    Row(
        Modifier.fillMaxWidth()
    ) {

        var editBoxState : TextFieldState = rememberTextFieldState();

        Button({}, "Test");
        EditBox("Type here", editBoxState, Modifier.weight(1.0f));
    }
}
