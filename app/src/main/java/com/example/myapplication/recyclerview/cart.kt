package com.example.myapplication.recyclerview

data class Carditems(
    val id: Int,
    val name: String,
    val price: Double,
    val rating: Float,
    val imageResId: Int,
    var isSelected: Boolean = false
)