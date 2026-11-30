package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Animation
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.ContactMail
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.MusicOff
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.outlined.ContactMail
import androidx.compose.material.icons.outlined.DesignServices
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.ServiceIconKey
import com.example.data.model.ZaxxDestination
import com.example.data.repository.StudioStrings
import com.example.ui.theme.CarbonGlass
import com.example.ui.theme.CarbonGlassTint
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonDeep
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.RoseGlow
import com.example.ui.theme.SoftSilver
import kotlinx.coroutines.delay

@Composable
fun ZaxxLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp
) {
    Image(
        painter = painterResource(id = R.drawable.img_zaxx_logo),
        contentDescription = "Zaxx Studio Logo",
        contentScale = ContentScale.Fit,
        modifier = modifier.size(size)
    )
}

@Composable
fun ZaxxTopBar(
    language: AppLanguage,
    isMusicEnabled: Boolean,
    onToggleMusic: () -> Unit,
    onToggleLanguage: () -> Unit,
    onStartProjectClick: () -> Unit,
    onLogoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = ObsidianBlack.copy(alpha = 0.94f),
        tonalElevation = 0.dp,
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 0.5.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(Color.Transparent, GlassBorder, Color.Transparent)
                ),
                shape = RoundedCornerShape(0.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .weight(1f, fill = false)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onLogoClick)
                    .padding(end = 6.dp, top = 4.dp, bottom = 4.dp)
                    .testTag("brand_logo_button")
            ) {
                ZaxxLogoMark(size = 36.dp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = StudioStrings.brandName.get(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = CrispWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Background music toggle pill
                Surface(
                    shape = CircleShape,
                    color = if (isMusicEnabled) CrimsonDeep else CharcoalSurface,
                    border = BorderStroke(1.dp, if (isMusicEnabled) CrimsonBright.copy(alpha = 0.55f) else GlassBorder),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(CircleShape)
                        .clickable(onClick = onToggleMusic)
                        .testTag("music_toggle_button")
                ) {
                    Box(
                        modifier = Modifier.padding(9.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isMusicEnabled) Icons.Filled.MusicNote else Icons.Filled.MusicOff,
                            contentDescription = if (isMusicEnabled) {
                                StudioStrings.musicOnDesc.get(language)
                            } else {
                                StudioStrings.musicOffDesc.get(language)
                            },
                            tint = if (isMusicEnabled) RoseGlow else MutedSlate,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = CharcoalSurface,
                    border = BorderStroke(1.dp, GlassBorder),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(999.dp))
                        .clickable(onClick = onToggleLanguage)
                        .testTag("language_toggle_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Language,
                            contentDescription = if (language == AppLanguage.EN) {
                                "Switch to Arabic"
                            } else {
                                "التبديل إلى الإنجليزية"
                            },
                            tint = CrimsonBright,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = if (language == AppLanguage.EN) "عربي" else "EN",
                            style = MaterialTheme.typography.labelMedium,
                            color = CrispWhite
                        )
                    }
                }

                Button(
                    onClick = onStartProjectClick,
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CrimsonRed,
                        contentColor = CrispWhite
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("top_start_project_button")
                ) {
                    Text(
                        text = StudioStrings.startAProject.get(language),
                        style = MaterialTheme.typography.labelMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun ZaxxBottomNavBar(
    currentDestination: ZaxxDestination,
    language: AppLanguage,
    onNavigate: (ZaxxDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        containerColor = ObsidianSurface.copy(alpha = 0.98f),
        contentColor = CrispWhite,
        windowInsets = WindowInsets.navigationBars,
        modifier = modifier
            .border(
                width = 0.5.dp,
                color = GlassBorder,
                shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp)
            )
    ) {
        navItems().forEach { item ->
            val selected = currentDestination == item.destination
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(item.destination) },
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label.get(language)
                    )
                },
                label = {
                    Text(
                        text = item.label.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = CrimsonBright,
                    selectedTextColor = CrispWhite,
                    indicatorColor = CrimsonDeep,
                    unselectedIconColor = MutedSlate,
                    unselectedTextColor = MutedSlate
                ),
                modifier = Modifier.testTag("nav_${item.destination.route}")
            )
        }
    }
}

@Composable
fun ZaxxNavRail(
    currentDestination: ZaxxDestination,
    language: AppLanguage,
    onNavigate: (ZaxxDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationRail(
        containerColor = ObsidianSurface,
        contentColor = CrispWhite,
        modifier = modifier.border(width = 0.5.dp, color = GlassBorder)
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        navItems().forEach { item ->
            val selected = currentDestination == item.destination
            NavigationRailItem(
                selected = selected,
                onClick = { onNavigate(item.destination) },
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label.get(language)
                    )
                },
                label = {
                    Text(
                        text = item.label.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1
                    )
                },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = CrimsonBright,
                    selectedTextColor = CrispWhite,
                    indicatorColor = CrimsonDeep,
                    unselectedIconColor = MutedSlate,
                    unselectedTextColor = MutedSlate
                ),
                modifier = Modifier.testTag("rail_${item.destination.route}")
            )
        }
    }
}

private data class NavItemSpec(
    val destination: ZaxxDestination,
    val label: com.example.data.model.LocalizedText,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private fun navItems(): List<NavItemSpec> = listOf(
    NavItemSpec(ZaxxDestination.HOME, StudioStrings.navHome, Icons.Filled.Home, Icons.Outlined.Home),
    NavItemSpec(ZaxxDestination.SERVICES, StudioStrings.navServices, Icons.Filled.DesignServices, Icons.Outlined.DesignServices),
    NavItemSpec(ZaxxDestination.PORTFOLIO, StudioStrings.navPortfolio, Icons.Filled.VideoLibrary, Icons.Outlined.VideoLibrary),
    NavItemSpec(ZaxxDestination.ABOUT, StudioStrings.navAbout, Icons.Filled.Info, Icons.Outlined.Info),
    NavItemSpec(ZaxxDestination.CONTACT, StudioStrings.navContact, Icons.Filled.ContactMail, Icons.Outlined.ContactMail)
)

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    highlightBorder: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val borderBrush = if (highlightBorder) {
        Brush.linearGradient(
            colors = listOf(CrimsonBright.copy(alpha = 0.72f), RoseGlow.copy(alpha = 0.35f))
        )
    } else {
        Brush.linearGradient(
            colors = listOf(GlassBorder, Color(0x149CA3AF))
        )
    }

    val surfaceModifier = modifier
        .clip(RoundedCornerShape(20.dp))
        .background(
            brush = Brush.verticalGradient(
                colors = listOf(CarbonGlass.copy(alpha = 0.76f), CarbonGlassTint)
            )
        )
        .border(width = 1.dp, brush = borderBrush, shape = RoundedCornerShape(20.dp))
        .let { base ->
            if (onClick != null) base.clickable(onClick = onClick) else base
        }

    Column(
        modifier = surfaceModifier.padding(contentPadding),
        content = content
    )
}

@Composable
fun SectionHeader(
    kicker: String,
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(width = 18.dp, height = 2.dp)
                    .background(CrimsonBright, RoundedCornerShape(2.dp))
            )
            Text(
                text = kicker,
                style = MaterialTheme.typography.labelSmall,
                color = CrimsonBright
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = CrispWhite
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSilver
            )
        }
    }
}

@Composable
fun CinematicPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showArrow: Boolean = false,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = CrimsonRed,
            contentColor = CrispWhite,
            disabledContainerColor = CrimsonDeep.copy(alpha = 0.5f),
            disabledContentColor = MutedSlate
        ),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        modifier = modifier.minimumInteractiveComponentSize()
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge
        )
        if (showArrow) {
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun CinematicOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, GlassBorder),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = CharcoalSurface.copy(alpha = 0.65f),
            contentColor = CrispWhite
        ),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        modifier = modifier.minimumInteractiveComponentSize()
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun PlaceholderBadge(
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = ObsidianBlack.copy(alpha = 0.80f),
        border = BorderStroke(1.dp, RoseGlow.copy(alpha = 0.58f)),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = RoseGlow,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun PlaceholderReelPlayer(
    durationLabel: String,
    title: String,
    hint: String,
    badgeText: String,
    modifier: Modifier = Modifier
) {
    var isPlaying by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0.28f) }

    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            delay(100)
            progress = if (progress >= 1f) 0f else progress + 0.015f
        }
    }

    val buttonColor by animateColorAsState(
        targetValue = if (isPlaying) RoseGlow else CrimsonRed,
        animationSpec = tween(220),
        label = "reelButton"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.radialGradient(
                    colors = listOf(CrimsonDeep, ObsidianBlack)
                )
            )
            .border(1.dp, GlassBorder, RoundedCornerShape(16.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawLine(
                color = CrimsonBright.copy(alpha = 0.16f),
                start = Offset(0f, size.height * 0.5f),
                end = Offset(size.width, size.height * 0.5f),
                strokeWidth = 1f
            )
            drawLine(
                color = CrimsonBright.copy(alpha = 0.16f),
                start = Offset(size.width * 0.5f, 0f),
                end = Offset(size.width * 0.5f, size.height),
                strokeWidth = 1f
            )
        }

        PlaceholderBadge(
            text = badgeText,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp)
        )

        Surface(
            shape = RoundedCornerShape(8.dp),
            color = ObsidianBlack.copy(alpha = 0.72f),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp)
        ) {
            Text(
                text = durationLabel,
                style = MaterialTheme.typography.labelSmall,
                color = CrispWhite,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = CircleShape,
                color = buttonColor,
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .clickable { isPlaying = !isPlaying }
                    .testTag("portfolio_preview_play_button")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = title,
                        tint = CrispWhite,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = CrispWhite
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Text(
                text = hint,
                style = MaterialTheme.typography.bodySmall,
                color = SoftSilver,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(CrispWhite.copy(alpha = 0.16f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress)
                        .height(4.dp)
                        .background(
                            Brush.horizontalGradient(listOf(CrimsonRed, RoseGlow))
                        )
                )
            }
        }
    }
}

fun serviceIconFor(key: ServiceIconKey): ImageVector = when (key) {
    ServiceIconKey.VIDEO_EDITING -> Icons.Filled.Movie
    ServiceIconKey.MOTION_GRAPHICS -> Icons.Filled.Animation
    ServiceIconKey.CINEMATIC_PRODUCTION -> Icons.Filled.Videocam
    ServiceIconKey.AI_CREATION -> Icons.Filled.AutoAwesome
    ServiceIconKey.COMMERCIAL_ADS -> Icons.Filled.Campaign
    ServiceIconKey.GRAPHIC_DESIGN -> Icons.Filled.DesignServices
    ServiceIconKey.SOCIAL_MEDIA -> Icons.Filled.Share
    ServiceIconKey.WEB_EXPERIENCE -> Icons.Filled.Public
    ServiceIconKey.CREATIVE_CONSULTING -> Icons.Filled.Lightbulb
}
