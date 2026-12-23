package ezek.ezekstranslator.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier

import androidx.compose.runtime.Composable

@Composable
fun LangDropdown(
    selectedLang   : Lang,              // this is the default language that will show
    langs          : List<Lang>,
    onLangSelected : (Lang) -> Unit,
    modifier       : Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false); }
}
