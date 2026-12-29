package com.haooz.chedule.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import com.haooz.nexioui.card.CardColors
import com.haooz.nexioui.card.CardDefaults

/**
 * Hardware-accelerated drop-in replacement for [com.haooz.nexioui.card.Card].
 * Uses [RoundedCornerShape] instead of `continuousSurface` to avoid CPU SW Path Mask churn
 * on frequently opened menu screens.
 */
@Composable
fun HardwareCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = CardDefaults.CornerRadius,
    insideMargin: PaddingValues = CardDefaults.InsideMargin,
    colors: CardColors = CardDefaults.defaultColors(),
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = remember(cornerRadius) { RoundedCornerShape(cornerRadius) }
    CompositionLocalProvider(LocalContentColor provides colors.contentColor) {
        Column(
            modifier = modifier
                .semantics(mergeDescendants = false) { isTraversalGroup = true }
                .clip(shape)
                .background(if (colors.color == Color.Unspecified) Color.Transparent else colors.color, shape)
                .padding(insideMargin),
            content = content,
        )
    }
}
