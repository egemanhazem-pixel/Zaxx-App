package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AboutPillar
import com.example.data.model.AppLanguage
import com.example.data.model.ProcessStep
import com.example.data.repository.StudioStrings
import com.example.ui.components.CinematicPrimaryButton
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.RoseGlow
import com.example.ui.theme.SoftSilver

@Composable
fun AboutScreen(
    language: AppLanguage,
    aboutPillars: List<AboutPillar>,
    processSteps: List<ProcessStep>,
    activeProcessStep: Int,
    onSelectProcessStep: (Int) -> Unit,
    onStartProject: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                SectionHeader(
                    kicker = StudioStrings.aboutPageKicker.get(language),
                    title = StudioStrings.aboutPageTitle.get(language),
                    subtitle = StudioStrings.brandTagline.get(language)
                )
            }
        }

        // Studio Philosophy Pillars
        items(aboutPillars, key = { it.id }) { pillar ->
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                Text(
                    text = pillar.title.get(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = CrimsonBright
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = pillar.body.get(language),
                    style = MaterialTheme.typography.bodyLarge,
                    color = SoftSilver
                )
            }
        }

        // Creativity + Technology + Cinematic Storytelling Synthesis Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .border(1.dp, GlassBorder, RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_production_set),
                    contentDescription = StudioStrings.aboutSynthesisTitle.get(language),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    ObsidianBlack.copy(alpha = 0.78f),
                                    ObsidianBlack.copy(alpha = 0.94f)
                                )
                            )
                        )
                )
                Column(modifier = Modifier.padding(22.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = RoseGlow,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = StudioStrings.studioDescriptor.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = RoseGlow
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = StudioStrings.aboutSynthesisTitle.get(language),
                        style = MaterialTheme.typography.headlineMedium,
                        color = CrispWhite
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = StudioStrings.aboutSynthesisBody.get(language),
                        style = MaterialTheme.typography.bodyLarge,
                        color = SoftSilver
                    )
                }
            }
        }

        // Our 6-Step Interactive Process Header
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                SectionHeader(
                    kicker = StudioStrings.processKicker.get(language),
                    title = StudioStrings.processTitle.get(language),
                    subtitle = StudioStrings.processSubtitle.get(language)
                )
            }
        }

        // Interactive 6-Step Process Timeline
        items(processSteps, key = { it.stepNumber }) { step ->
            val isExpanded = step.stepNumber == activeProcessStep
            val badgeBg by animateColorAsState(
                targetValue = if (isExpanded) CrimsonRed else CharcoalSurface,
                label = "stepBadgeColor"
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                GlassCard(
                    highlightBorder = isExpanded,
                    onClick = { onSelectProcessStep(step.stepNumber) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("process_step_${step.stepNumber}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = badgeBg,
                            border = BorderStroke(1.dp, if (isExpanded) RoseGlow else GlassBorder),
                            modifier = Modifier.size(42.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = step.code,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CrispWhite
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = step.title.get(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = CrispWhite
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = step.summary.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = SoftSilver
                            )
                        }

                        Icon(
                            imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = null,
                            tint = if (isExpanded) RoseGlow else SoftSilver
                        )
                    }

                    AnimatedVisibility(
                        visible = isExpanded,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically()
                    ) {
                        Column(modifier = Modifier.padding(top = 14.dp)) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(GlassBorder)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = step.details.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = CrispWhite
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = StudioStrings.stageDeliverables.get(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = CrimsonBright
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                step.deliverables.forEach { deliverable ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = null,
                                            tint = RoseGlow,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = deliverable.get(language),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = SoftSilver
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .padding(top = 6.dp, bottom = 18.dp)
            ) {
                CinematicPrimaryButton(
                    text = StudioStrings.secondaryCta.get(language),
                    onClick = onStartProject,
                    showArrow = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("about_start_project_btn")
                )
            }
        }
    }
}
