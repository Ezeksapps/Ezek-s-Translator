package ezek.ezekstranslator.theme

import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration

import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

object Typography {
    val standard : TextStyle = TextStyle(
        color = ColorSchemes.dark.text,
        fontSize = 12.sp,
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontStyle = FontStyle.Normal,
        letterSpacing = 0.sp,
        background = Color.Transparent,
        textDecoration = TextDecoration.None
    );

    val heading : TextStyle = TextStyle(
        color = ColorSchemes.dark.text,
        fontSize = 18.sp,
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontStyle = FontStyle.Normal,
        letterSpacing = 0.sp,
        background = Color.Transparent,
        textDecoration = TextDecoration.None
    );
}
