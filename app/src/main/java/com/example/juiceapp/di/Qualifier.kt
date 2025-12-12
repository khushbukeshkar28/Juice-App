package com.example.juiceapp.di

import javax.inject.Qualifier

// Qualifier for the main app's Retrofit instance
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainAppRetrofit

// Qualifier for the payment service's Retrofit instance
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class PaymentRetrofit
