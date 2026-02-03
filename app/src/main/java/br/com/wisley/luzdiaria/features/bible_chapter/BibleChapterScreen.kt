package br.com.wisley.luzdiaria.features.bible_chapter

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.wisley.luzdiaria.ui.common.DependencyProvider
import br.com.wisley.luzdiaria.ui.common.ManualFactory
import br.com.wisley.luzdiaria.ui.common.UiState
import br.com.wisley.luzdiaria.ui.theme.BibleInkColor
import br.com.wisley.luzdiaria.ui.theme.BiblePaperColor
import br.com.wisley.luzdiaria.ui.theme.LuzDiariaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibleChapterScreen(
    chapterId: String,
    viewModel: BibleChapterViewModel = viewModel(
        factory = ManualFactory { BibleChapterViewModel(DependencyProvider.bibleRepository) }
    ),
    onBackClick: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(chapterId) {
        viewModel.loadChapter(chapterId)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BiblePaperColor
    ) {
        when (val currentState = state) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = BibleInkColor)
                }
            }
            is UiState.Success -> {
                val chapter = currentState.data

                ChapterContent(
                    title = chapter.reference,
                    content = chapter.content!!,
                    onBackClick = onBackClick
                )
            }
            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = currentState.message, color = Color.Red)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterContent(
    title: String,
    content: String,
    onBackClick: () -> Unit
) {
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = BibleInkColor
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                textAlign = TextAlign.Center,
                color = BibleInkColor
            )
            Text(
                text = formatBibleText(content),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Justify,
                color = BibleInkColor
            )

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun formatBibleText(content: String): AnnotatedString {
    return buildAnnotatedString {
        val cleanContent = content
            .replace("[EUP]", "")
            .replace("[MTY]", "")
            .trim()

        append(cleanContent)

        // Regex para encontrar padrões como [1], [10]
        val regex = Regex("\\[(\\d+)\\]")
        val matches = regex.findAll(cleanContent)

        for (match in matches) {
            // Aplica estilo apenas no número dentro dos colchetes
            addStyle(
                style = SpanStyle(
                    fontWeight = FontWeight.Bold,
                    color = BibleInkColor,
                    fontSize = 14.sp
                ),
                start = match.range.first,
                end = match.range.last + 1
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BibleChapterScreenPreview() {
    LuzDiariaTheme {
        BibleChapterScreen(
            chapterId = "MAT.1",
            onBackClick = { }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ChapterContentPreview() {
    LuzDiariaTheme {
        ChapterContent(
            title = "Mateus 1",
            content = "[1] Livro da geração de Jesus Cristo... [2] Abraão gerou a Isaque...",
            onBackClick = { }
        )
    }
}