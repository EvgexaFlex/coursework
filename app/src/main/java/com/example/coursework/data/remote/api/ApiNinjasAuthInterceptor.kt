package com.example.coursework.data.remote.api

import okhttp3.Interceptor
import okhttp3.Response

class ApiNinjasAuthInterceptor(
    private val apiKey: String
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .apply {
                if (apiKey.isNotBlank()) {
                    header("X-Api-Key", apiKey)
                }
            }
            .build()

        return chain.proceed(request)
    }
}
