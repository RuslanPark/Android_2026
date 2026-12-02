package com.example.task11.di

import com.example.task11.data.AppDetailsRepositoryImpl
import com.example.task11.data.AppsRepositoryImpl
import com.example.task11.domain.AppDetailsRepository
import com.example.task11.domain.AppsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    @Singleton
    fun bindAppsRepository(impl: AppsRepositoryImpl): AppsRepository

    @Binds
    @Singleton
    fun bindAppDetailsRepository(impl: AppDetailsRepositoryImpl): AppDetailsRepository
}
