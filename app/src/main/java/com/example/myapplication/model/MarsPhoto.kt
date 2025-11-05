package com.example.myapplication.model

data class MarsPhoto(
    val id: String,
    val img_src: String,
    val earth_date: String
)

data class MarsPhotosResponse(
    val photos: List<MarsPhoto>
)