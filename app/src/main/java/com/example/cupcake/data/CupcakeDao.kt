package com.example.cupcake.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CupcakeDao {
    @Insert
    suspend fun insertOrder(order: CupcakeEntity)

    @Query("SELECT * FROM cupcake_orders ORDER BY id DESC")
    fun getAllOrders(): Flow<List<CupcakeEntity>>
}