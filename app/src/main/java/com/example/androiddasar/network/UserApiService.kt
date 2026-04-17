package com.example.androiddasar.network

import com.example.androiddasar.model.User
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

//interface yang mendefinisikan endpoint API
interface UserApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}

//objek singleton untuk membuat instance retrofit
object ApiClient {
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val api: UserApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(UserApiService::class.java)
    }
}