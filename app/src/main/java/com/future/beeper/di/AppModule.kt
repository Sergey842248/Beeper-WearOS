package com.future.beeper.di

import android.content.Context
import com.future.beeper.data.api.BeeperApi
import com.future.beeper.data.repository.ApiService
import com.future.beeper.data.repository.BeeperRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing dependencies
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    /**
     * Provide BeeperApi instance
     */
    @Provides
    @Singleton
    fun provideBeeperApi(@ApplicationContext context: Context): BeeperApi {
        return ApiService.createBeeperApi(context)
    }
    
    /**
     * Provide BeeperRepository instance
     */
    @Provides
    @Singleton
    fun provideBeeperRepository(api: BeeperApi): BeeperRepository {
        return BeeperRepository(api)
    }
    
    /**
     * Initialize ApiService
     */
    @Provides
    @Singleton
    fun provideApiServiceInitializer(@ApplicationContext context: Context): ApiService {
        ApiService.initialize(context)
        return ApiService
    }
}
