package com.example.carshopapp.ui.screens.catalog

import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.carshopapp.R
import com.example.carshopapp.ui.components.AppTopBar
import com.example.carshopapp.ui.components.EmptyBox
import com.example.carshopapp.ui.components.ErrorBox
import com.example.carshopapp.ui.components.LoadingBox
import com.example.carshopapp.ui.components.OnResume
import com.example.carshopapp.util.UiState

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun EntityListScreen(
    section: String,
    onBack: () -> Unit,
    onAdd: (String) -> Unit,
    onEdit: (section: String, id: String) -> Unit,
    viewModel: EntityListViewModel = viewModel()
) {
    val context = LocalContext.current
    remember(section) { viewModel.init(section); 0 }
    OnResume { if (viewModel.isReady) viewModel.reload() }

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(viewModel.spec.titleRes),
                showBack = true,
                onBack = onBack,
                showMenu = false
            )
        },
        floatingActionButton = {
            if (viewModel.isAdmin) {
                FloatingActionButton(onClick = { onAdd(section) }) {
                    Icon(Icons.Filled.Add, contentDescription = stringResource(R.string.add))
                }
            }
        }
    ) { padding ->
        when (val s = viewModel.state) {
            is UiState.Loading -> LoadingBox(Modifier.padding(padding))
            is UiState.Error -> ErrorBox(stringResource(R.string.error_network), onRetry = { viewModel.reload() }, modifier = Modifier.padding(padding))
            is UiState.Success -> {
                if (viewModel.rows.isEmpty()) {
                    EmptyBox(stringResource(R.string.empty_list), Modifier.padding(padding))
                } else {
                    val spec = viewModel.spec
                    LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
                        items(viewModel.rows) { row ->
                            val id = spec.idOf(row)
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                                    .combinedClickable(
                                        onClick = {
                                            if (viewModel.isAdmin) {
                                                onEdit(section, id)
                                            } else {
                                                Toast.makeText(
                                                    context,
                                                    "${spec.rowTitle(row)} — ${spec.rowSubtitle(row)}",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        },
                                        onLongClick = {
                                            if (viewModel.isAdmin) {
                                                viewModel.delete(id) {
                                                    Toast.makeText(context, context.getString(R.string.deleted_ok), Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                        }
                                    )
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(text = spec.rowTitle(row), style = MaterialTheme.typography.titleMedium)
                                    Text(text = spec.rowSubtitle(row), style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
