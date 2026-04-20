package com.example.prac.api

import com.example.prac.datamodel.ProductResponse
import com.example.prac.utils.ApiBaseUrl
import retrofit2.Response
import retrofit2.http.GET

interface ApiServices {

    @GET(ApiBaseUrl.endPoint)
    suspend fun getProducts(): Response<ProductResponse>

}