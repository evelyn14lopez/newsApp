package com.evelyn.technewsapp.network

import com.evelyn.technewsapp.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Servicio de API para News API
 * El apiKey se agrega automáticamente por el ApiKeyInterceptor
 */
interface NewsApiService {
    
    /**
     * Obtiene las noticias principales (top headlines)
     * @param country Código del país (ej: "us", "mx")
     * @param category Categoría de noticias (ej: "business", "technology")
     * @param page Número de página para paginación
     */
    @GET("v2/top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = "us",
        @Query("category") category: String? = null,
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20
    ): NewsResponse
    
    /**
     * Busca noticias por palabra clave
     * @param query Término de búsqueda
     * @param page Número de página para paginación
     */
    @GET("v2/everything")
    suspend fun searchNews(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20,
        @Query("sortBy") sortBy: String = "publishedAt"
    ): NewsResponse
    
    companion object {
        /**
         * Crea una instancia del servicio usando la configuración de Retrofit
         */
        fun create(): NewsApiService {
            return NetworkModule.retrofit.create(NewsApiService::class.java)
        }
    }
}
