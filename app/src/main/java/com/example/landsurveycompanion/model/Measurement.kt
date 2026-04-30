package com.example.landsurveycompanion.model

data class Measurement(
    val id: Int,
    val projectId: Int,
    val type: String,
    val distance: String,
    val angle: String,
    val notes: String
)