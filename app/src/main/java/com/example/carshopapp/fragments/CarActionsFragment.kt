package com.example.carshopapp.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import com.example.carshopapp.R
import com.example.carshopapp.data.model.Car
import com.example.carshopapp.ui.theme.CarShopTheme
import com.example.carshopapp.util.ServiceLocator

// ЛР6: второй фрагмент экрана; ЛР5: явные и неявные намерения
class CarActionsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val vin = arguments?.getString(ARG_VIN) ?: ""
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                CarShopTheme {
                    ActionsContent(vin)
                }
            }
        }
    }

    @Composable
    private fun ActionsContent(vin: String) {
        val context = LocalContext.current
        val favorites = ServiceLocator.favoriteRepository

        var car by remember { mutableStateOf<Car?>(null) }
        var isFav by remember { mutableStateOf(favorites.isFavorite(vin)) }
        LaunchedEffect(vin) {
            runCatching { ServiceLocator.carRepository.get(vin) }.onSuccess { car = it }
        }

        Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // ЛР5: неявное намерение — поделиться информацией
                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        val c = car ?: return@OutlinedButton
                        val text = "${c.mark} ${c.model}, ${c.color}, ${c.yearCreate}, VIN ${c.numberVin}"
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, text)
                        }
                        context.startActivity(Intent.createChooser(intent, null))
                    }
                ) { Text(stringResource(R.string.share)) }

                // ЛР5: неявное намерение — открыть карту
                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Автосалон"))
                        context.startActivity(Intent.createChooser(intent, null))
                    }
                ) { Text(stringResource(R.string.open_map)) }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // ЛР5: неявное намерение — позвонить
                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+78612000000"))
                        context.startActivity(intent)
                    }
                ) { Text(stringResource(R.string.call)) }

                // ЛР5: неявное намерение — открыть сайт
                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://example.com"))
                        context.startActivity(intent)
                    }
                ) { Text(stringResource(R.string.website)) }
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                onClick = {
                    val c = car ?: return@Button
                    isFav = favorites.toggle(c)
                    val msg = if (isFav) R.string.added_to_favorites else R.string.removed_from_favorites
                    Toast.makeText(context, context.getString(msg), Toast.LENGTH_SHORT).show()
                }
            ) {
                Text(stringResource(if (isFav) R.string.remove_from_favorites else R.string.add_to_favorites))
            }

            // ЛР5: явный результат — вернуть VIN для редактирования в вызвавшую Activity
            if (ServiceLocator.session.role == com.example.carshopapp.data.local.SessionStore.ROLE_ADMIN) {
                Button(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    onClick = { (activity as? CarsFragmentActivity)?.requestEdit(vin) }
                ) {
                    Text(stringResource(R.string.edit))
                }
            }
        }
    }

    companion object {
        private const val ARG_VIN = "arg_vin"
        fun newInstance(vin: String) = CarActionsFragment().apply {
            arguments = Bundle().apply { putString(ARG_VIN, vin) }
        }
    }
}
