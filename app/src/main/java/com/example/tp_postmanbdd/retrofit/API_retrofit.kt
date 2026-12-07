package com.example.tp_postmanbdd.retrofit

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object API_retrofit {
    private const val base_URL ="https://8be234d7-4f04-4a44-81a2-6c0c7952875f.mock.pstmn.io"
    private val client = OkHttpClient.Builder().addInterceptor(HttpLoggingInterceptor()).build()
    val retrofit = Retrofit.Builder().baseUrl(base_URL).client(client).addConverterFactory(GsonConverterFactory.create()).build().create(Services::class.java)

}