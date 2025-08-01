package com.example.latihanparsingapipublik.network

import com.example.latihanparsingapipublik.model.University
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface UniversityApi {
    @GET("search")
    fun getUniversities(@Query("country") country: String): Call<List<University>>
}