package ezek.ezekstranslator.ui.translator

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState

import android.widget.Toast

import android.content.Context
import androidx.compose.ui.platform.LocalContext

import ezek.ezekstranslator.R
import ezek.ezekstranslator.structs.Lang
import ezek.ezekstranslator.structs.AutoLang

import ezek.ezekstranslator.ui.components.*
import androidx.compose.ui.Alignment

import androidx.compose.ui.unit.dp

import ezek.ezekstranslator.network.downloadFileFromURL

@Composable
fun TranslatorScreen() {

    val context : Context = LocalContext.current;

    Column() {

        Row (Modifier.fillMaxWidth()) {

            var sourceLang by remember { mutableStateOf(AutoLang) }
            var targetLang by remember { mutableStateOf(Lang("en", "English")); }

            LangDropdown( // source language selector
                sourceLang,
                listOf( Lang("en", "English"), Lang("es", "Spanish"), Lang("ja", "Japanese") ),
                onLangSelected = {
                    lang ->
                    sourceLang = lang;
                },
                Modifier.weight(1.0f)
            );

            IconButton(
                {   /* -- On click -- */
                    if (sourceLang == AutoLang) Toast.makeText(context, "Target language cannot be 'Auto Detect'. The app cannot read your mind.", Toast.LENGTH_SHORT).show();
                    else {
                        // swap languages
                        var temp = sourceLang;
                        sourceLang = targetLang; targetLang = temp;
                    }
                },
                R.drawable.swap_horiz, false
            );

            LangDropdown( // target language selector
                targetLang,
                listOf( Lang("en", "English"), Lang("es", "Spanish"), Lang("ja", "Japanese") ),
                onLangSelected = {
                    lang ->
                    targetLang = lang;
                },
                Modifier.weight(1.0f)
            );
        }

        // Edit box for text to translate
        var editBoxState : TextFieldState = rememberTextFieldState();
        EditBox("Type here", editBoxState, Modifier.fillMaxWidth());

        Row(Modifier.fillMaxWidth()) {

            // Equal weight means both occupy same area in row. TODO: Also make same height
            ExtendedIconButton({ /* TODO: Add OCR */ }, "Translate image", R.drawable.gallery, true, true, Modifier.weight(1.0f));
            Button({ Toast.makeText(context, "Button was pressed", Toast.LENGTH_SHORT).show(); }, "Test", true, true, Modifier.weight(1.0f));

        }

        var progressStr by remember { mutableStateOf("NO DOWNLOAD"); }

        Button(
            {
                downloadFileFromURL("https://picsum.photos/200/300", "testimg.png", { progress, length ->
                    progressStr = "${progress} / ${length} Bytes";
                });
            },
            "Test download",
            true, true
        );

        Text(progressStr);
    }
}
