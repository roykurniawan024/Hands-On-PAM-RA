package com.itera.pam.p10.asisten

import kotlinx.serialization.Serializable

@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val required: List<String>? = null,
    val enum: List<String>? = null,
    val description: String? = null
)

@Serializable
data class SaranLaporan(
    val kategori: String,
    val urgensi: String,
    val gedung: String,
    val alasan: String
)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to Skema(
            type = "STRING",
            enum = listOf("Listrik", "Air", "AC", "Jaringan", "Kebersihan", "Lainnya")
        ),
        "urgensi" to Skema(
            type = "STRING",
            enum = listOf("Rendah", "Sedang", "Tinggi")
        ),
        "gedung" to Skema(
            type = "STRING",
            enum = listOf(
                "Gedung A", "Gedung B", "Gedung C", "Gedung D",
                "Gedung E", "Gedung F", "GKU 1", "GKU 2", "Labtek OZT", "Lainnya"
            )
        ),
        "alasan" to Skema(type = "STRING")
    ),
    required = listOf("kategori", "urgensi", "gedung", "alasan")
)

@Serializable
data class GeminiPartDto(val text: String)

@Serializable
data class GeminiContentDto(val parts: List<GeminiPartDto>)

@Serializable
data class GenerationConfigDto(
    val responseMimeType: String = "application/json",
    val responseSchema: Skema
)

@Serializable
data class GeminiStructuredRequest(
    val contents: List<GeminiContentDto>,
    val generationConfig: GenerationConfigDto
)

@Serializable
data class GeminiCandidateDto(val content: GeminiContentDto? = null)

@Serializable
data class GeminiStructuredResponse(val candidates: List<GeminiCandidateDto>? = null)