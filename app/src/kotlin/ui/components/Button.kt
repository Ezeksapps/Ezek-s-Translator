package ezek.ezekstranslator.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip

import androidx.compose.foundation.shape.RoundedCornerShape

import ezek.ezekstranslator.theme.ColorSchemes
import ezek.ezekstranslator.theme.Typography

@Composable
fun Button(onClick : () -> Unit, text : String,
           isFilled    : Boolean                = true,
           enabled     : Boolean                = true,
           modifier    : Modifier               = Modifier,
           arrangement : Arrangement.Horizontal = Arrangement.Start,
           textStyle   : TextStyle              = Typography.standard) {
    Row(
        modifier.clip(RoundedCornerShape(4.dp))
                .then(if (isFilled) Modifier.background(ColorSchemes.dark.buttonFill) else Modifier)
                .clickable(enabled = enabled, onClick = onClick)
                .padding(8.dp /* horizontal */, 8.dp /* vertical */),

        arrangement,                  // horizontal arrangement
        Alignment.CenterVertically,   // vertical alignment

        { Text(text, textStyle); }    // content (@Composable func)
    );
}
