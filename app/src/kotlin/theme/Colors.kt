package ezek.ezekstranslator.theme

import androidx.compose.ui.graphics.Color

// https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color

data class ColorScheme(
    val windowBackground : Color,
    val text             : Color,
    val buttonFill       : Color,
    val raisedSurface    : Color,
);

/* NOTE: android expects colours in ARGB not RGBA */

object ColorSchemes {
    val dark: ColorScheme = ColorScheme(
        Color(0xFF000000),
        Color(0xFFFFFFFF),
        Color(0xFF0000FF),
        Color(0xFF000000)
    )

    val light : ColorScheme = ColorScheme(
        Color(0xFFFFFFFF),
        Color(0x000000FF),
        Color(0xFFFFFFFF),
        Color(0xFFFFFFFF)
    );
}
