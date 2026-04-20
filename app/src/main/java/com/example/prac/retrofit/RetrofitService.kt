package com.example.prac.retrofit

import com.example.prac.api.ApiServices
import com.example.prac.utils.ApiBaseUrl
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLEngineResult
import kotlin.time.Duration

object RetrofitService {


    private val client = OkHttpClient.Builder()
        .addNetworkInterceptor {
            it.proceed(
                it.request().newBuilder()
                    .addHeader("Content-Type", "application/json")
                    .build()
            )
        }.connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()


    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(ApiBaseUrl.baseUrl)
            .build()
    }

    fun apiServices(): ApiServices {
        return getRetrofit().create(ApiServices::class.java)
    }

}