package br.com.wisley.luzdiaria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.wisley.luzdiaria.features.bible_chapter.BibleChapterScreen
import br.com.wisley.luzdiaria.features.daylight.DaylightScreen
import br.com.wisley.luzdiaria.ui.theme.LuzDiariaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LuzDiariaTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "daylight"
                ) {
                    // Rota da Tela Principal
                    composable("daylight") {
                        DaylightScreen(
                            onNavigateToChapter = { chapterId ->
                                // Navega para a próxima tela passando o ID do capítulo
                                navController.navigate("chapter/$chapterId")
                            }
                        )
                    }

                    composable("chapter/{chapterId}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("chapterId") ?: ""

                        BibleChapterScreen(
                            chapterId = id,
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}