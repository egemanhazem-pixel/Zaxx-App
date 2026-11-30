package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.ServiceItem
import com.example.data.repository.StudioStrings
import com.example.ui.components.CinematicOutlinedButton
import com.example.ui.components.CinematicPrimaryButton
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralError
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonDeep
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.RoseGlow
import com.example.ui.theme.SoftSilver
import com.example.ui.viewmodel.AiDirectorUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiDirectorBottomSheet(
    language: AppLanguage,
    promptInput: String,
    selectedServiceId: String,
    services: List<ServiceItem>,
    aiState: AiDirectorUiState,
    onPromptChange: (String) -> Unit,
    onServiceChange: (String) -> Unit,
    onGenerate: () -> Unit,
    onApplyToInquiry: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var dropdownExpanded by remember { mutableStateOf(false) }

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
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = RoseGlow,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = StudioStrings.aiDirectorKicker.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = RoseGlow
                        )
                    }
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

            Text(
                text = StudioStrings.aiDirectorTitle.get(language),
                style = MaterialTheme.typography.headlineMedium,
                color = CrispWhite
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = StudioStrings.aiDirectorSubtitle.get(language),
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSilver
            )

            Spacer(modifier = Modifier.height(16.dp))

            val selectedServiceTitle = services
                .find { it.id == selectedServiceId }
                ?.let { "${it.number} · ${it.title.get(language)}" }
                ?: ""

            ExposedDropdownMenuBox(
                expanded = dropdownExpanded,
                onExpandedChange = { dropdownExpanded = !dropdownExpanded }
            ) {
                OutlinedTextField(
                    value = selectedServiceTitle,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text(StudioStrings.aiServiceFocusLabel.get(language)) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                    },
                    colors = aiFieldColors(),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .testTag("ai_director_service_dropdown")
                )

                ExposedDropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false },
                    containerColor = ObsidianSurface
                ) {
                    services.forEach { service ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "${service.number} · ${service.title.get(language)}",
                                    color = CrispWhite,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            onClick = {
                                onServiceChange(service.id)
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = promptInput,
                onValueChange = onPromptChange,
                label = { Text(StudioStrings.aiPromptLabel.get(language)) },
                placeholder = { Text(StudioStrings.aiPromptHint.get(language)) },
                minLines = 3,
                maxLines = 6,
                colors = aiFieldColors(),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ai_director_prompt_input")
            )

            Spacer(modifier = Modifier.height(14.dp))

            val isBusy = aiState is AiDirectorUiState.Loading || aiState is AiDirectorUiState.Streaming
            CinematicPrimaryButton(
                text = if (isBusy) {
                    StudioStrings.aiGenerating.get(language)
                } else {
                    StudioStrings.aiGenerateTreatment.get(language)
                },
                onClick = onGenerate,
                enabled = !isBusy,
                showArrow = !isBusy,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ai_director_generate_btn")
            )

            AnimatedVisibility(visible = aiState is AiDirectorUiState.Loading) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(
                        color = CrimsonBright,
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = StudioStrings.aiGenerating.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftSilver
                    )
                }
            }

            if (aiState is AiDirectorUiState.Error) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = CoralError.copy(alpha = 0.14f),
                    border = BorderStroke(1.dp, CoralError.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ai_director_error_card")
                ) {
                    Text(
                        text = aiState.message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = CoralError,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            val outputText = when (aiState) {
                is AiDirectorUiState.Streaming -> aiState.text
                is AiDirectorUiState.Success -> aiState.treatmentText
                else -> null
            }

            if (!outputText.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = ObsidianBlack,
                    border = BorderStroke(1.dp, GlassBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ai_director_output_card")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = outputText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CrispWhite
                        )
                    }
                }
            }

            if (aiState is AiDirectorUiState.Success) {
                Spacer(modifier = Modifier.height(14.dp))
                CinematicOutlinedButton(
                    text = StudioStrings.aiApplyToBrief.get(language),
                    onClick = onApplyToInquiry,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ai_director_apply_brief_btn")
                )
            }
        }
    }
}

@Composable
private fun aiFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = CrispWhite,
    unfocusedTextColor = CrispWhite,
    focusedContainerColor = CharcoalSurface.copy(alpha = 0.72f),
    unfocusedContainerColor = CharcoalSurface.copy(alpha = 0.48f),
    focusedBorderColor = CrimsonBright,
    unfocusedBorderColor = GlassBorder,
    focusedLabelColor = CrimsonBright,
    unfocusedLabelColor = SoftSilver,
    focusedPlaceholderColor = MutedSlate,
    unfocusedPlaceholderColor = MutedSlate,
    cursorColor = RoseGlow
)
