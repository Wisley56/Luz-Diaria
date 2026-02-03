package br.com.wisley.luzdiaria.ui.common

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import br.com.wisley.luzdiaria.core.network.KtorClient
import br.com.wisley.luzdiaria.data.remote.BibleService
import br.com.wisley.luzdiaria.data.repository.BibleRepository
import kotlin.getValue

object DependencyProvider {

    // usar o lazy para que só ocupem memória quando usadas
    private val bibleService by lazy {
        BibleService(KtorClient.client)
    }

    val bibleRepository by lazy {
        BibleRepository(bibleService)
    }
}

// Essa classe ensina o Android a criar os ViewModels com o repositório dentro
class ManualFactory<T>(private val creator: () -> T) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return creator() as T
    }
}