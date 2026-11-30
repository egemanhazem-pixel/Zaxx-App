package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ai.CreativeDirectorAiGateway
import com.example.ai.FirebaseCreativeDirectorGateway
import com.example.ai.GeneratedConceptBrief
import com.example.data.model.AboutPillar
import com.example.data.model.AppLanguage
import com.example.data.model.InquiryField
import com.example.data.model.InquiryFormState
import com.example.data.model.PortfolioCategory
import com.example.data.model.PortfolioItem
import com.example.data.model.ProcessStep
import com.example.data.model.SelectableOption
import com.example.data.model.ServiceItem
import com.example.data.repository.LanguagePreferencesRepository
import com.example.data.repository.LocalPreparedInquiryGateway
import com.example.data.repository.ProjectInquiryGateway
import com.example.data.repository.StudioContentRepository
import com.example.data.repository.StudioStrings
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "ZaxxStudioViewModel"

sealed interface AiDirectorUiState {
    data object Idle : AiDirectorUiState
    data object Loading : AiDirectorUiState
    data class Streaming(val text: String) : AiDirectorUiState
    data class Success(
        val treatmentText: String,
        val structuredBrief: GeneratedConceptBrief? = null
    ) : AiDirectorUiState
    data class Error(val message: String) : AiDirectorUiState
}

data class ZaxxStudioUiState(
    val language: AppLanguage = AppLanguage.EN,
    val isMusicEnabled: Boolean = true,
    val services: List<ServiceItem> = emptyList(),
    val portfolioItems: List<PortfolioItem> = emptyList(),
    val filteredPortfolioItems: List<PortfolioItem> = emptyList(),
    val selectedPortfolioCategory: PortfolioCategory = PortfolioCategory.ALL,
    val aboutPillars: List<AboutPillar> = emptyList(),
    val processSteps: List<ProcessStep> = emptyList(),
    val activeProcessStep: Int = 1,
    val projectTypes: List<SelectableOption> = emptyList(),
    val budgetTiers: List<SelectableOption> = emptyList(),
    val selectedServiceDetail: ServiceItem? = null,
    val selectedPortfolioDetail: PortfolioItem? = null,
    val isAiDirectorOpen: Boolean = false,
    val aiPromptInput: String = "",
    val aiSelectedServiceId: String = "cinematic_production",
    val aiDirectorState: AiDirectorUiState = AiDirectorUiState.Idle,
    val inquiryForm: InquiryFormState = InquiryFormState()
)

class ZaxxStudioViewModel(
    private val contentRepository: StudioContentRepository,
    private val languagePreferences: LanguagePreferencesRepository?,
    private val inquiryGateway: ProjectInquiryGateway,
    private val aiGateway: CreativeDirectorAiGateway? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ZaxxStudioUiState(
            services = contentRepository.services,
            portfolioItems = contentRepository.portfolioItems,
            filteredPortfolioItems = contentRepository.portfolioItems,
            aboutPillars = contentRepository.aboutPillars,
            processSteps = contentRepository.processSteps,
            projectTypes = contentRepository.projectTypeOptions,
            budgetTiers = contentRepository.budgetTiers
        )
    )
    val uiState: StateFlow<ZaxxStudioUiState> = _uiState.asStateFlow()

    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    init {
        languagePreferences?.let { prefs ->
            viewModelScope.launch {
                prefs.languageFlow.collect { savedLanguage ->
                    _uiState.update { it.copy(language = savedLanguage) }
                }
            }
            viewModelScope.launch {
                prefs.musicEnabledFlow.collect { enabled ->
                    _uiState.update { it.copy(isMusicEnabled = enabled) }
                }
            }
        }
    }

    fun toggleLanguage() {
        val next = if (_uiState.value.language == AppLanguage.EN) AppLanguage.AR else AppLanguage.EN
        _uiState.update { it.copy(language = next) }
        languagePreferences?.let { prefs ->
            viewModelScope.launch { prefs.setLanguage(next) }
        }
    }

    fun setLanguage(language: AppLanguage) {
        _uiState.update { it.copy(language = language) }
        languagePreferences?.let { prefs ->
            viewModelScope.launch { prefs.setLanguage(language) }
        }
    }

    fun toggleMusic() {
        val next = !_uiState.value.isMusicEnabled
        _uiState.update { it.copy(isMusicEnabled = next) }
        languagePreferences?.let { prefs ->
            viewModelScope.launch { prefs.setMusicEnabled(next) }
        }
    }

    fun selectPortfolioCategory(category: PortfolioCategory) {
        _uiState.update { state ->
            val filtered = if (category == PortfolioCategory.ALL) {
                state.portfolioItems
            } else {
                state.portfolioItems.filter { it.category == category }
            }
            state.copy(
                selectedPortfolioCategory = category,
                filteredPortfolioItems = filtered
            )
        }
    }

    fun openServiceDetail(service: ServiceItem) {
        _uiState.update { it.copy(selectedServiceDetail = service) }
    }

    fun dismissServiceDetail() {
        _uiState.update { it.copy(selectedServiceDetail = null) }
    }

    fun openPortfolioDetail(item: PortfolioItem) {
        _uiState.update { it.copy(selectedPortfolioDetail = item) }
    }

    fun dismissPortfolioDetail() {
        _uiState.update { it.copy(selectedPortfolioDetail = null) }
    }

    fun selectProcessStep(stepNumber: Int) {
        _uiState.update { it.copy(activeProcessStep = stepNumber) }
    }

    fun openAiDirector(initialPrompt: String = "", preselectedServiceId: String? = null) {
        _uiState.update { state ->
            state.copy(
                isAiDirectorOpen = true,
                aiPromptInput = initialPrompt.ifBlank { state.aiPromptInput },
                aiSelectedServiceId = preselectedServiceId?.takeIf { it.isNotBlank() }
                    ?: state.inquiryForm.selectedServiceId.ifBlank { state.aiSelectedServiceId }
            )
        }
    }

    fun dismissAiDirector() {
        _uiState.update { it.copy(isAiDirectorOpen = false) }
    }

    fun updateAiPromptInput(value: String) {
        _uiState.update { it.copy(aiPromptInput = value) }
    }

    fun updateAiServiceId(serviceId: String) {
        _uiState.update { it.copy(aiSelectedServiceId = serviceId) }
    }

    fun generateAiTreatment() {
        val state = _uiState.value
        val lang = state.language
        val prompt = state.aiPromptInput.trim()
        if (prompt.isBlank()) {
            _uiState.update {
                it.copy(aiDirectorState = AiDirectorUiState.Error(StudioStrings.aiErrEmptyIdea.get(lang)))
            }
            return
        }

        val gateway = aiGateway ?: run {
            _uiState.update {
                it.copy(aiDirectorState = AiDirectorUiState.Error("Gemini AI service is not configured."))
            }
            return
        }

        val serviceTitle = state.services.find { it.id == state.aiSelectedServiceId }
            ?.title?.get(lang) ?: state.aiSelectedServiceId

        viewModelScope.launch {
            _uiState.update { it.copy(aiDirectorState = AiDirectorUiState.Loading) }
            val accumulated = StringBuilder()
            try {
                withTimeout(60_000L) {
                    gateway.streamTreatment(
                        ideaPrompt = prompt,
                        serviceTitle = serviceTitle,
                        language = lang
                    ).collect { chunk ->
                        accumulated.append(chunk)
                        _uiState.update {
                            it.copy(aiDirectorState = AiDirectorUiState.Streaming(accumulated.toString()))
                        }
                    }
                }
                val finalText = accumulated.toString().trim()
                if (finalText.isNotEmpty()) {
                    _uiState.update {
                        it.copy(aiDirectorState = AiDirectorUiState.Success(treatmentText = finalText))
                    }
                } else {
                    _uiState.update {
                        it.copy(aiDirectorState = AiDirectorUiState.Error("Gemini returned an empty response."))
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Gemini streaming timed out", e)
                _uiState.update {
                    it.copy(aiDirectorState = AiDirectorUiState.Error(StudioStrings.aiTimeoutError.get(lang)))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Gemini generation failed", e)
                _uiState.update {
                    it.copy(
                        aiDirectorState = AiDirectorUiState.Error(
                            e.localizedMessage ?: "Gemini generation failed."
                        )
                    )
                }
            }
        }
    }

    fun applyAiTreatmentToInquiry(): Boolean {
        val state = _uiState.value
        val success = state.aiDirectorState as? AiDirectorUiState.Success ?: return false
        val briefText = success.structuredBrief?.refinedDescription?.takeIf { it.isNotBlank() }
            ?: success.treatmentText
        _uiState.update { current ->
            current.copy(
                isAiDirectorOpen = false,
                inquiryForm = current.inquiryForm.copy(
                    selectedServiceId = current.aiSelectedServiceId,
                    projectDescription = briefText,
                    fieldErrors = current.inquiryForm.fieldErrors -
                        InquiryField.SERVICE_REQUIRED -
                        InquiryField.PROJECT_DESCRIPTION,
                    preparedResult = null
                )
            )
        }
        return true
    }

    fun preselectServiceForInquiry(serviceId: String) {
        _uiState.update { state ->
            val updatedErrors = state.inquiryForm.fieldErrors - InquiryField.SERVICE_REQUIRED
            state.copy(
                selectedServiceDetail = null,
                selectedPortfolioDetail = null,
                inquiryForm = state.inquiryForm.copy(
                    selectedServiceId = serviceId,
                    fieldErrors = updatedErrors,
                    preparedResult = null
                )
            )
        }
    }

    fun preselectCategoryForPortfolioInquiry(portfolioItem: PortfolioItem) {
        val mappedServiceId = when (portfolioItem.category) {
            PortfolioCategory.VIDEO_FILM -> "cinematic_production"
            PortfolioCategory.MOTION_3D -> "motion_graphics"
            PortfolioCategory.AI_VISUALS -> "ai_creation"
            PortfolioCategory.BRAND_WEB -> "web_experience"
            PortfolioCategory.SOCIAL_ADS -> "commercial_advertising"
            PortfolioCategory.ALL -> "creative_consulting"
        }
        preselectServiceForInquiry(mappedServiceId)
    }

    fun updateFullName(value: String) = updateInquiry {
        copy(fullName = value, fieldErrors = fieldErrors - InquiryField.FULL_NAME)
    }

    fun updateEmail(value: String) = updateInquiry {
        copy(email = value, fieldErrors = fieldErrors - InquiryField.EMAIL)
    }

    fun updatePhone(value: String) = updateInquiry { copy(phone = value) }

    fun updateCompany(value: String) = updateInquiry { copy(company = value) }

    fun updateSelectedService(serviceId: String) = updateInquiry {
        copy(selectedServiceId = serviceId, fieldErrors = fieldErrors - InquiryField.SERVICE_REQUIRED)
    }

    fun updateProjectType(typeId: String) = updateInquiry {
        copy(projectTypeId = typeId, fieldErrors = fieldErrors - InquiryField.PROJECT_TYPE)
    }

    fun updateProjectDescription(value: String) = updateInquiry {
        copy(projectDescription = value, fieldErrors = fieldErrors - InquiryField.PROJECT_DESCRIPTION)
    }

    fun updateBudgetTier(budgetId: String) = updateInquiry {
        copy(budgetTierId = budgetId, fieldErrors = fieldErrors - InquiryField.ESTIMATED_BUDGET)
    }

    fun updateDesiredDeadline(value: String) = updateInquiry { copy(desiredDeadline = value) }

    fun updateReferenceLinks(value: String) = updateInquiry { copy(referenceLinks = value) }

    fun updateAdditionalNotes(value: String) = updateInquiry { copy(additionalNotes = value) }

    fun clearInquiryForm() {
        _uiState.update { it.copy(inquiryForm = InquiryFormState()) }
    }

    fun editPreparedBrief() {
        updateInquiry { copy(preparedResult = null, submissionError = null) }
    }

    fun submitInquiry() {
        val current = _uiState.value
        val form = current.inquiryForm
        val errors = buildMap {
            if (form.fullName.trim().length < 2) {
                put(InquiryField.FULL_NAME, StudioStrings.errNameRequired)
            }
            if (!emailRegex.matches(form.email.trim())) {
                put(InquiryField.EMAIL, StudioStrings.errEmailInvalid)
            }
            if (form.selectedServiceId.isBlank()) {
                put(InquiryField.SERVICE_REQUIRED, StudioStrings.errServiceRequired)
            }
            if (form.projectTypeId.isBlank()) {
                put(InquiryField.PROJECT_TYPE, StudioStrings.errProjectTypeRequired)
            }
            if (form.projectDescription.trim().length < 20) {
                put(InquiryField.PROJECT_DESCRIPTION, StudioStrings.errDescriptionShort)
            }
            if (form.budgetTierId.isBlank()) {
                put(InquiryField.ESTIMATED_BUDGET, StudioStrings.errBudgetRequired)
            }
        }

        if (errors.isNotEmpty()) {
            updateInquiry { copy(fieldErrors = errors, submissionError = null) }
            return
        }

        val lang = current.language
        val serviceLabel = current.services.find { it.id == form.selectedServiceId }?.title?.get(lang)
            ?: form.selectedServiceId
        val typeLabel = current.projectTypes.find { it.id == form.projectTypeId }?.label?.get(lang)
            ?: form.projectTypeId
        val budgetLabel = current.budgetTiers.find { it.id == form.budgetTierId }?.label?.get(lang)
            ?: form.budgetTierId

        viewModelScope.launch {
            updateInquiry { copy(isPreparing = true, submissionError = null) }
            try {
                val result = inquiryGateway.prepareOrSubmit(
                    form = form,
                    serviceLabel = serviceLabel,
                    projectTypeLabel = typeLabel,
                    budgetLabel = budgetLabel,
                    language = lang
                )
                updateInquiry { copy(isPreparing = false, preparedResult = result) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                updateInquiry {
                    copy(
                        isPreparing = false,
                        submissionError = com.example.data.model.LocalizedText(
                            "Could not prepare brief: ${e.message ?: "Unknown error"}",
                            "تعذر تجهيز ملخص المشروع: ${e.message ?: "خطأ غير متوقع"}"
                        )
                    )
                }
            }
        }
    }

    private inline fun updateInquiry(transform: InquiryFormState.() -> InquiryFormState) {
        _uiState.update { state ->
            state.copy(inquiryForm = state.inquiryForm.transform())
        }
    }

    class Factory(
        private val languagePreferences: LanguagePreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ZaxxStudioViewModel(
                contentRepository = StudioContentRepository(),
                languagePreferences = languagePreferences,
                inquiryGateway = LocalPreparedInquiryGateway(),
                aiGateway = FirebaseCreativeDirectorGateway()
            ) as T
        }
    }
}
