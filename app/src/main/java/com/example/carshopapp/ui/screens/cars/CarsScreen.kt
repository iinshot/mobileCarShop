package com.example.carshopapp.ui.screens.cars

import android.app.Activity
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.carshopapp.R
import com.example.carshopapp.fragments.CarsFragmentActivity
import com.example.carshopapp.ui.components.AppTopBar
import com.example.carshopapp.ui.components.CarItemCard
import com.example.carshopapp.ui.components.DetectShake
import com.example.carshopapp.ui.components.EmptyBox
import com.example.carshopapp.ui.components.ErrorBox
import com.example.carshopapp.ui.components.LoadingBox
import com.example.carshopapp.ui.components.OnResume
import com.example.carshopapp.util.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarsScreen(
    onBack: () -> Unit,
    onAddCar: () -> Unit,
    onEditCar: (String) -> Unit,
    viewModel: CarsViewModel = viewModel()
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()

    OnResume { viewModel.reload() }

    // Датчик (акселерометр): встряхивание телефона обновляет список авто.
    DetectShake {
        viewModel.reload()
        Toast.makeText(context, context.getString(R.string.shake_refreshed), Toast.LENGTH_SHORT).show()
    }

    // ЛР5: запуск Activity с фрагментами и получение результата (startActivityForResult)
    val detailLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val editVin = result.data?.getStringExtra(CarsFragmentActivity.RESULT_EDIT_VIN)
            if (editVin != null) onEditCar(editVin)
        }
    }

    val reachedEnd by remember {
        derivedStateOf {
            val last = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            last >= viewModel.cars.size - 1
        }
    }
    LaunchedEffect(reachedEnd) {
        if (reachedEnd) viewModel.loadMore()
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.cars),
                showBack = true,
                onBack = onBack,
                showMenu = false
            )
        },
        floatingActionButton = {
            if (viewModel.isAdmin) {
                FloatingActionButton(onClick = onAddCar) {
                    Icon(Icons.Filled.Add, contentDescription = stringResource(R.string.add))
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            androidx.compose.foundation.layout.Column(modifier = Modifier.fillMaxSize()) {
                OutlinedTextField(
                    value = viewModel.search,
                    onValueChange = {
                        viewModel.onSearchChange(it)
                        viewModel.reload()
                    },
                    label = { androidx.compose.material3.Text(stringResource(R.string.search)) },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                )

                when (val s = viewModel.state) {
                    is UiState.Loading -> LoadingBox()
                    is UiState.Error -> ErrorBox(stringResource(R.string.error_network), onRetry = { viewModel.reload() })
                    is UiState.Success -> {
                        if (viewModel.cars.isEmpty()) {
                            EmptyBox(stringResource(R.string.empty_list))
                        } else {
                            LazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
                                items(viewModel.cars, key = { it.numberVin }) { car ->
                                    CarItemCard(
                                        car = car,
                                        isFavorite = viewModel.isFavorite(car.numberVin),
                                        onClick = {
                                            val intent = Intent(context, CarsFragmentActivity::class.java)
                                                .putExtra(CarsFragmentActivity.EXTRA_VIN, car.numberVin)
                                            detailLauncher.launch(intent)
                                        },
                                        onLongClick = {
                                            if (viewModel.isAdmin) {
                                                viewModel.delete(car.numberVin) {
                                                    Toast.makeText(context, context.getString(R.string.delete), Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                        },
                                        onToggleFavorite = {
                                            val added = viewModel.toggleFavorite(car)
                                            val msg = if (added) R.string.added_to_favorites else R.string.removed_from_favorites
                                            Toast.makeText(context, context.getString(msg), Toast.LENGTH_SHORT).show()
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
