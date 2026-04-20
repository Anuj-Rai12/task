package com.example.prac.utils



object ApiBaseUrl{
    const val baseUrl="https://fakestoreapi.com/"
    const val endPoint="products"
}


sealed class ApiResponseHandler<T>(
    val data: T? = null,
    val exception: Exception? = null
) {
    class Loading<T>(data: T?) : ApiResponseHandler<T>(data)
    class Success<T>(data: T) : ApiResponseHandler<T>(data)
    class Error<T>(data: T? = null, exception: Exception?) : ApiResponseHandler<T>(data, exception)
}