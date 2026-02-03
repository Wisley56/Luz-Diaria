package br.com.wisley.luzdiaria.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.wisley.luzdiaria.ui.theme.LuzDiariaTheme

@Composable
fun VerseItem(verse: Verse) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "${verse.number} ",
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(top = 4.dp)
        )

        Text(
            text = verse.text,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Justify
        )
    }
}

@Preview(showBackground = true)
@Composable
fun VerseItemPreview() {
    val verse = Verse(1, "O Senhor é o meu pastor; nada me faltará.")

    LuzDiariaTheme {
        VerseItem(verse = verse)
    }
}

// Modelo simples para representar um versículo (depois virá da API)
data class Verse(val number: Int, val text: String)
