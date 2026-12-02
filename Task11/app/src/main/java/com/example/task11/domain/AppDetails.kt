package com.example.task11.domain

data class AppDetails(
    val id: String,
    val name: String,
    val developer: String,
    val category: String,
    val ageRating: Int,
    val sizeMb: Double,
    val iconUrl: String,
    val screenshotUrls: List<String>,
    val description: String,
    val isInWishlist: Boolean = false,
)
