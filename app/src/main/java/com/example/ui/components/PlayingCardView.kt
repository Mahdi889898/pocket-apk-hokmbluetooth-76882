package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.game.Card
import com.example.game.Rank
import com.example.game.Suit
import com.example.ui.theme.BrassGold
import com.example.ui.theme.BrassGoldBright
import com.example.ui.theme.CrimsonSuit
import com.example.ui.theme.IvoryCard
import com.example.ui.theme.IvoryText
import com.example.ui.theme.JadeSuccess
import com.example.ui.theme.ObsidianSuit
import com.example.ui.theme.TableTheme
import com.example.ui.theme.WarmMutedText

private val WarmPortraitIvory = Color(0xFFFDF9E7)

@Composable
fun FeltTableBackground(
    tableTheme: TableTheme = TableTheme.ROYAL_EMERALD,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(tableTheme.deepColor)
            .drawWithCache {
                val center = Offset(size.width / 2f, size.height * 0.45f)
                val radius = maxOf(size.width, size.height) * 0.78f
                val feltBrush = Brush.radialGradient(
                    colors = listOf(
                        tableTheme.centerColor,
                        tableTheme.midColor,
                        tableTheme.deepColor
                    ),
                    center = center,
                    radius = radius
                )
                val glowCenter = Offset(size.width / 2f, size.height * 0.40f)
                val glowRadius = size.width * 0.58f
                val glowBrush = Brush.radialGradient(
                    colors = listOf(
                        tableTheme.accentBright.copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = glowCenter,
                    radius = glowRadius
                )
                val railStroke = Stroke(width = 10.dp.toPx())
                val outerBorderStroke = Stroke(width = 1.6.dp.toPx())
                val innerBorderStroke = Stroke(width = 0.8.dp.toPx())
                val corner24 = CornerRadius(24.dp.toPx(), 24.dp.toPx())
                val corner20 = CornerRadius(20.dp.toPx(), 20.dp.toPx())
                val outerInset = 10.dp.toPx()
                val innerInset = 15.dp.toPx()
                val medRadius = minOf(size.width, size.height) * 0.20f
                val sqSize = medRadius * 1.16f

                onDrawBehind {
                    drawRect(brush = feltBrush)
                    drawCircle(brush = glowBrush, radius = glowRadius, center = glowCenter)

                    // Outer carved wood rim
                    drawRoundRect(
                        color = tableTheme.railColor.copy(alpha = 0.92f),
                        topLeft = Offset.Zero,
                        size = size,
                        cornerRadius = corner24,
                        style = railStroke
                    )

                    // Double brass filigree inlay border
                    drawRoundRect(
                        color = tableTheme.accentColor.copy(alpha = 0.48f),
                        topLeft = Offset(outerInset, outerInset),
                        size = Size(size.width - outerInset * 2, size.height - outerInset * 2),
                        cornerRadius = corner24,
                        style = outerBorderStroke
                    )
                    drawRoundRect(
                        color = tableTheme.accentColor.copy(alpha = 0.18f),
                        topLeft = Offset(innerInset, innerInset),
                        size = Size(size.width - innerInset * 2, size.height - innerInset * 2),
                        cornerRadius = corner20,
                        style = innerBorderStroke
                    )

                    // Subtle Persian 8-point Shamseh medallion
                    drawCircle(
                        color = tableTheme.accentColor.copy(alpha = 0.14f),
                        radius = medRadius,
                        center = center,
                        style = outerBorderStroke
                    )
                    rotate(degrees = 0f, pivot = center) {
                        drawRect(
                            color = tableTheme.accentColor.copy(alpha = 0.10f),
                            topLeft = Offset(center.x - sqSize / 2f, center.y - sqSize / 2f),
                            size = Size(sqSize, sqSize),
                            style = innerBorderStroke
                        )
                    }
                    rotate(degrees = 45f, pivot = center) {
                        drawRect(
                            color = tableTheme.accentColor.copy(alpha = 0.10f),
                            topLeft = Offset(center.x - sqSize / 2f, center.y - sqSize / 2f),
                            size = Size(sqSize, sqSize),
                            style = innerBorderStroke
                        )
                    }
                }
            }
    ) {
        content()
    }
}

@Composable
fun PlayingCardFront(
    card: Card,
    modifier: Modifier = Modifier,
    width: Dp = 64.dp,
    height: Dp = 94.dp,
    isTrump: Boolean = false,
    isLegal: Boolean = true,
    isSelected: Boolean = false,
    isWinningCard: Boolean = false,
    accentColor: Color = BrassGold,
    onClick: (() -> Unit)? = null
) {
    val borderColor = when {
        isWinningCard -> JadeSuccess
        isSelected -> BrassGoldBright
        isTrump -> accentColor
        else -> Color(0xFFD0C5B0)
    }
    val suitColor = if (card.suit.isRed) CrimsonSuit else ObsidianSuit
    val contentAlpha = if (isLegal) 1f else 0.52f
    val cardDescription = "${card.rank.persianName} ${card.suit.persianName}"
    val isCourt = card.rank == Rank.KING || card.rank == Rank.QUEEN || card.rank == Rank.JACK
    val isCompact = width < 60.dp

    Surface(
        modifier = modifier
            .size(width = width, height = height)
            .clip(RoundedCornerShape(10.dp))
            .then(
                if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
            )
            .semantics { contentDescription = cardDescription }
            .testTag("card_${card.id}"),
        shape = RoundedCornerShape(10.dp),
        color = if (isCourt) WarmPortraitIvory else IvoryCard,
        shadowElevation = when {
            isWinningCard -> 8.dp
            isSelected -> 6.dp
            else -> 2.dp
        },
        border = BorderStroke(
            width = when {
                isWinningCard || isSelected -> 2.2.dp
                isTrump -> 1.6.dp
                else -> 1.dp
            },
            color = borderColor
        )
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(contentAlpha)
            ) {
                // Center Card Artwork (strictly inset so it NEVER overlaps corner indices!)
                if (isCourt) {
                    val drawableRes = when (card.rank) {
                        Rank.KING -> R.drawable.img_court_king
                        Rank.QUEEN -> R.drawable.img_court_queen
                        Rank.JACK -> R.drawable.img_court_jack
                        else -> R.drawable.img_court_king
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(
                                start = if (isCompact) 14.dp else 17.dp,
                                end = 4.dp,
                                top = if (isCompact) 10.dp else 12.dp,
                                bottom = if (isCompact) 6.dp else 8.dp
                            )
                            .clip(RoundedCornerShape(6.dp))
                            .border(
                                width = 0.8.dp,
                                color = if (isTrump) accentColor.copy(alpha = 0.85f)
                                else suitColor.copy(alpha = 0.28f),
                                shape = RoundedCornerShape(6.dp)
                            )
                            .background(WarmPortraitIvory)
                    ) {
                        Image(
                            painter = painterResource(id = drawableRes),
                            contentDescription = cardDescription,
                            contentScale = ContentScale.Fit,
                            alignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                } else if (card.rank == Rank.ACE) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = 10.dp, end = 6.dp, top = 10.dp, bottom = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(if (isCompact) 34.dp else 44.dp)
                                .clip(CircleShape)
                                .background(accentColor.copy(alpha = 0.14f))
                                .border(1.dp, accentColor.copy(alpha = 0.45f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = card.suit.symbol,
                                color = suitColor,
                                fontSize = if (isCompact) 22.sp else 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                } else {
                    // Clean, uncluttered center emblem for 2..10
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(start = 8.dp, top = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = card.suit.symbol,
                            color = suitColor,
                            fontSize = if (isCompact) 22.sp else 27.sp,
                            lineHeight = if (isCompact) 22.sp else 27.sp
                        )
                    }
                }

                // Crisp Top-Left Corner Index (always cleanly visible in fanned hand)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(start = 3.dp, top = 3.dp)
                ) {
                    Text(
                        text = card.rank.symbol,
                        color = suitColor,
                        fontSize = if (isCompact) 11.sp else 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = 12.sp
                    )
                    Text(
                        text = card.suit.symbol,
                        color = suitColor,
                        fontSize = if (isCompact) 10.sp else 12.sp,
                        lineHeight = 11.sp
                    )
                }

                // Trump Gold Star Badge
                if (isTrump) {
                    Text(
                        text = "★",
                        color = accentColor,
                        fontSize = 10.sp,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(end = 3.dp, top = 2.dp)
                    )
                }

                // Bottom-Right Mini Index (only on non-court cards so portrait stays clean)
                if (!isCourt) {
                    Text(
                        text = card.rank.symbol,
                        color = suitColor.copy(alpha = 0.72f),
                        fontSize = if (isCompact) 9.sp else 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(end = 4.dp, bottom = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun PlayingCardBack(
    modifier: Modifier = Modifier,
    width: Dp = 20.dp,
    height: Dp = 28.dp,
    cardBackColor: Color = Color(0xFF0A2B22),
    accentColor: Color = BrassGold
) {
    Box(
        modifier = modifier
            .size(width = width, height = height)
            .clip(RoundedCornerShape(4.dp))
            .background(cardBackColor)
            .border(1.dp, accentColor.copy(alpha = 0.85f), RoundedCornerShape(4.dp)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(width = width * 0.48f, height = height * 0.48f)
                .border(0.8.dp, accentColor.copy(alpha = 0.6f), RoundedCornerShape(2.dp))
        )
    }
}

@Composable
fun SuitChipBadge(
    suit: Suit,
    modifier: Modifier = Modifier,
    accentColor: Color = BrassGold
) {
    val suitColor = if (suit.isRed) CrimsonSuit else ObsidianSuit
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = IvoryCard,
        border = BorderStroke(1.6.dp, accentColor),
        shadowElevation = 2.dp
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
        ) {
            Text(
                text = suit.symbol,
                color = suitColor,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "حکم: ${suit.persianName}",
                color = ObsidianSuit,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TableThemePickerRow(
    selectedTheme: TableTheme,
    onSelectTheme: (TableTheme) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(TableTheme.entries) { theme ->
            val isSelected = theme == selectedTheme
            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelectTheme(theme) }
                    .testTag("table_theme_${theme.id}"),
                shape = RoundedCornerShape(16.dp),
                color = theme.midColor.copy(alpha = 0.92f),
                border = BorderStroke(
                    width = if (isSelected) 2.2.dp else 1.dp,
                    color = if (isSelected) theme.accentBright else theme.accentColor.copy(alpha = 0.35f)
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(theme.centerColor, theme.deepColor)
                                )
                            )
                            .border(1.5.dp, theme.accentBright, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "انتخاب‌شده",
                                tint = theme.accentBright,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = theme.persianTitle,
                            style = MaterialTheme.typography.labelLarge,
                            color = IvoryText,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = theme.subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = WarmMutedText
                        )
                    }
                }
            }
        }
    }
}
