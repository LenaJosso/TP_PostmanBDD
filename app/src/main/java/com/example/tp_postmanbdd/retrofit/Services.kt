package com.example.tp_postmanbdd.retrofit

import com.example.tp_postmanbdd.pojo.Item
import retrofit2.Response
//import okhttp3.Response

import retrofit2.http.GET

interface Services {
    @GET("loulou")
    suspend fun getEtudiant(): Response<Item>

    @GET("2027/Etudiant")
    suspend fun getEtudiantList(): Response<List<Item>>

}