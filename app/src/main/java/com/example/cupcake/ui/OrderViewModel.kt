package com.example.cupcake.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cupcake.data.CupcakeEntity
import com.example.cupcake.data.CupcakeRepository
import com.example.cupcake.data.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun setQuantity(numberCupcakes: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                quantity = numberCupcakes,
                flavor = "Chocolate Special", // Nilai lalai kek cawan
                date = "20/05/2026",
                price = "$${numberCupcakes * 3}" // Andaikan sebiji kek cawan berharga $3
            )
        }
    }

    // Fungsi Lab 5 untuk simpan data ke dalam Room Database
    fun saveOrderToRoom(repository: CupcakeRepository) {
        viewModelScope.launch {
            val currentUiState = _uiState.value
            val entity = CupcakeEntity(
                quantity = currentUiState.quantity,
                flavor = currentUiState.flavor,
                date = currentUiState.date,
                price = currentUiState.price
            )
            repository.insert(entity)
        }
    }
}