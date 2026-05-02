package net.iessochoa.sergiocontreras.los_100_severitos.data.network

import android.content.Context
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import java.io.IOException

/**
 * NO TOCAR: Esto es infraestructura para simular llamadas a una API.
 */
class MockInterceptor(private val context: Context) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val url = request.url

        // Simulamos un retraso de red de entre 1.5 y 2.3 segundos
        // para que los alumnos tengan que gestionar el estado de carga (Loading)
        Thread.sleep(1500 + (Math.random() * 800).toLong())

        val filePrefix = when {
            url.encodedPath.contains("/productos") -> "carta"
            else -> null
        }

        // Sólo un endpoint por lo que a difrencia de code-of-rivia no tenemos url.encodedPath.cotains
        return if (filePrefix != null) {
            val page = url.queryParameter("page")?.toIntOrNull() ?: 1
            val fileName = when (page) {
                1 -> "${filePrefix}_page1.json"
                2 -> "${filePrefix}_page2.json"
                else -> "${filePrefix}_page1.json"
            }

            val jsonString = try {
                context.assets.open(fileName).bufferedReader().use { it.readText() }
            } catch (e: IOException) {
                // Fallback en caso de error al leer el archivo
                """{ "mesa": { "pagination": { "count": 0, "pages": 0, "next_url": null, "prev_url": null, "record_count": 0 }, "productos": [] } }"""
            }

            Response.Builder()
                .request(request)
                .protocol(Protocol.HTTP_1_1)
                .code(200)
                .message("OK")
                .body(jsonString.toResponseBody("application/json".toMediaType()))
                .addHeader("content-type", "application/json")
                .build()
        } else {
            // Si piden otro endpoint no reconocido, devolvemos 404
            Response.Builder()
                .request(request)
                .protocol(Protocol.HTTP_1_1)
                .code(404)
                .message("Not Found")
                .body("".toResponseBody(null))
                .build()
        }
    }
}
