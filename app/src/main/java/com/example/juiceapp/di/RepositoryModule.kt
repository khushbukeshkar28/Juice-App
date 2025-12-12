package com.example.juiceapp.di

import com.example.juiceapp.db.CartDao
import com.example.juiceapp.db.ProductDao
import com.example.juiceapp.respository.JuiceRepository
import com.example.juiceapp.respository.JuiceRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    fun provideJuiceRepository(
        productDao: ProductDao,
        cartDao: CartDao
    ): JuiceRepository {
        return JuiceRepositoryImpl(productDao, cartDao)
    }
}
