package br.com.wisley.luzdiaria.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.wisley.luzdiaria.R
import br.com.wisley.luzdiaria.ui.theme.LuzDiariaTheme

@Composable
fun CardCentral(
    verse: String,
    author: String,
    iconId: Int,
    colorIcon: Color,
    modifier: Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.2f) // Efeito de vidro
        )
    ) {
        Column(
            modifier = modifier
                .padding(32.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(id = iconId), // Ícone de livro
                contentDescription = null,
                tint = colorIcon, // Cor dourada
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            SelectionContainer {
                Text(
                    text = verse,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = author,
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFFFFD700),
                fontStyle = FontStyle.Italic
            )

        }
    }
}

@Preview
@Composable
fun CardCentralPreview() {
    LuzDiariaTheme {
        CardCentral(
            verse = "\"O Senhor é o meu pastor; nada me faltará.\"",
            author = "Salmos 23:1",
            iconId = R.drawable.ic_menu_book,
            colorIcon = Color(0xFFFFD700),
            modifier = Modifier
        )
    }
}