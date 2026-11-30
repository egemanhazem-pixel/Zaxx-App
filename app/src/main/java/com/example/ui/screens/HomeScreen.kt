package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.PortfolioItem
import com.example.data.model.ServiceItem
import com.example.data.repository.StudioStrings
import com.example.ui.components.CinematicOutlinedButton
import com.example.ui.components.CinematicPrimaryButton
import com.example.ui.components.GlassCard
import com.example.ui.components.PlaceholderBadge
import com.example.ui.components.SectionHeader
import com.example.ui.components.ZaxxLogoMark
import com.example.ui.components.serviceIconFor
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
fun HomeScreen(
    language: AppLanguage,
    featuredServices: List<ServiceItem>,
    featuredPortfolio: List<PortfolioItem>,
    onExploreServices: () -> Unit,
    onStartProject: () -> Unit,
    onOpenAiDirector: () -> Unit,
    onExplorePortfolio: () -> Unit,
    onExploreAbout: () -> Unit,
    onServiceClick: (ServiceItem) -> Unit,
    onPortfolioClick: (PortfolioItem) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentPadding = PaddingValues(bottom = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Cinematic Hero Section
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .clip(RoundedCornerShape(26.dp))
                        .border(1.dp, GlassBorder, RoundedCornerShape(26.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_cinema),
                        contentDescription = StudioStrings.heroHeadline.get(language),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .matchParentSize()
                    )

                    // Atmospheric dark navy + obsidian gradient overlay for crisp legibility
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        ObsidianBlack.copy(alpha = 0.72f),
                                        ObsidianSurface.copy(alpha = 0.84f),
                                        ObsidianBlack.copy(alpha = 0.96f)
                                    )
                                )
                            )
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp, vertical = 28.dp)
                    ) {
                        // Zaxx Studio official logo + badge
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            ZaxxLogoMark(size = 56.dp)
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = CrimsonDeep.copy(alpha = 0.88f),
                                border = BorderStroke(1.dp, CrimsonBright.copy(alpha = 0.50f))
                            ) {
                                Text(
                                    text = StudioStrings.heroBadge.get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = RoseGlow,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Text(
                            text = StudioStrings.brandTagline.get(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = CrimsonBright
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = StudioStrings.heroHeadline.get(language),
                            style = MaterialTheme.typography.displayLarge,
                            color = CrispWhite
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = StudioStrings.heroSubtitle.get(language),
                            style = MaterialTheme.typography.bodyLarge,
                            color = SoftSilver
                        )

                        Spacer(modifier = Modifier.height(22.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CinematicPrimaryButton(
                                text = StudioStrings.primaryCta.get(language),
                                onClick = onExploreServices,
                                showArrow = true,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("hero_explore_services_btn")
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        CinematicOutlinedButton(
                            text = StudioStrings.secondaryCta.get(language),
                            onClick = onStartProject,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("hero_start_project_btn")
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Surface(
                            onClick = onOpenAiDirector,
                            shape = RoundedCornerShape(14.dp),
                            color = CrimsonDeep.copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, CrimsonBright.copy(alpha = 0.50f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("hero_ai_director_btn")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = RoseGlow,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = StudioStrings.aiOpenFromHome.get(language),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CrispWhite
                                )
                            }
                        }
                    }
                }
            }
        }

        // 2. Featured Services Section
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .padding(top = 20.dp)
            ) {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeader(
                        kicker = StudioStrings.featuredServicesKicker.get(language),
                        title = StudioStrings.featuredServicesTitle.get(language),
                        subtitle = StudioStrings.featuredServicesSubtitle.get(language)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(featuredServices, key = { it.id }) { service ->
                        GlassCard(
                            onClick = { onServiceClick(service) },
                            highlightBorder = true,
                            contentPadding = PaddingValues(16.dp),
                            modifier = Modifier
                                .width(276.dp)
                                .testTag("home_featured_service_${service.id}")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = CrimsonDeep,
                                    border = BorderStroke(1.dp, GlassBorder)
                                ) {
                                    Icon(
                                        imageVector = serviceIconFor(service.iconKey),
                                        contentDescription = null,
                                        tint = CrimsonBright,
                                        modifier = Modifier
                                            .padding(8.dp)
                                            .size(20.dp)
                                    )
                                }
                                Text(
                                    text = service.number,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = CrimsonBright
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = service.title.get(language),
                                style = MaterialTheme.typography.titleLarge,
                                color = CrispWhite,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = service.shortDescription.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = SoftSilver,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = StudioStrings.learnMore.get(language),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = RoseGlow
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = RoseGlow,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = onExploreServices,
                        modifier = Modifier.testTag("home_view_all_services_btn")
                    ) {
                        Text(
                            text = StudioStrings.viewAllServices.get(language),
                            color = CrimsonBright,
                            style = MaterialTheme.typography.labelLarge
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = CrimsonBright,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        // 3. Selected Portfolio Concepts (Clearly labeled sample placeholders)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                SectionHeader(
                    kicker = StudioStrings.selectedWorkKicker.get(language),
                    title = StudioStrings.selectedWorkTitle.get(language),
                    subtitle = StudioStrings.selectedWorkSubtitle.get(language)
                )

                Spacer(modifier = Modifier.height(14.dp))

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    featuredPortfolio.forEach { item ->
                        GlassCard(
                            onClick = { onPortfolioClick(item) },
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("home_portfolio_card_${item.id}")
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(155.dp)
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
                                                    Color.Transparent,
                                                    ObsidianBlack.copy(alpha = 0.85f)
                                                )
                                            )
                                        )
                                )
                                PlaceholderBadge(
                                    text = StudioStrings.samplePlaceholderBadge.get(language),
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(12.dp)
                                )
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = ObsidianBlack.copy(alpha = 0.72f),
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(12.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.PlayCircleOutline,
                                            contentDescription = null,
                                            tint = CrimsonBright,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = item.durationLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = CrispWhite
                                        )
                                    }
                                }
                            }

                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = item.category.label.get(language).uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CrimsonBright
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
                }

                Spacer(modifier = Modifier.height(12.dp))

                CinematicOutlinedButton(
                    text = StudioStrings.explorePortfolio.get(language),
                    onClick = onExplorePortfolio,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_explore_portfolio_btn")
                )
            }
        }

        // 4. Short Introduction to Zaxx Studio
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(20.dp)
                ) {
                    Text(
                        text = StudioStrings.studioIntroKicker.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = RoseGlow
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = StudioStrings.studioIntroTitle.get(language),
                        style = MaterialTheme.typography.headlineMedium,
                        color = CrispWhite
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = StudioStrings.studioIntroBody.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftSilver
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    CinematicOutlinedButton(
                        text = StudioStrings.discoverStudioAndProcess.get(language),
                        onClick = onExploreAbout,
                        modifier = Modifier.testTag("home_about_process_btn")
                    )
                }
            }
        }

        // 5. Final Contact CTA
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(CrimsonDeep, CharcoalSurface, ObsidianBlack)
                            )
                        )
                        .border(1.dp, CrimsonRed.copy(alpha = 0.50f), RoundedCornerShape(22.dp))
                        .padding(22.dp)
                ) {
                    Column {
                        Text(
                            text = StudioStrings.finalCtaKicker.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = RoseGlow
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = StudioStrings.finalCtaTitle.get(language),
                            style = MaterialTheme.typography.headlineMedium,
                            color = CrispWhite
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = StudioStrings.finalCtaBody.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftSilver
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        CinematicPrimaryButton(
                            text = StudioStrings.secondaryCta.get(language),
                            onClick = onStartProject,
                            showArrow = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("home_final_cta_btn")
                        )
                    }
                }
            }
        }
    }
}
