package com.example.cupcake.data

// Baris import di bawah ini wajib ada supaya warna merah pada Entity dan PrimaryKey hilang
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cupcake_orders")
data class CupcakeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val quantity: Int,
    val flavor: String,
    val date: String,
    val price: String
)