package com.example.carshopapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.carshopapp.ui.components.CarImage
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.stringResource
import androidx.fragment.app.Fragment
import com.example.carshopapp.R
import com.example.carshopapp.data.model.Car
import com.example.carshopapp.ui.theme.CarShopTheme
import com.example.carshopapp.util.ServiceLocator

// ЛР6: фрагмент с информацией об автомобиле (UI на Compose внутри ComposeView)
class CarDetailFragment : Fragment() {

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
                    var car by remember { mutableStateOf<Car?>(null) }
                    LaunchedEffect(vin) {
                        runCatching { ServiceLocator.carRepository.get(vin) }
                            .onSuccess { car = it }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DirectionsCar,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(8.dp)
                        )
                        val c = car
                        if (c != null) {
                            CarImage(
                                mark = c.mark,
                                model = c.model,
                                color = c.color,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )
                            Text("${c.mark} ${c.model}", style = MaterialTheme.typography.titleLarge)
                            Text("${stringResource(R.string.field_color)}: ${c.color}")
                            Text("${stringResource(R.string.field_complectation)}: ${c.complectation}")
                            Text("${stringResource(R.string.field_year)}: ${c.yearCreate}")
                            Text("${stringResource(R.string.field_vin)}: ${c.numberVin}")
                        } else {
                            Text(stringResource(R.string.loading))
                        }
                    }
                }
            }
        }
    }

    companion object {
        private const val ARG_VIN = "arg_vin"
        fun newInstance(vin: String) = CarDetailFragment().apply {
            arguments = Bundle().apply { putString(ARG_VIN, vin) }
        }
    }
}
