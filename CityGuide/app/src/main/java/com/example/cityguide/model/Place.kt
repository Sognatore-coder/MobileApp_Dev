package com.example.cityguide.model

import androidx.annotation.DrawableRes

// Категория мест
data class Category(
    val id: String,
    val name: String,
    @DrawableRes val iconResId: Int
)

// Место
data class Place(
    val id: String,
    val categoryId: String,
    val name: String,
    val description: String,
    val details: List<Pair<String, String>>,
    @DrawableRes val imageResId: Int
)