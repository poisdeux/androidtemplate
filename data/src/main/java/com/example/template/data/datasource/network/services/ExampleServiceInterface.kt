package com.example.template.data.datasource.network.services

import com.example.template.data.values.ExampleItem
import retrofit2.http.GET

internal interface ExampleServiceInterface {
    @GET("all_items")
    suspend fun allItems(): List<ExampleItem>
}