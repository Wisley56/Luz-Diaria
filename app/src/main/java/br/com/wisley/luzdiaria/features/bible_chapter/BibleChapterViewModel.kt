package br.com.wisley.luzdiaria.features.bible_chapter

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.wisley.luzdiaria.ui.common.UiState
import br.com.wisley.luzdiaria.data.model.ChapterDto
import br.com.wisley.luzdiaria.data.repository.BibleRepository
import io.ktor.client.plugins.logging.Logging
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BibleChapterViewModel(private val repository: BibleRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<ChapterDto>>(UiState.Loading)
    val uiState: StateFlow<UiState<ChapterDto>> = _uiState.asStateFlow()

    fun loadChapter(chapterId: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val chapter = repository.getFullChapter(chapterId)
                _uiState.value = UiState.Success(chapter)
            } catch (e: Exception) {
                _uiState.value = UiState.Error("Não foi possível carregar o capítulo completo.")
                Log.d("ViewModelBC", "erro:" + e.message)
                Logging.toString()
            }
        }
    }
}