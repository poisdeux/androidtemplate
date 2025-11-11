package com.example.template.navigation.di

import com.example.template.navigation.MainNavigator
import com.example.template.navigation.NavigationDestination
import com.example.template.navigation.Navigator
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NavigatorModule {
    @Singleton
    @Binds
    abstract fun bindNavigator(
        navigator: MainNavigator
    ): Navigator
}

@Module
@InstallIn(SingletonComponent::class)
object NavigationDestinationModule {
    @Singleton
    @Provides
    fun provideStartDestination(): NavigationDestination = NavigationDestination.AllItemsRoute
}