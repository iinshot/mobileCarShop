package com.example.carshopapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.example.carshopapp.R

// ЛР3: меню приложения со сменой локализации (рус/англ) и доп. действиями
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    showBack: Boolean = false,
    onBack: () -> Unit = {},
    showMenu: Boolean = true,
    onLanguage: (String) -> Unit = {},
    onAbout: () -> Unit = {},
    onFavorites: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    var expanded by remember { mutableStateOf(false) }

    TopAppBar(
        title = { Text(title) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White
        ),
        navigationIcon = {
            if (showBack) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                }
            }
        },
        actions = {
            if (showMenu) {
                IconButton(onClick = { expanded = true }) {
                    Icon(Icons.Filled.MoreVert, contentDescription = null)
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.menu_favorites)) },
                        onClick = { expanded = false; onFavorites() }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.menu_russian)) },
                        onClick = { expanded = false; onLanguage("ru") }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.menu_english)) },
                        onClick = { expanded = false; onLanguage("en") }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.menu_about)) },
                        onClick = { expanded = false; onAbout() }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.logout)) },
                        onClick = { expanded = false; onLogout() }
                    )
                }
            }
        }
    )
}
