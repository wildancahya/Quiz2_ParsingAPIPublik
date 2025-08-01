package com.example.latihanparsingapipublik.model

import com.google.gson.annotations.SerializedName

data class University(
    val name: String,
    val country: String,
    @SerializedName("web_pages") val webPages: List<String>
)