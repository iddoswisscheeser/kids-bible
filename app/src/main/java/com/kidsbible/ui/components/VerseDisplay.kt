package com.kidsbible.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kidsbible.data.database.entities.Verse
import com.kidsbible.util.Constants

@Composable
fun VerseDisplay(
    verse: Verse,
    fontSize: String,
    modifier: Modifier = Modifier
) {
    val textSize = when (fontSize) {
        Constants.FONT_SIZE_SMALL -> 14.sp
        Constants.FONT_SIZE_LARGE -> 22.sp
        else -> 18.sp
    }
    
    val verseNumberSize = textSize * 0.7f
    
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(
                    fontSize = verseNumberSize,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )) {
                    append("${verse.verse} ")
                }
                append(verse.text_en)
            },
            fontSize = textSize,
            lineHeight = textSize * 1.5f,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(
                    fontSize = verseNumberSize,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )) {
                    append("${verse.verse} ")
                }
                append(verse.text_ko)
            },
            fontSize = textSize,
            lineHeight = textSize * 1.5f,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
