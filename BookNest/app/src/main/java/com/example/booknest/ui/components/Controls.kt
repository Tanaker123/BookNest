package com.example.booknest.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.booknest.R
import com.example.booknest.ui.theme.*

@Composable
fun ScreenHeader(title: String, onAdd: (() -> Unit)?) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = Dimens.ScreenPadding, end = 8.dp, top = 12.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                stringResource(R.string.app_name),
                style = MaterialTheme.typography.labelMedium,
                color = Olive,
                letterSpacing = 1.5.sp
            )
            Text(
                title,
                style = MaterialTheme.typography.headlineLarge
            )
        }
        if (onAdd != null){
            IconButton(onAdd) {
                Icon(
                    AppIcons.Add,
                    stringResource(R.string.cd_add),
                    tint = Olive
                )
            }
        }
    }
}

@Composable
fun SearchPill(value: String, hint: String, onChange: (String) -> Unit, modifier: Modifier = Modifier) {
    val trailing: (@Composable () -> Unit)? = if (value.isNotEmpty()) {
        {
            IconButton(
                { onChange("") }
            ) {
            Icon(
                AppIcons.Clear,
                stringResource(R.string.cd_clear))
            }
        }
    } else null
    TextField(
        value, onChange, modifier.fillMaxWidth(),
        placeholder = { Text(hint) }, singleLine = true, shape = CircleShape,
        leadingIcon = { Icon(AppIcons.Search, null) },
        trailingIcon = trailing,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = CardGray, unfocusedContainerColor = CardGray,
            focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun PrimaryButton(
    text: String, onClick: () -> Unit, modifier: Modifier = Modifier,
    enabled: Boolean = true, icon: ImageVector? = null
) {
    Button(
        onClick,
        modifier
            .fillMaxWidth()
            .height(Dimens.ButtonHeight),
        enabled = enabled,
        shape = CircleShape
    ) {
        if (icon != null) {
            Icon(
                icon,
                null
            );
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun TonalButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null) {
    FilledTonalButton(
        onClick,
        modifier
            .fillMaxWidth()
            .height(Dimens.ButtonHeight),
        shape = CircleShape,
        colors = ButtonDefaults.filledTonalButtonColors(containerColor = OliveLight, contentColor = Olive)
    ) {
        if (icon != null) {
            Icon(
                icon,
                null
            );
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun CancelButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        TextButton(onClick) {
            Text(
                stringResource(R.string.action_cancel),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailTopBar(title: String, onBack: () -> Unit, actions: @Composable RowScope.() -> Unit = {}) {
    TopAppBar(
        title = {
            Text(
                title,
                fontWeight = FontWeight.Medium
            )
        },
        navigationIcon = {
            IconButton(onBack) {
                Icon(
                    AppIcons.Back,
                    stringResource(R.string.cd_back)
                )
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Cream)
    )
}