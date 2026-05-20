package com.example.cupcake.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import com.example.cupcake.R
import com.example.cupcake.data.OrderUiState

@Composable
fun OrderSummaryScreen(
    orderUiState: OrderUiState,
    onSendButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))) {
            Text(text = "ORDER SUMMARY", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(text = "Quantity: ${orderUiState.quantity} cupcakes", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Flavor: ${orderUiState.flavor}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Date: ${orderUiState.date}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Total Price: ${orderUiState.price}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        }
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onSendButtonClicked
        ) {
            Text("Confirm & Save Order to Room Database")
        }
    }
}