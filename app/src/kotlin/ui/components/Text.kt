package ezek.ezekstranslator.ui.components

import androidx.compose.foundation.text.BasicText

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import ezek.ezekstranslator.theme.Typography

@Composable
fun Text(text : String, style : TextStyle = Typography.standard) {
    BasicText(
        text,
        Modifier.padding(2.dp), // layout modifiers
        style,                  // text style
        null,                   // callback for when new text layout is calculated
        TextOverflow.Clip,      // overflow handling
        true                    // wrap to new line if text overflows bounds

        // Other params (maxLines, minLines, color [overrides style] and autoSize) unused
    );
}
