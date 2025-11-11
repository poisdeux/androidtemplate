package com.example.template.data.di

import com.example.template.data.datasource.network.services.ApiClient
import com.example.template.data.datasource.network.services.ApiClientInterface
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ApiClientModule {
    @Singleton
    @Binds
    internal abstract fun bindApiClient(
        apiClient: ApiClient
    ): ApiClientInterface
}