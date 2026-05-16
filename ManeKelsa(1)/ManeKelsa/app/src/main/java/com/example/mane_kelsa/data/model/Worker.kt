package com.example.mane_kelsa.data.model

data class Worker(
    val id: String = "",
    val name: String = "",
    val profileImageUrl: String = "",
    val skillCategory: String = "",
    val phoneNumber: String = "",
    val locality: String = "",
    val dailyWage: Double = 0.0,
    val isAvailable: Boolean = true,
    val rating: Float = 0f,
    val thumbsUpCount: Int = 0,
    val experienceYears: Int = 0,
    val languages: List<String> = emptyList(),
    val gender: String = "",
    val age: Int = 0,
    val workingHours: String = ""
)
