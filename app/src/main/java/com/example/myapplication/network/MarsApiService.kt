package com.example.myapplication.network

import com.example.myapplication.model.MarsPhotosResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

private const val BASE_URL = "https://api.nasa.gov/mars-photos/api/v1/rovers/"


interface MarsApiService {

    @GET("curiosity/photos")
    suspend fun getPhotos(
        @Query("sol") sol: Int = 1000,
        @Query("api_key") apiKey: String = "BHnVWgjnPzTfxccrNoX75QEzhPbDgkFfU6h2O6t1"
    ): MarsPhotosResponse
}
object MarsApi {
    val retrofitService: MarsApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()


        retrofit.create(MarsApiService::class.java)
    }
}