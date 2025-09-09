package com.example.binnyappkt.network

import com.example.binnyappkt.mainscreen.Post
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("posts")  // yeh API endpoint URL ka last part hai
    fun getPosts(): Call<List<Post>>
}