package ezek.ezekstranslator.ui.components

import ezek.ezekstranslator.R

import ezek.ezekstranslator.structs.Lang

import ezek.ezekstranslator.theme.ColorSchemes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties

import androidx.compose.foundation.background

@Composable
fun LangDropdown(
    selectedLang   : Lang,              // this is the default language that will show
    langs          : List<Lang>,
    onLangSelected : (Lang) -> Unit,
    modifier       : Modifier               = Modifier,
    arrangement    : Arrangement.Horizontal = Arrangement.Start,
) {
    var isExpanded by remember { mutableStateOf(false); }

    ExtendedIconButton({ isExpanded = true; }, selectedLang.displayName, R.drawable.arrow_drop_down, false);

    if (isExpanded) {

        Popup(
            Alignment.TopStart,      // default alignment
            IntOffset(0, 0),         // no offset
            { isExpanded = false; }, // onDismissRequest
            PopupProperties(false /* focusable */, true, /* dismiss on back pressed */ true /* dismiss on click outside */),

            { // content (@Composable func)

                Column(Modifier.background(ColorSchemes.dark.raisedSurface)) {
                    langs.forEach({
                        lang ->
                        Button(
                            { onLangSelected(lang); isExpanded = false; }, // on click
                            lang.displayName,                              // text
                            false,                                         // isFilled
                        );
                    })
                }
        });
    }
}
