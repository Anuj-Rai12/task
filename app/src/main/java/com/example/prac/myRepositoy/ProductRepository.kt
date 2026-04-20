package com.example.prac.myRepositoy

import com.example.prac.api.ApiServices
import com.example.prac.utils.ApiResponseHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class ProductRepository(private val apiService: ApiServices) {


    fun getProductResponse()= flow{
        emit(ApiResponseHandler.Loading("Loading Data"))
        try {
            val resp=apiService.getProducts()
            if (resp.isSuccessful){
                emit(ApiResponseHandler.Success(resp.body()))
            }else{
                emit(ApiResponseHandler.Error(exception = Exception("Something went wrong")))
            }
        }catch (e: Exception){
            emit(ApiResponseHandler.Error(exception = e))
        }
    }.flowOn(Dispatchers.IO)



}