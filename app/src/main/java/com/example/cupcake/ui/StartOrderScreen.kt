package com.example.cupcake.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cupcake.R

@Composable
fun StartOrderScreen(
    onNextButtonClicked: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Cupcake Ordering System",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_large)))

        Button(
            onClick = { onNextButtonClicked(1) },
            modifier = Modifier.fillMaxWidth().widthIn(min = 250.dp)
        ) {
            Text("Order 1 Cupcake")
        }
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small)))
        Button(
            onClick = { onNextButtonClicked(6) },
            modifier = Modifier.fillMaxWidth().widthIn(min = 250.dp)
        ) {
            Text("Order 6 Cupcakes")
        }
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small)))
        Button(
            onClick = { onNextButtonClicked(12) },
            modifier = Modifier.fillMaxWidth().widthIn(min = 250.dp)
        ) {
            Text("Order 12 Cupcakes")
        }
    }
}