package com.example.carshopapp.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.carshopapp.R
import com.example.carshopapp.ui.components.AppTopBar
import com.example.carshopapp.ui.components.RoleBadge

private data class HomeTile(val titleRes: Int, val route: String?, val section: String?)

@Composable
fun HomeScreen(
    onOpenCars: () -> Unit,
    onOpenWorkers: () -> Unit,
    onOpenCatalog: (section: String) -> Unit,
    onOpenFavorites: () -> Unit,
    onLanguage: (String) -> Unit,
    onAbout: () -> Unit,
    onLogout: () -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val dataTiles = listOf(
        HomeTile(R.string.cars, "cars", null),
        HomeTile(R.string.workers, null, "workers"),
        HomeTile(R.string.clients, null, "clients"),
        HomeTile(R.string.admissions, null, "admissions"),
        HomeTile(R.string.expanses, null, "expanses")
    )
    val refTiles = listOf(
        HomeTile(R.string.companies, null, "companies"),
        HomeTile(R.string.directors, null, "directors"),
        HomeTile(R.string.drivers, null, "drivers"),
        HomeTile(R.string.sellers, null, "sellers"),
        HomeTile(R.string.accountants, null, "accountants"),
        HomeTile(R.string.lifeguards, null, "lifeguards")
    )

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.home_title),
                onLanguage = onLanguage,
                onAbout = onAbout,
                onFavorites = onOpenFavorites,
                onLogout = onLogout
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(
                            R.string.welcome_fmt,
                            viewModel.username ?: stringResource(R.string.role_guest)
                        ),
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f).padding(end = 8.dp)
                    )
                    RoleBadge(role = viewModel.role)
                }
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                SectionTitle(stringResource(R.string.section_data))
            }
            items(dataTiles) { tile ->
                TileCard(tile, onOpenCars, onOpenWorkers, onOpenCatalog)
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                SectionTitle(stringResource(R.string.section_reference))
            }
            items(refTiles) { tile ->
                TileCard(tile, onOpenCars, onOpenWorkers, onOpenCatalog)
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(start = 12.dp, top = 12.dp, bottom = 4.dp)
    )
}

@Composable
private fun TileCard(
    tile: HomeTile,
    onOpenCars: () -> Unit,
    onOpenWorkers: () -> Unit,
    onOpenCatalog: (String) -> Unit
) {
    val title = stringResource(tile.titleRes)
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .height(90.dp)
            .clickable {
                when (tile.route) {
                    "cars" -> onOpenCars()
                    "workers" -> onOpenWorkers()
                    else -> tile.section?.let { onOpenCatalog(it) }
                }
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = title, textAlign = TextAlign.Center, style = MaterialTheme.typography.titleMedium)
        }
    }
}
