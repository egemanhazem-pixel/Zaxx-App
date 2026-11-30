package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.ServiceItem
import com.example.data.repository.StudioStrings
import com.example.ui.components.CinematicOutlinedButton
import com.example.ui.components.CinematicPrimaryButton
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.serviceIconFor
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonDeep
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.RoseGlow
import com.example.ui.theme.SoftSilver

@Composable
fun ServicesScreen(
    language: AppLanguage,
    services: List<ServiceItem>,
    onLearnMore: (ServiceItem) -> Unit,
    onRequestService: (ServiceItem) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBlack)
    ) {
        val useTwoColumns = maxWidth >= 680.dp
        val rows = if (useTwoColumns) services.chunked(2) else services.map { listOf(it) }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 960.dp)
                ) {
                    SectionHeader(
                        kicker = StudioStrings.servicesPageKicker.get(language),
                        title = StudioStrings.servicesPageTitle.get(language),
                        subtitle = StudioStrings.servicesPageSubtitle.get(language)
                    )
                }
            }

            items(rows) { rowServices ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 960.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    rowServices.forEach { service ->
                        ServiceCard(
                            service = service,
                            language = language,
                            onLearnMore = { onLearnMore(service) },
                            onRequestService = { onRequestService(service) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (useTwoColumns && rowServices.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ServiceCard(
    service: ServiceItem,
    language: AppLanguage,
    onLearnMore: () -> Unit,
    onRequestService: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(
        onClick = onLearnMore,
        contentPadding = PaddingValues(0.dp),
        modifier = modifier.testTag("service_card_${service.id}")
    ) {
        // Relevant visual placeholder banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(126.dp)
        ) {
            Image(
                painter = painterResource(id = service.imageRes),
                contentDescription = service.title.get(language),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                ObsidianBlack.copy(alpha = 0.25f),
                                ObsidianBlack.copy(alpha = 0.88f)
                            )
                        )
                    )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopStart)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = CrimsonDeep.copy(alpha = 0.9f),
                    border = BorderStroke(1.dp, GlassBorder)
                ) {
                    Icon(
                        imageVector = serviceIconFor(service.iconKey),
                        contentDescription = null,
                        tint = CrimsonBright,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(18.dp)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = ObsidianBlack.copy(alpha = 0.78f),
                    border = BorderStroke(1.dp, GlassBorder)
                ) {
                    Text(
                        text = service.number,
                        style = MaterialTheme.typography.labelMedium,
                        color = RoseGlow,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = service.title.get(language),
                style = MaterialTheme.typography.titleLarge,
                color = CrispWhite
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = service.shortDescription.get(language),
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSilver
            )
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CinematicOutlinedButton(
                    text = StudioStrings.learnMore.get(language),
                    onClick = onLearnMore,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("service_learn_more_${service.id}")
                )
                CinematicPrimaryButton(
                    text = StudioStrings.requestThisService.get(language),
                    onClick = onRequestService,
                    modifier = Modifier
                        .weight(1.25f)
                        .testTag("service_request_${service.id}")
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiceDetailBottomSheet(
    service: ServiceItem,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onRequestService: (ServiceItem) -> Unit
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
                        text = "${StudioStrings.servicesPageKicker.get(language)} • ${service.number}",
                        style = MaterialTheme.typography.labelSmall,
                        color = RoseGlow,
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

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = service.imageRes),
                    contentDescription = service.title.get(language),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, ObsidianBlack.copy(alpha = 0.72f))
                            )
                        )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = service.title.get(language),
                style = MaterialTheme.typography.headlineMedium,
                color = CrispWhite
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = service.fullDescription.get(language),
                style = MaterialTheme.typography.bodyLarge,
                color = SoftSilver
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Key Deliverables
            Text(
                text = StudioStrings.keyDeliverables.get(language),
                style = MaterialTheme.typography.titleMedium,
                color = CrimsonBright
            )
            Spacer(modifier = Modifier.height(8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                service.deliverables.forEach { deliverable ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = RoseGlow,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = deliverable.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = CrispWhite
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Metadata card
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = CharcoalSurface,
                border = BorderStroke(1.dp, GlassBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = serviceIconFor(service.iconKey),
                            contentDescription = null,
                            tint = CrimsonBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${StudioStrings.idealForLabel.get(language)}: ${service.idealFor.get(language)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftSilver
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Schedule,
                            contentDescription = null,
                            tint = RoseGlow,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${StudioStrings.turnaroundLabel.get(language)}: ${service.estimatedTurnaround.get(language)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = CrispWhite
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            CinematicPrimaryButton(
                text = StudioStrings.requestThisService.get(language),
                onClick = { onRequestService(service) },
                showArrow = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("sheet_request_service_${service.id}")
            )
        }
    }
}
