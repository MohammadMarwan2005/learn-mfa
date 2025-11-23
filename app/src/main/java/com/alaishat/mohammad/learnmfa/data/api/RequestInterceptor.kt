package com.alaishat.mohammad.learnmfa.data.api

import okhttp3.Interceptor
import okhttp3.Response

/**
 * Created by Mohammad Al-Aishat on Feb/11/2025.
 * Learn MFA Project.
 */
class RequestInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()
        
        // Add API key if available in BuildConfig
        // Note: You'll need to add API_KEY to your build.gradle.kts buildConfigField
        // Example:
        // buildTypes {
        //     debug {
        //         buildConfigField("String", "API_KEY", "\"your-api-key\"")
        //     }
        // }
        // Then uncomment: requestBuilder.addHeader("APIKEY", BuildConfig.API_KEY)
        
        // Add authorization token if available
        // This can be enhanced later when you have token management
        // token?.let {
        //     requestBuilder.addHeader("Authorization", "Bearer $it")
        // }

        return chain.proceed(requestBuilder.build())
    }
}