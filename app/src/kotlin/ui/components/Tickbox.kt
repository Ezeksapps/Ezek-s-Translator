package ezek.ezekstranslator.ui.components

import ezek.ezekstranslator.theme.ColorSchemes

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.border
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import ezek.ezekstranslator.R

import androidx.compose.ui.Alignment

// This will likely involve a remember mutableStateOf lambda, figure out how to deal with such a state as a param

@Composable
fun Tickbox(ticked : Boolean, onTickedChange : (Boolean) -> Unit) {

    Box(Modifier.size(16.dp, 16.dp)
                .border(1.dp, ColorSchemes.dark.text)
                .clickable(enabled = true, onClick = { onTickedChange(!ticked); }),
        Alignment.Center
    ) {

        if (ticked) {
            Icon(R.drawable.tick,  Modifier.size(18.dp));
        }
    }
}
