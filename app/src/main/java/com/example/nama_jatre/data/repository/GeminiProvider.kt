package com.example.nama_jatre.data.repository

import com.example.nama_jatre.BuildConfig
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

object GeminiProvider {
    private val generativeModel by lazy {
        GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = BuildConfig.GEMINI_API_KEY
        )
    }

    suspend fun getFestivalInsight(topic: String): String? {
        if (BuildConfig.GEMINI_API_KEY.isEmpty()) return null
        return try {
            val response = generativeModel.generateContent(
                content {
                    text("Provide a very short, warm, and cultural insight (max 2 sentences) about the following Indian festival tradition: $topic")
                }
            )
            response.text
        } catch (e: Exception) {
            null
        }
    }
}
