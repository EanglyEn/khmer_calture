package com.eangly.khmer_calture.ui.language

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.eangly.khmer_calture.R

/** Globe button that opens a menu: System default / English / ខ្មែរ. */
@Composable
fun LanguagePickerButton(modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    val current = remember(expanded) { AppLanguage.current() }
    Box(modifier) {
        IconButton(onClick = { expanded = true }) {
            Icon(Icons.Rounded.Translate, contentDescription = stringResource(R.string.language))
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            AppLanguage.entries.forEach { language ->
                DropdownMenuItem(
                    // Each language is written in its own script so anyone can find theirs.
                    text = { Text(language.nativeName ?: stringResource(R.string.language_system)) },
                    trailingIcon = {
                        if (language == current) Icon(Icons.Rounded.Check, contentDescription = null)
                    },
                    onClick = {
                        expanded = false
                        if (language != current) AppLanguage.apply(language)
                    },
                )
            }
        }
    }
}
