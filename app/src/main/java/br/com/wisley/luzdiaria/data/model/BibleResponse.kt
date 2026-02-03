package br.com.wisley.luzdiaria.data.model

import kotlinx.serialization.Serializable

// Wrapper padrão da API.Bible
@Serializable
data class BibleResponse<T>(
    val data: T
)

@Serializable
data class VerseDto(
    val id: String,
    val orgId: String,
    val bookId: String,
    val chapterId: String,
    val bibleId: String,
    val reference: String,
    val content: String? = null
)

@Serializable
data class ChapterDto(
    val id: String,
    val bibleId: String,
    val number: String,
    val bookId: String,
    val reference: String,
    val content: String? = null
)