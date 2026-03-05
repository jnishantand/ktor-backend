package com.mybackend

import kotlinx.serialization.Serializable

@Serializable
data class Note(
    val id: Int? = null,
    var title: String,
    var description: String
)

@Serializable
data class ApiResponse(val message: String)