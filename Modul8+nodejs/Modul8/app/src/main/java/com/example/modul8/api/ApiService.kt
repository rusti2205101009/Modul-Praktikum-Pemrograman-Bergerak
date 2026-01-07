package com.example.modul8.api

import okhttp3.Request
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.*

interface ApiService {
    @GET("api/data")
//    fun getData(): Call<ApiResponse>
    fun getAll(): Call<ApiResponse>

    @POST("api/data")
//    fun sendData(@Body request: PostRequest): Call<ApiResponse>
    fun create(@Body request: PersonRequest): Call<ApiResponse>

    @PUT("api/data/{id}")
    fun update(
        @Path("id") id: Int,
        @Body request: PersonRequest
    ): Call<ApiResponse>

    @DELETE("api/data/{id}")
    fun delete(@Path("id") id: Int): Call<ApiResponse>
}

//data class ApiResponse(
//    val message: String,
//    val data: List<String>? = null
//)
//
//data class PostRequest(
//    val name: String
//)