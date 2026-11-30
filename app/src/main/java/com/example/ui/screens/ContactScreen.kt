package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.InquiryField
import com.example.data.model.InquiryFormState
import com.example.data.model.PreparedInquiryResult
import com.example.data.model.SelectableOption
import com.example.data.model.ServiceItem
import com.example.data.repository.StudioContentRepository
import com.example.data.repository.StudioStrings
import com.example.ui.components.CinematicOutlinedButton
import com.example.ui.components.CinematicPrimaryButton
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AmberNotice
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralError
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonDeep
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.RoseGlow
import com.example.ui.theme.SoftSilver

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ContactScreen(
    language: AppLanguage,
    formState: InquiryFormState,
    services: List<ServiceItem>,
    projectTypes: List<SelectableOption>,
    budgetTiers: List<SelectableOption>,
    onFullNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onCompanyChange: (String) -> Unit,
    onServiceSelected: (String) -> Unit,
    onProjectTypeSelected: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onBudgetSelected: (String) -> Unit,
    onDeadlineChange: (String) -> Unit,
    onReferenceLinksChange: (String) -> Unit,
    onAdditionalNotesChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onClearForm: () -> Unit,
    onEditBrief: () -> Unit,
    onOpenAiDirector: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val clipboardManager = LocalClipboardManager.current
    val deadlinePresets = remember { StudioContentRepository().deadlinePresets }
    var serviceDropdownExpanded by remember { mutableStateOf(false) }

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
                    .widthIn(max = 820.dp)
            ) {
                SectionHeader(
                    kicker = StudioStrings.contactPageKicker.get(language),
                    title = StudioStrings.contactPageTitle.get(language),
                    subtitle = StudioStrings.contactPageSubtitle.get(language)
                )
            }
        }

        // Honest Studio Channels & Endpoint Notice (no invented address/phone/email)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = CharcoalSurface,
                    border = BorderStroke(1.dp, AmberNotice.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = AmberNotice,
                            modifier = Modifier.size(20.dp)
                        )
                        Column {
                            Text(
                                text = StudioStrings.studioChannelsNoticeTitle.get(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = CrispWhite
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = StudioStrings.studioChannelsNoticeBody.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = SoftSilver
                            )
                        }
                    }
                }
            }
        }

        if (formState.preparedResult != null) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 820.dp)
                ) {
                    PreparedBriefConfirmationCard(
                        language = language,
                        result = formState.preparedResult,
                        onCopyBrief = {
                            clipboardManager.setText(AnnotatedString(formState.preparedResult.formattedBrief))
                            onShowMessage(StudioStrings.copiedSnackbar.get(language))
                        },
                        onEditOrNew = onEditBrief
                    )
                }
            }
        } else {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 820.dp)
                ) {
                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(18.dp)
                    ) {
                        Text(
                            text = StudioStrings.requiredLegend.get(language),
                            style = MaterialTheme.typography.labelMedium,
                            color = CrimsonBright
                        )
                        Spacer(modifier = Modifier.height(14.dp))

                        // 1. Full Name *
                        ZaxxTextField(
                            value = formState.fullName,
                            onValueChange = onFullNameChange,
                            label = StudioStrings.fullNameLabel.get(language),
                            placeholder = StudioStrings.fullNameHint.get(language),
                            error = formState.fieldErrors[InquiryField.FULL_NAME]?.get(language),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            testTag = "inquiry_full_name_input"
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // 2. Email Address *
                        ZaxxTextField(
                            value = formState.email,
                            onValueChange = onEmailChange,
                            label = StudioStrings.emailLabel.get(language),
                            placeholder = StudioStrings.emailHint.get(language),
                            error = formState.fieldErrors[InquiryField.EMAIL]?.get(language),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                                imeAction = ImeAction.Next
                            ),
                            testTag = "inquiry_email_input"
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // 3. Phone Number (optional)
                        ZaxxTextField(
                            value = formState.phone,
                            onValueChange = onPhoneChange,
                            label = StudioStrings.phoneLabel.get(language),
                            placeholder = StudioStrings.phoneHint.get(language),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Phone,
                                imeAction = ImeAction.Next
                            ),
                            testTag = "inquiry_phone_input"
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // 4. Company Name (optional)
                        ZaxxTextField(
                            value = formState.company,
                            onValueChange = onCompanyChange,
                            label = StudioStrings.companyLabel.get(language),
                            placeholder = StudioStrings.companyHint.get(language),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            testTag = "inquiry_company_input"
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // 5. Service Required * (Dropdown)
                        val selectedServiceTitle = services
                            .find { it.id == formState.selectedServiceId }
                            ?.let { "${it.number} · ${it.title.get(language)}" }
                            ?: ""
                        val serviceError = formState.fieldErrors[InquiryField.SERVICE_REQUIRED]?.get(language)

                        ExposedDropdownMenuBox(
                            expanded = serviceDropdownExpanded,
                            onExpandedChange = { serviceDropdownExpanded = !serviceDropdownExpanded }
                        ) {
                            OutlinedTextField(
                                value = selectedServiceTitle,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text(StudioStrings.serviceRequiredLabel.get(language)) },
                                placeholder = { Text(StudioStrings.serviceSelectHint.get(language)) },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = serviceDropdownExpanded)
                                },
                                isError = serviceError != null,
                                supportingText = serviceError?.let { msg ->
                                    { Text(text = msg, color = CoralError) }
                                },
                                colors = zaxxFieldColors(),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .testTag("inquiry_service_dropdown")
                            )

                            ExposedDropdownMenu(
                                expanded = serviceDropdownExpanded,
                                onDismissRequest = { serviceDropdownExpanded = false },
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
                                            onServiceSelected(service.id)
                                            serviceDropdownExpanded = false
                                        },
                                        modifier = Modifier.testTag("inquiry_service_option_${service.id}")
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // 6. Project Type *
                        val projectTypeError = formState.fieldErrors[InquiryField.PROJECT_TYPE]?.get(language)
                        Text(
                            text = StudioStrings.projectTypeLabel.get(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = CrispWhite
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            projectTypes.forEach { option ->
                                val selected = formState.projectTypeId == option.id
                                FilterChip(
                                    selected = selected,
                                    onClick = { onProjectTypeSelected(option.id) },
                                    label = {
                                        Text(
                                            text = option.label.get(language),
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
                                        selected = selected,
                                        borderColor = if (projectTypeError != null) CoralError else GlassBorder,
                                        selectedBorderColor = CrimsonBright
                                    ),
                                    modifier = Modifier.testTag("inquiry_type_${option.id}")
                                )
                            }
                        }
                        if (projectTypeError != null) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = projectTypeError,
                                style = MaterialTheme.typography.bodySmall,
                                color = CoralError
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Gemini AI brief assistant button
                        Surface(
                            onClick = onOpenAiDirector,
                            shape = RoundedCornerShape(12.dp),
                            color = CrimsonDeep.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, CrimsonBright.copy(alpha = 0.45f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_ai_draft_btn")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = RoseGlow,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = StudioStrings.aiPolishInContact.get(language),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CrispWhite
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // 7. Project Description *
                        ZaxxTextField(
                            value = formState.projectDescription,
                            onValueChange = onDescriptionChange,
                            label = StudioStrings.projectDescriptionLabel.get(language),
                            placeholder = StudioStrings.projectDescriptionHint.get(language),
                            error = formState.fieldErrors[InquiryField.PROJECT_DESCRIPTION]?.get(language),
                            minLines = 4,
                            maxLines = 7,
                            singleLine = false,
                            testTag = "inquiry_description_input"
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // 8. Estimated Budget *
                        val budgetError = formState.fieldErrors[InquiryField.ESTIMATED_BUDGET]?.get(language)
                        Text(
                            text = StudioStrings.budgetLabel.get(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = CrispWhite
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            budgetTiers.forEach { tier ->
                                val selected = formState.budgetTierId == tier.id
                                FilterChip(
                                    selected = selected,
                                    onClick = { onBudgetSelected(tier.id) },
                                    label = {
                                        Text(
                                            text = tier.label.get(language),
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
                                        selected = selected,
                                        borderColor = if (budgetError != null) CoralError else GlassBorder,
                                        selectedBorderColor = CrimsonBright
                                    ),
                                    modifier = Modifier.testTag("inquiry_budget_${tier.id}")
                                )
                            }
                        }
                        if (budgetError != null) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = budgetError,
                                style = MaterialTheme.typography.bodySmall,
                                color = CoralError
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // 9. Desired Deadline (Optional + Quick Presets)
                        ZaxxTextField(
                            value = formState.desiredDeadline,
                            onValueChange = onDeadlineChange,
                            label = StudioStrings.deadlineLabel.get(language),
                            placeholder = StudioStrings.deadlineHint.get(language),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            testTag = "inquiry_deadline_input"
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            deadlinePresets.forEach { preset ->
                                val presetText = preset.get(language)
                                FilterChip(
                                    selected = formState.desiredDeadline == presetText,
                                    onClick = { onDeadlineChange(presetText) },
                                    label = {
                                        Text(
                                            text = presetText,
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = CharcoalSurface,
                                        labelColor = SoftSilver,
                                        selectedContainerColor = CrimsonDeep,
                                        selectedLabelColor = RoseGlow
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // 10. Reference Links (Optional)
                        ZaxxTextField(
                            value = formState.referenceLinks,
                            onValueChange = onReferenceLinksChange,
                            label = StudioStrings.referenceLinksLabel.get(language),
                            placeholder = StudioStrings.referenceLinksHint.get(language),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Uri,
                                imeAction = ImeAction.Next
                            ),
                            testTag = "inquiry_references_input"
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // 11. Additional Notes (Optional)
                        ZaxxTextField(
                            value = formState.additionalNotes,
                            onValueChange = onAdditionalNotesChange,
                            label = StudioStrings.additionalNotesLabel.get(language),
                            placeholder = StudioStrings.additionalNotesHint.get(language),
                            minLines = 2,
                            maxLines = 5,
                            singleLine = false,
                            testTag = "inquiry_notes_input"
                        )

                        AnimatedVisibility(visible = formState.submissionError != null) {
                            formState.submissionError?.let { err ->
                                Text(
                                    text = err.get(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = CoralError,
                                    modifier = Modifier.padding(top = 10.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        if (formState.isPreparing) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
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
                                    text = StudioStrings.preparingButton.get(language),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CrispWhite
                                )
                            }
                        } else {
                            CinematicPrimaryButton(
                                text = StudioStrings.submitBriefButton.get(language),
                                onClick = onSubmit,
                                showArrow = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("inquiry_submit_button")
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            CinematicOutlinedButton(
                                text = StudioStrings.clearFormButton.get(language),
                                onClick = onClearForm,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("inquiry_clear_button")
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
private fun PreparedBriefConfirmationCard(
    language: AppLanguage,
    result: PreparedInquiryResult,
    onCopyBrief: () -> Unit,
    onEditOrNew: () -> Unit
) {
    GlassCard(
        highlightBorder = true,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("inquiry_confirmation_card")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = null,
                tint = EmeraldAccent,
                modifier = Modifier.size(26.dp)
            )
            Text(
                text = StudioStrings.confirmationTitle.get(language),
                style = MaterialTheme.typography.headlineMedium,
                color = CrispWhite
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            shape = RoundedCornerShape(999.dp),
            color = AmberNotice.copy(alpha = 0.14f),
            border = BorderStroke(1.dp, AmberNotice.copy(alpha = 0.55f))
        ) {
            Text(
                text = StudioStrings.confirmationBadge.get(language),
                style = MaterialTheme.typography.labelSmall,
                color = AmberNotice,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "${StudioStrings.briefReferenceLabel.get(language)}: ${result.referenceId}",
            style = MaterialTheme.typography.labelLarge,
            color = RoseGlow
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = StudioStrings.confirmationBody.get(language),
            style = MaterialTheme.typography.bodyMedium,
            color = SoftSilver
        )

        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            shape = RoundedCornerShape(14.dp),
            color = ObsidianBlack.copy(alpha = 0.78f),
            border = BorderStroke(1.dp, GlassBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = result.formattedBrief,
                style = MaterialTheme.typography.bodySmall,
                color = CrispWhite,
                modifier = Modifier.padding(14.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        CinematicPrimaryButton(
            text = StudioStrings.copyBriefAction.get(language),
            onClick = onCopyBrief,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("inquiry_copy_brief_button")
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            CinematicOutlinedButton(
                text = StudioStrings.editOrNewBrief.get(language),
                onClick = onEditOrNew,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("inquiry_edit_brief_button")
            )
        }
    }
}

@Composable
private fun ZaxxTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    testTag: String,
    error: String? = null,
    singleLine: Boolean = true,
    minLines: Int = 1,
    maxLines: Int = 1,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        isError = error != null,
        supportingText = error?.let { msg -> { Text(text = msg, color = CoralError) } },
        singleLine = singleLine,
        minLines = minLines,
        maxLines = maxLines,
        keyboardOptions = keyboardOptions,
        colors = zaxxFieldColors(),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
    )
}

@Composable
private fun zaxxFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = CrispWhite,
    unfocusedTextColor = CrispWhite,
    focusedContainerColor = CharcoalSurface.copy(alpha = 0.72f),
    unfocusedContainerColor = CharcoalSurface.copy(alpha = 0.48f),
    focusedBorderColor = CrimsonBright,
    unfocusedBorderColor = GlassBorder,
    errorBorderColor = CoralError,
    focusedLabelColor = CrimsonBright,
    unfocusedLabelColor = SoftSilver,
    focusedPlaceholderColor = MutedSlate,
    unfocusedPlaceholderColor = MutedSlate,
    cursorColor = RoseGlow
)
