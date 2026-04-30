package com.example.landsurveycompanion.model

data class SurveyPoint(
    val id: Int,
    val projectId: Int,
    val label: String,
    val pointType: String,
    val latitude: String,
    val longitude: String,
    val elevation: String,
    val description: String,
    val status: String
)