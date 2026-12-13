package com.example.carshopapp.ui.screens.catalog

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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.carshopapp.R
import com.example.carshopapp.data.model.FieldType
import com.example.carshopapp.ui.components.AppTopBar

@Composable
fun EntityFormScreen(
    section: String,
    id: String?,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    viewModel: EntityFormViewModel = viewModel()
) {
    remember(section, id) { viewModel.load(section, id); 0 }

    Scaffold(
        topBar = {
            AppTopBar(
                title = if (id == null) stringResource(R.string.add) else stringResource(R.string.edit),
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
            viewModel.spec.fields.forEach { field ->
                OutlinedTextField(
                    value = viewModel.values[field.key] ?: "",
                    onValueChange = { viewModel.set(field.key, it) },
                    label = { Text(stringResource(field.labelRes)) },
                    singleLine = true,
                    keyboardOptions = when (field.type) {
                        FieldType.INT -> KeyboardOptions(keyboardType = KeyboardType.Number)
                        FieldType.DECIMAL -> KeyboardOptions(keyboardType = KeyboardType.Decimal)
                        FieldType.TEXT -> KeyboardOptions.Default
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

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
