package com.example.template.data.di

import android.content.Context
import com.example.template.data.repositories.ItemsRepository
import com.example.template.data.utilities.NetworkConnectivity
import com.example.template.domain.repository.ItemsRepositoryInterface
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) // Or another component like ViewModelComponent
abstract class DataLayerModule {

    @Binds
    @Singleton
    abstract fun bindItemsRepository(
        itemsRepositoryImpl: ItemsRepository
    ): ItemsRepositoryInterface
}

@Module
@InstallIn(SingletonComponent::class)
object NetworkConnectivityModule {
    @Provides
    @Singleton
    internal fun provideNetworkConnectivityChecker(@ApplicationContext context: Context): NetworkConnectivity {
        return NetworkConnectivity(context)
    }
}