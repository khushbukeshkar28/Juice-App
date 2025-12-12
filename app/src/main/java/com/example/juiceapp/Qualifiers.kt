package com.example.juiceapp


import javax.inject.Qualifier
// Label for the Authentication API
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AuthRetrofit

// Label for the Payment API
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class PaymentRetrofit