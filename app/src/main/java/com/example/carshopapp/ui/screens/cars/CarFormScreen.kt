package com.example.carshopapp.ui.screens.cars

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.carshopapp.R
import com.example.carshopapp.ui.components.AppTopBar

@Composable
fun CarFormScreen(
    vin: String?,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    viewModel: CarFormViewModel = viewModel()
) {
    LaunchedEffect(vin) { viewModel.load(vin) }

    Scaffold(
        topBar = {
            AppTopBar(
                title = if (vin == null) stringResource(R.string.add) else stringResource(R.string.edit),
                showBack = true,
                onBack = onBack,
                showMenu = false
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(viewModel.mark, { viewModel.mark = it }, label = { Text(stringResource(R.string.field_mark)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(viewModel.model, { viewModel.model = it }, label = { Text(stringResource(R.string.field_model)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(viewModel.color, { viewModel.color = it }, label = { Text(stringResource(R.string.field_color)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(viewModel.complectation, { viewModel.complectation = it }, label = { Text(stringResource(R.string.field_complectation)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                viewModel.year,
                { viewModel.year = it },
                label = { Text(stringResource(R.string.field_year)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            viewModel.error?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }

            Button(
                onClick = { viewModel.save(onSaved) },
                enabled = !viewModel.loading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.save))
            }
        }
    }
}
