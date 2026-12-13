package com.example.carshopapp.ui.screens.workers

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.carshopapp.util.UiState

@Composable
fun WorkersScreen(
    onBack: () -> Unit,
    viewModel: WorkersViewModel = viewModel()
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.workers),
                showBack = true,
                onBack = onBack,
                showMenu = false
            )
        }
    ) { padding ->
        when (val s = viewModel.state) {
            is UiState.Loading -> LoadingBox(Modifier.padding(padding))
            is UiState.Error -> ErrorBox(stringResource(R.string.error_network), { viewModel.reload() }, Modifier.padding(padding))
            is UiState.Success -> {
                if (viewModel.workers.isEmpty()) {
                    EmptyBox(stringResource(R.string.empty_list), Modifier.padding(padding))
                } else {
                    LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
                        items(viewModel.workers, key = { it.workerId }) { worker ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                                    .clickable {
                                        // ЛР2: Toast с информацией об объекте
                                        Toast.makeText(
                                            context,
                                            "${worker.surname} ${worker.firstname} — ${worker.post}",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "${worker.surname} ${worker.firstname} ${worker.lastname}",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text("${stringResource(R.string.field_post)}: ${worker.post}")
                                    Text("${stringResource(R.string.field_salary)}: ${worker.salary}")
                                    Text(
                                        text = "${stringResource(R.string.field_phone)}: ${worker.phoneNumber}",
                                        modifier = Modifier.clickable {
                                            // ЛР5: неявное намерение — позвонить работнику
                                            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${worker.phoneNumber}"))
                                            context.startActivity(intent)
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
