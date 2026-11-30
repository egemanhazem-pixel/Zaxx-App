package com.example.ai

import com.example.data.model.AppLanguage
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

data class GeneratedConceptBrief(
    val logline: String,
    val visualDirection: String,
    val audioMood: String,
    val recommendedServiceId: String,
    val refinedDescription: String
)

interface CreativeDirectorAiGateway {
    fun streamTreatment(
        ideaPrompt: String,
        serviceTitle: String,
        language: AppLanguage
    ): Flow<String>

    suspend fun generateStructuredBrief(
        ideaPrompt: String,
        availableServiceIds: List<String>,
        language: AppLanguage
    ): GeneratedConceptBrief
}

class FirebaseCreativeDirectorGateway : CreativeDirectorAiGateway {

    // Lazily initialized so Firebase.ai is only evaluated after App Check & FirebaseApp init.
    private val streamingModel by lazy {
        Firebase.ai.generativeModel(modelName = "gemini-3.8-flash")
    }

    private val structuredSchema = Schema.obj(
        properties = mapOf(
            "logline" to Schema.string(description = "One-sentence cinematic concept hook"),
            "visualDirection" to Schema.string(description = "Lighting, camera, color, and motion direction"),
            "audioMood" to Schema.string(description = "Recommended music, sound design, and pacing"),
            "recommendedServiceId" to Schema.string(
                description = "Exact matching service ID from the provided list"
            ),
            "refinedDescription" to Schema.string(
                description = "Client-ready project brief paragraph ready for production intake"
            )
        )
    )

    private val structuredModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = structuredSchema
            }
        )
    }

    override fun streamTreatment(
        ideaPrompt: String,
        serviceTitle: String,
        language: AppLanguage
    ): Flow<String> {
        val langInstruction = if (language == AppLanguage.AR) {
            "Respond entirely in modern, eloquent Arabic."
        } else {
            "Respond entirely in crisp, editorial English."
        }
        val prompt = """
            You are the Senior Creative Director at Zaxx Studio, a cinematic multimedia production and creative studio.
            $langInstruction
            Selected Studio Discipline: $serviceTitle
            Client Idea / Prompt: $ideaPrompt

            Craft a concise, inspiring creative treatment covering:
            1. Creative Concept & Logline
            2. Visual Direction (framing, lighting, palette, motion)
            3. Sound & Music Direction
            4. Suggested Production Deliverables

            Keep it focused, bold, and practical (under 220 words). Do not invent fake company contact info or past client claims.
        """.trimIndent()

        return streamingModel.generateContentStream(prompt)
            .mapNotNull { chunk -> chunk.text }
    }

    override suspend fun generateStructuredBrief(
        ideaPrompt: String,
        availableServiceIds: List<String>,
        language: AppLanguage
    ): GeneratedConceptBrief {
        val langInstruction = if (language == AppLanguage.AR) {
            "Write all descriptive text values in Arabic, except recommendedServiceId which must remain an exact ID from the list."
        } else {
            "Write all descriptive text values in English."
        }
        val prompt = """
            You are the Senior Creative Director at Zaxx Studio.
            $langInstruction
            Available service IDs: ${availableServiceIds.joinToString(", ")}
            Client raw idea: $ideaPrompt

            Produce a structured creative brief JSON with logline, visualDirection, audioMood, recommendedServiceId (must be one of the available service IDs), and refinedDescription (3-4 clear sentences ready to paste into a project inquiry form).
        """.trimIndent()

        val response = withTimeout(60_000L) {
            structuredModel.generateContent(prompt)
        }
        val rawJson = response.text ?: throw IllegalStateException("Gemini returned an empty response.")
        val json = JSONObject(rawJson)
        val rawServiceId = json.optString("recommendedServiceId", availableServiceIds.firstOrNull().orEmpty())
        val validServiceId = if (rawServiceId in availableServiceIds) {
            rawServiceId
        } else {
            availableServiceIds.firstOrNull().orEmpty()
        }

        return GeneratedConceptBrief(
            logline = json.optString("logline"),
            visualDirection = json.optString("visualDirection"),
            audioMood = json.optString("audioMood"),
            recommendedServiceId = validServiceId,
            refinedDescription = json.optString("refinedDescription")
        )
    }
}
