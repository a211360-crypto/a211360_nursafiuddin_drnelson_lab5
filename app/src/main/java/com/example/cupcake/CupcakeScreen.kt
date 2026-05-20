package com.example.cupcake

import android.content.Context
import android.content.Intent
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api // <-- Diimport untuk hilangkan amaran
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import kotlin.OptIn // <-- Diimport untuk hilangkan amaran
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cupcake.data.CupcakeDatabase
import com.example.cupcake.data.CupcakeRepository
import com.example.cupcake.ui.OrderSummaryScreen
import com.example.cupcake.ui.OrderViewModel
import com.example.cupcake.ui.StartOrderScreen

enum class CupcakeScreen(@StringRes val title: Int) {
    Start(title = R.string.app_name),
    Summary(title = R.string.order_summary)
}

@OptIn(ExperimentalMaterial3Api::class) // <-- TAMBAH BARIS INI UNTUK HILANGKAN TEKS KUNING EXPERIMENTAL API
@Composable
fun CupcakeApp(
    viewModel: OrderViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = CupcakeScreen.valueOf(
        backStackEntry?.destination?.route ?: CupcakeScreen.Start.name
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(currentScreen.title)) },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        val uiState by viewModel.uiState.collectAsState()

        NavHost(
            navController = navController,
            startDestination = CupcakeScreen.Start.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = CupcakeScreen.Start.name) {
                StartOrderScreen(
                    onNextButtonClicked = { quantity ->
                        viewModel.setQuantity(quantity)
                        navController.navigate(CupcakeScreen.Summary.name)
                    },
                    modifier = Modifier.fillMaxSize().padding(dimensionResource(R.dimen.padding_medium))
                )
            }
            composable(route = CupcakeScreen.Summary.name) {
                val context = LocalContext.current
                val database = CupcakeDatabase.getDatabase(context)
                val repository = CupcakeRepository(database.cupcakeDao())

                OrderSummaryScreen(
                    orderUiState = uiState,
                    onSendButtonClicked = {
                        // 1. Simpan data secara automatik ke dalam Room Database
                        viewModel.saveOrderToRoom(repository)

                        // 2. Lakukan perkongsian Intent luaran (Sistem Asal)
                        val orderSummary = "Ordered ${uiState.quantity} cupcakes!"
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "New Cupcake Order")
                            putExtra(Intent.EXTRA_TEXT, orderSummary)
                        }
                        context.startActivity(Intent.createChooser(intent, "Share Order"))
                    },
                    modifier = Modifier.fillMaxHeight()
                )
            }
        }
    }
}