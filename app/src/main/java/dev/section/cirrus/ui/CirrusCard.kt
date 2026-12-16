package dev.section.cirrus.ui

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.section.cirrus.ui.theme.LocalCardDensity
import dev.section.cirrus.ui.theme.padding
import dev.section.cirrus.ui.theme.sectionGap

@Composable
fun CirrusCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainer,
    cornerRadius: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(cornerRadius),
        colors = CardDefaults.cardColors(containerColor),
        content = content,
    )
}

@Composable
fun cardPadding(): Dp = LocalCardDensity.current.padding

@Composable
fun sectionGap(): Dp = LocalCardDensity.current.sectionGap
