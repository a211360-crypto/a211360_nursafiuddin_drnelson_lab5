package com.example.cupcake.data

import kotlinx.coroutines.flow.Flow

class CupcakeRepository(private val cupcakeDao: CupcakeDao) {
    val allOrders: Flow<List<CupcakeEntity>> = cupcakeDao.getAllOrders()

    suspend fun insert(order: CupcakeEntity) {
        cupcakeDao.insertOrder(order)
    }
}