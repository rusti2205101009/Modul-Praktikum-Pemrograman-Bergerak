package com.example.modul8.api

data class Person (
    val id: Int? = null,
    val name: String,
    val age: Int,
    val gender: String,
    val job: String
)

data class PersonRequest(
    val name: String,
    val age: Int,
    val gender: String,
    val job: String
)

data class ApiResponse(
    val message : String,
    val data: List<Person>? = null
)