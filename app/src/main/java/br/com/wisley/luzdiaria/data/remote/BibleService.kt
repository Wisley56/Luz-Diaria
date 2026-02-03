package br.com.wisley.luzdiaria.data.remote

import br.com.wisley.luzdiaria.data.model.BibleResponse
import br.com.wisley.luzdiaria.data.model.ChapterDto
import br.com.wisley.luzdiaria.data.model.VerseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class BibleService (private val client: HttpClient) {

    // Busca um versículo específico
    suspend fun getVerse(bibleId: String, verseId: String): VerseDto {
        return client.get("$bibleId/verses/$verseId"){
            parameter("content-type", "text")
        }.body<BibleResponse<VerseDto>>().data
    }

    // Busca todos os versículos do capítulo específico
    suspend fun getVerses(bibleId: String, charpterId: String): List<VerseDto> {
        return client.get("$bibleId/chapters/$charpterId/verses").body<BibleResponse<List<VerseDto>>>().data
    }

    // Busca o capítulo completo
    suspend fun getChapter(bibleId: String, chapterId: String): ChapterDto {
        return client.get("$bibleId/chapters/$chapterId"){
            parameter("content-type", "text")
        }.body<BibleResponse<ChapterDto>>().data
    }

    // Busca todos os capítulos do livro específico
    suspend fun getChapters(bibleId: String, bookId: String): List<ChapterDto> {
        return client.get("$bibleId/books/$bookId/chapters").body<BibleResponse<List<ChapterDto>>>().data
    }
}