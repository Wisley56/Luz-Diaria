package br.com.wisley.luzdiaria.data.repository

import br.com.wisley.luzdiaria.BuildConfig
import br.com.wisley.luzdiaria.data.model.ChapterDto
import br.com.wisley.luzdiaria.data.model.VerseDto
import br.com.wisley.luzdiaria.data.remote.BibleService

class BibleRepository(private val service: BibleService) {

    private val bibleId = BuildConfig.BIBLE_ID
    private val books = listOf("MAT", "MRK", "LUK", "JHN", "ACT", "ROM", "1CO", "2CO", "GAL", "EPH", "PHP", "COL", "1TH", "2TH", "JAS", "1PE", "2PE", "1JN", "2JN", "3JN", "JUD", "REV")

    suspend fun getRandomVerse(): VerseDto {
        // Sorteia um livro da lista estática
        val randomBookId = books.random()

        // Busca capítulos desse livro e sorteia um
        val chapters = service.getChapters(bibleId, randomBookId)
        // Filtramos o capítulo 'intro' que algumas Bíblias possuem
        val randomChapterId = chapters.filter { it.number != "intro" }.random()

        // Busca versículos desse capítulo e sorteia um
        val verses = service.getVerses(bibleId, randomChapterId.id)
        val randomVerseId = verses.random().id

        // Busca o conteúdo final do versículo sorteado
        return service.getVerse(bibleId, randomVerseId)
    }

    suspend fun getFullChapter(chapterId: String): ChapterDto {
        return service.getChapter(bibleId, chapterId)
    }
}