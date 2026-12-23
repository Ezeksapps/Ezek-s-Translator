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

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType

import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.*

import androidx.compose.foundation.shape.RoundedCornerShape

import ezek.ezekstranslator.theme.ColorSchemes
import ezek.ezekstranslator.theme.Typography

import ezek.ezekstranslator.ui.components.Text

import androidx.compose.ui.graphics.SolidColor

// https://developer.android.com/reference/kotlin/androidx/compose/ui/text/input/KeyboardType
// https://developer.android.com/reference/kotlin/androidx/compose/foundation/text/KeyboardOptions
// https://developer.android.com/reference/kotlin/androidx/compose/foundation/text/BasicTextField.composable

@Composable
fun EditBox(hintText : String, state : TextFieldState = rememberTextFieldState(), modifier : Modifier = Modifier) {

    BasicTextField(
        state,
        modifier.clip(RoundedCornerShape(2.dp))
                .background(ColorSchemes.dark.raisedSurface)
                .padding(8.dp, /* horizontal */ /* vertical */ 8.dp),

        true,  // enabled
        false, // read-only
        null,  // no input transformation callback

        Typography.standard,

        KeyboardOptions(
            KeyboardCapitalization.None, // no auto capitalisation of text
            true,                        // auto correct enabled
            KeyboardType.Text            // normal keyboard
        ),

        null, // no onKeyboardAction callback

        TextFieldLineLimits.MultiLine(), // multi-line input

        null, // no onTextLayout callback
        null, // interactionSource

        SolidColor(ColorSchemes.dark.text), // brush for cursor

        null, // no output transformation

        // https://developer.android.com/reference/kotlin/androidx/compose/foundation/text/input/TextFieldDecorator
        TextFieldDecorator { innerTextField ->
            Box {
                if (state.text.isEmpty()) { Text(hintText); }
                innerTextField();
            }
        }
    );
}
