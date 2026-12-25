package ezek.ezekstranslator.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import ezek.ezekstranslator.theme.Typography
import ezek.ezekstranslator.structs.AvailableModel
import ezek.ezekstranslator.utils.getFileSizeInMiB

@Composable
fun AvailableModelCard(model : AvailableModel, ticked : Boolean, onTickedChange : (Boolean) -> Unit) {
    Box(Modifier.fillMaxWidth()
                .padding(8.dp /* Horizontal */, 4.dp /* Vertical */)
    ) {
        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxHeight()
                           .weight(1.0f)
            ) {
                Text("${model.sourceLang.displayName} -> ${model.targetLang.displayName}", Typography.heading);
                Text("${getFileSizeInMiB(model.size)} MiB");
            }
            Column(Modifier.fillMaxHeight()
                           .weight(1.0f)
            ) {
                Tickbox(ticked, onTickedChange);
            }
        }
    }
}
