package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MovieFilter
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.PortfolioCategory
import com.example.data.model.PortfolioItem
import com.example.data.repository.StudioStrings
import com.example.ui.components.CinematicOutlinedButton
import com.example.ui.components.CinematicPrimaryButton
import com.example.ui.components.GlassCard
import com.example.ui.components.PlaceholderBadge
import com.example.ui.components.PlaceholderReelPlayer
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonDeep
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.RoseGlow
import com.example.ui.theme.SoftSilver

@Composable
fun PortfolioScreen(
    language: AppLanguage,
    selectedCategory: PortfolioCategory,
    items: List<PortfolioItem>,
    onSelectCategory: (PortfolioCategory) -> Unit,
    onOpenDetail: (PortfolioItem) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBlack)
    ) {
        val useTwoColumns = maxWidth >= 680.dp

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 960.dp)
                        .padding(horizontal = 16.dp)
                ) {
                    SectionHeader(
                        kicker = StudioStrings.portfolioPageKicker.get(language),
                        title = StudioStrings.portfolioPageTitle.get(language),
                        subtitle = StudioStrings.portfolioPageSubtitle.get(language)
                    )
                }
            }

            // Category Filter Chips
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 960.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(PortfolioCategory.entries) { category ->
                        val isSelected = selectedCategory == category
                        FilterChip(
                            selected = isSelected,
                            onClick = { onSelectCategory(category) },
                            label = {
                                Text(
                                    text = category.label.get(language),
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = CharcoalSurface,
                                labelColor = SoftSilver,
                                selectedContainerColor = CrimsonRed,
                                selectedLabelColor = CrispWhite
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = isSelected,
                                borderColor = GlassBorder,
                                selectedBorderColor = CrimsonBright
                            ),
                            modifier = Modifier.testTag("portfolio_filter_${category.id}")
                        )
                    }
                }
            }

            if (items.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 600.dp)
                            .padding(horizontal = 16.dp, vertical = 24.dp)
                    ) {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Icon(
                                imageVector = Icons.Filled.MovieFilter,
                                contentDescription = null,
                                tint = CrimsonBright,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = StudioStrings.emptyPortfolioTitle.get(language),
                                style = MaterialTheme.typography.titleLarge,
                                color = CrispWhite
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = StudioStrings.emptyPortfolioBody.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = SoftSilver
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            CinematicOutlinedButton(
                                text = StudioStrings.resetFilter.get(language),
                                onClick = { onSelectCategory(PortfolioCategory.ALL) }
                            )
                        }
                    }
                }
            } else {
                val rows = if (useTwoColumns) items.chunked(2) else items.map { listOf(it) }
                items(rows, key = { row -> row.joinToString("_") { it.id } }) { rowItems ->
                    AnimatedContent(
                        targetState = rowItems,
                        label = "portfolioRow"
                    ) { targetRow ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 960.dp)
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            targetRow.forEach { project ->
                                PortfolioCard(
                                    item = project,
                                    language = language,
                                    onClick = { onOpenDetail(project) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (useTwoColumns && targetRow.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun PortfolioCard(
    item: PortfolioItem,
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(
        onClick = onClick,
        contentPadding = PaddingValues(0.dp),
        modifier = modifier.testTag("portfolio_card_${item.id}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(172.dp)
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.title.get(language),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                ObsidianBlack.copy(alpha = 0.15f),
                                ObsidianBlack.copy(alpha = 0.90f)
                            )
                        )
                    )
            )

            if (item.isSamplePlaceholder) {
                PlaceholderBadge(
                    text = StudioStrings.samplePlaceholderBadge.get(language),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                )
            }

            Surface(
                shape = RoundedCornerShape(999.dp),
                color = ObsidianBlack.copy(alpha = 0.78f),
                border = BorderStroke(1.dp, GlassBorder),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayCircleOutline,
                        contentDescription = null,
                        tint = RoseGlow,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = item.durationLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = CrispWhite
                    )
                }
            }

            Text(
                text = item.formatTag.get(language),
                style = MaterialTheme.typography.labelSmall,
                color = CrimsonBright,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(14.dp)
            )
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = item.category.label.get(language).uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = RoseGlow
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.title.get(language),
                style = MaterialTheme.typography.titleLarge,
                color = CrispWhite
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = item.shortDescription.get(language),
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSilver
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioDetailBottomSheet(
    item: PortfolioItem,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onRequestSimilar: (PortfolioItem) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = ObsidianSurface,
        contentColor = CrispWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = CrimsonDeep,
                    border = BorderStroke(1.dp, GlassBorder)
                ) {
                    Text(
                        text = item.category.label.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = CrimsonBright,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = StudioStrings.close.get(language),
                        tint = SoftSilver
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            PlaceholderReelPlayer(
                durationLabel = item.durationLabel,
                title = StudioStrings.previewPlaceholderTitle.get(language),
                hint = StudioStrings.previewPlaceholderHint.get(language),
                badgeText = StudioStrings.samplePlaceholderBadge.get(language)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = item.title.get(language),
                style = MaterialTheme.typography.headlineMedium,
                color = CrispWhite
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.formatTag.get(language),
                style = MaterialTheme.typography.labelLarge,
                color = RoseGlow
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = item.fullDescription.get(language),
                style = MaterialTheme.typography.bodyLarge,
                color = SoftSilver
            )

            if (item.clientField != null || item.productionCredits != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = CharcoalSurface,
                    border = BorderStroke(1.dp, GlassBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item.clientField?.let { client ->
                            Text(
                                text = "${StudioStrings.clientLabel.get(language)}: ${client.get(language)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = CrispWhite
                            )
                        }
                        item.productionCredits?.let { credits ->
                            Text(
                                text = "${StudioStrings.creditsLabel.get(language)}: ${credits.get(language)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = SoftSilver
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            CinematicPrimaryButton(
                text = StudioStrings.requestSimilarProject.get(language),
                onClick = { onRequestSimilar(item) },
                showArrow = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("portfolio_request_similar_btn")
            )
        }
    }
}
