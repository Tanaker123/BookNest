package com.example.booknest.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.booknest.ui.theme.*

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = Surface0, unfocusedContainerColor = Surface0,
    unfocusedBorderColor = Line, focusedBorderColor = Olive
)

@Composable
fun FieldLabel(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.padding(bottom = 6.dp)
    )
}

@Composable
fun FormField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    singleLine: Boolean = true,
    minLines: Int = 1,
    error: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    hint: String? = null
) {
    Column(modifier) {
        FieldLabel(label)
        OutlinedTextField(
            value,
            onChange,
            Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, color = Muted) },
            singleLine = singleLine,
            minLines = minLines,
            isError = error,
            shape = Dimens.FieldShape,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = fieldColors()
        )
        if (hint != null) {
            Text(
                hint,
                style = MaterialTheme.typography.bodySmall,
                color = Muted,
                modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectField(
    label: String,
    value: String?,
    placeholder: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    hint: String? = null,
    menu: @Composable () -> Unit = {}
) {
    Column(modifier) {
        FieldLabel(label)
        Box {
            Surface(
                onClick = onClick,
                shape = Dimens.FieldShape,
                color = Surface0,
                border = BorderStroke(1.dp, Line),
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Row(
                    Modifier.padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        value ?: placeholder,
                        Modifier.weight(1f),
                        color = if (value == null) Muted else Ink
                    )
                    Icon(
                        AppIcons.ArrowDown,
                        null,
                        tint = Muted
                    )
                }
            }
            menu()
        }
        if (hint != null) {
            Text(
                hint,
                style = MaterialTheme.typography.bodySmall,
                color = Muted,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun DropdownSelect(
    label: String,
    value: String?,
    placeholder: String,
    options: List<String>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var open by remember { mutableStateOf(false) }
    SelectField(label, value, placeholder, { open = true }, modifier) {
        DropdownMenu(open, { open = false }) {
            options.forEach { DropdownMenuItem({ Text(it) }, { onSelect(it); open = false }) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatusOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = Dimens.FieldShape,
        color = if (selected) OliveLight else Cream,
        border = BorderStroke(1.dp, if (selected) Olive else Line)
    ) {
        Row(
            Modifier.fillMaxSize(),
            Arrangement.Center,
            Alignment.CenterVertically
        ) {
            if (selected) {
                Icon(
                    AppIcons.Check,
                    null,
                    Modifier.size(18.dp),
                    tint = Olive
                );
                Spacer(Modifier.width(6.dp))
            }
            Text(
                label,
                color = if (selected) Olive else Muted
            )
        }
    }
}

@Composable
fun RatingStars(rating: Int?, onChange: ((Int?) -> Unit)? = null, size: Dp = 32.dp) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        (1..5).forEach { i ->
            val filled = (rating ?: 0) >= i
            val mod = if (onChange != null) Modifier.size(size).clickable { onChange(if (rating == i) null else i) }
            else Modifier.size(size)
            Icon(
                if (filled) AppIcons.StarFilled else AppIcons.StarEmpty, "$i",
                mod, tint = if (filled) Terracotta else StarOff
            )
        }
    }
}