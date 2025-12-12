package com.example.juiceapp.di

// Make sure all these imports are present
import com.example.juiceapp.AuthRetrofit
import com.example.juiceapp.service.AuthApiService
import com.example.juiceapp.service.PaymentApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    @AuthRetrofit // Use the specific Auth label
    fun provideAuthRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://8ea03814-120d-4127-81e4-9b8ec8955455.mock.pstmn.io")
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
    }


    @Provides
    @Singleton
    fun provideAuthApiService(@AuthRetrofit retrofit: Retrofit): AuthApiService {
        return retrofit.create(AuthApiService::class.java)
    }



    @Provides
    @Singleton
    @PaymentRetrofit // Use the specific Payment label
    fun providePaymentRetrofit(): Retrofit {

        return Retrofit.Builder()
            .baseUrl("https://26810309-bbae-4344-b125-117e065f158e.mock.pstmn.io/")
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
    }


    @Provides
    @Singleton
    fun providePaymentApi(@PaymentRetrofit retrofit: Retrofit): PaymentApi {
        return retrofit.create(PaymentApi::class.java)
    }
}
