package com.example.template.data.datasource.network.services

import com.example.template.data.BuildConfig
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Inject

internal class ApiClient @Inject constructor() : ApiClientInterface {

    override val exampleServiceInterface: ExampleServiceInterface by lazy {
        retrofit.create(ExampleServiceInterface::class.java)
    }

    private val retrofit = createRetrofit()

    private fun createRetrofit(): Retrofit {
        val gsonBuilder = GsonBuilder().create()

        val okHttpClientBuilder = OkHttpClient.Builder()

        if (BuildConfig.DEBUG) {
            okHttpClientBuilder.addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
        }

        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create(gsonBuilder))
            .client(okHttpClientBuilder.build())
            .build()
    }
}