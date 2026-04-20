package com.example.prac.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.prac.datamodel.ProductResponseItem
import com.example.prac.myRepositoy.ProductRepository
import com.example.prac.retrofit.RetrofitService
import com.example.prac.utils.ApiResponseHandler
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProductRepository(RetrofitService.apiServices())


    private val _productList =
        MutableStateFlow(arrayListOf<ProductResponseItem>())
    val productList: StateFlow<ArrayList<ProductResponseItem>>
        get() = _productList


    private val _productSelectedList =
        MutableStateFlow(arrayListOf<ProductResponseItem>())
    val productSelectedList: StateFlow<ArrayList<ProductResponseItem>>
        get() = _productSelectedList

    init {
        viewModelScope.launch {
            repository.getProductResponse().collectLatest {
                when (it) {
                    is ApiResponseHandler.Error<*> -> {
                        Log.i("ERROR", "${it.exception}")
                    }

                    is ApiResponseHandler.Loading<*> -> {
                        Log.i("LOADING", "${it.data}")
                    }

                    is ApiResponseHandler.Success<*> -> {
                        Log.i("SUCCESS", "${it.data}")
                        val data = it.data as? List<ProductResponseItem>
                        _productList.value = ArrayList(data ?: emptyList())
                    }
                }
            }

        }
    }


    fun onItemSelected(index: Int, isSelected: Boolean) {
        viewModelScope.launch {
            if (isSelected) {
                val currentProductList = ArrayList(_productList.value)
                if (index in currentProductList.indices) {
                    val item = currentProductList.removeAt(index)
                    _productList.emit(currentProductList)

                    val currentSelectedList = ArrayList(_productSelectedList.value)
                    currentSelectedList.add(item)
                    _productSelectedList.emit(currentSelectedList)
                }
            } else {
                val currentSelectedList = ArrayList(_productSelectedList.value)
                if (index in currentSelectedList.indices) {
                    val item = currentSelectedList.removeAt(index)
                    _productSelectedList.emit(currentSelectedList)
                    val currentProductList = ArrayList(_productList.value)
                    currentProductList.add(item)
                    _productList.emit(currentProductList)
                }
            }
        }
    }


    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }


}