package net.iessochoa.sergiocontreras.los_100_severitos.data.network

import android.content.Context
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

/**
 *
 * Esto te lo doy ya preparado, así no tienes problema montando el interceptor.
 * NO es preciso que toques nada aquí
 */
object RetrofitClient {
    private val json = Json {
        ignoreUnknownKeys = true // Importante por si el JSON tuviera más campos de los que usan
        coerceInputValues = true // Importante por si el JSON tuviera valores null
    }

    private fun getClient(context: Context): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(MockInterceptor(context)) // Esta línea reemplaza el interceptor real
            .build()
    }

    fun getApiService(context: Context): CartaApiService {
        return Retrofit.Builder()
            .baseUrl("https://api.los100severitos.com/") // URL ficticia
            .client(getClient(context))
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(CartaApiService::class.java)
    }
}