package com.evelyn.technewsapp.network

import okhttp3.Interceptor
import okhttp3.Response
import com.evelyn.technewsapp.BuildConfig

/**
 * Interceptor que agrega automáticamente el query parameter apiKey a todas las requests
 */
class ApiKeyInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val originalUrl = originalRequest.url
        
        // Agregar el query parameter apiKey
        val urlWithApiKey = originalUrl.newBuilder()
            .addQueryParameter("apiKey", BuildConfig.NEWS_API_KEY)
            .build()
        
        // Crear nueva request con la URL modificada
        val newRequest = originalRequest.newBuilder()
            .url(urlWithApiKey)
            .build()
        
        return chain.proceed(newRequest)
    }
}
