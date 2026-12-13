package com.example.carshopapp.ui.screens.favorites

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.carshopapp.R
import com.example.carshopapp.ui.components.AppTopBar
import com.example.carshopapp.ui.components.EmptyBox
import com.example.carshopapp.ui.components.OnResume

@Composable
fun FavoritesScreen(
    onBack: () -> Unit,
    viewModel: FavoritesViewModel = viewModel()
) {
    OnResume { viewModel.reload() }
    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.favorites),
                showBack = true,
                onBack = onBack,
                showMenu = false
            )
        }
    ) { padding ->
        if (viewModel.favorites.isEmpty()) {
            EmptyBox(stringResource(R.string.favorites_empty), Modifier.padding(padding))
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
                items(viewModel.favorites, key = { it.numberVin }) { fav ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${fav.mark} ${fav.model}", style = MaterialTheme.typography.titleMedium)
                                Text("${fav.color} • ${fav.yearCreate}")
                                Text("VIN: ${fav.numberVin}")
                            }
                            IconButton(onClick = { viewModel.remove(fav.numberVin) }) {
                                Icon(Icons.Filled.Delete, contentDescription = stringResource(R.string.delete))
                            }
                        }
                    }
                }
            }
        }
    }
}
