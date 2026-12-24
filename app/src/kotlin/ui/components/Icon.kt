package ezek.ezekstranslator.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable

@Composable
fun Icon(@DrawableRes iconResource : Int, modifier : Modifier = Modifier) {
    Image(
        painterResource(iconResource),
        null, // alt text, will handle this later
        modifier.padding(4.dp /* Horizontal */, 4.dp /* Vertical */),

        // all other params left with defaults
    );
}
