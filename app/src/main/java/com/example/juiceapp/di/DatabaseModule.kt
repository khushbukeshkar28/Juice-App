package com.example.juiceapp.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.juiceapp.db.AppDatabase
import com.example.juiceapp.db.CartDao
import com.example.juiceapp.db.ProductDao
import com.example.juiceapp.db.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import dagger.hilt.android.qualifiers.ApplicationContext
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "user_db"
        ).build()

    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()
    @Provides
    fun provideCartDao(db: AppDatabase): CartDao = db.cartDao()

    // Add this method for ProductDao
    @Provides
    fun provideProductDao(db: AppDatabase): ProductDao = db.productDao()
}
