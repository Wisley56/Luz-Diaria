package br.com.wisley.luzdiaria.features.daylight

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.wisley.luzdiaria.ui.common.UiState
import br.com.wisley.luzdiaria.data.model.VerseDto
import br.com.wisley.luzdiaria.data.repository.BibleRepository
import io.ktor.client.plugins.logging.Logging
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DaylightViewModel(private val repository: BibleRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<VerseDto>>(UiState.Loading)
    val uiState: StateFlow<UiState<VerseDto>> = _uiState.asStateFlow()

    init {
        fetchRandomVerse()
    }

    fun fetchRandomVerse() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val verse = repository.getRandomVerse()
                _uiState.value = UiState.Success(verse)
            } catch (e: Exception) {
                _uiState.value = UiState.Error("Erro ao buscar luz diária. Verifique sua conexão.")
                Logging.toString()
                Log.d("ViewModelDL", "erro:" + e.message)
            }
        }
    }
}