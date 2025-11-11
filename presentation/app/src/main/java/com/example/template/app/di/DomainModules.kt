package com.example.template.app.di

import com.example.template.data.repositories.ItemsRepository
import com.example.template.domain.repository.ItemsRepositoryInterface
import com.example.template.domain.usecase.GetAllItemsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object DomainUseCaseModule {
    @Provides
    fun provideGetAllItemsUseCase(
        itemsRepository: ItemsRepositoryInterface
    ): GetAllItemsUseCase {
        return GetAllItemsUseCase(itemsRepository = itemsRepository)
    }
}