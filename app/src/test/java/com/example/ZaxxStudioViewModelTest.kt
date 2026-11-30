package com.example

import com.example.ai.CreativeDirectorAiGateway
import com.example.ai.GeneratedConceptBrief
import com.example.data.model.AppLanguage
import com.example.data.model.EndpointStatus
import com.example.data.model.InquiryField
import com.example.data.model.PortfolioCategory
import com.example.data.repository.LocalPreparedInquiryGateway
import com.example.data.repository.StudioContentRepository
import com.example.ui.viewmodel.AiDirectorUiState
import com.example.ui.viewmodel.ZaxxStudioViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ZaxxStudioViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private class FakeAiGateway : CreativeDirectorAiGateway {
        override fun streamTreatment(
            ideaPrompt: String,
            serviceTitle: String,
            language: AppLanguage
        ): Flow<String> = flowOf("Logline: ", "Crimson light reveal for $ideaPrompt.")

        override suspend fun generateStructuredBrief(
            ideaPrompt: String,
            availableServiceIds: List<String>,
            language: AppLanguage
        ): GeneratedConceptBrief = GeneratedConceptBrief(
            logline = "Logline",
            visualDirection = "Dark studio",
            audioMood = "Ambient pulse",
            recommendedServiceId = availableServiceIds.first(),
            refinedDescription = "Refined brief for $ideaPrompt"
        )
    }

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun repositoryContainsAll9ServicesAnd6ProcessSteps() {
        val repo = StudioContentRepository()
        assertEquals(9, repo.services.size)
        assertEquals(6, repo.processSteps.size)
        assertTrue(repo.portfolioItems.all { it.isSamplePlaceholder })
    }

    @Test
    fun languageAndMusicTogglesUpdateState() {
        val viewModel = ZaxxStudioViewModel(
            contentRepository = StudioContentRepository(),
            languagePreferences = null,
            inquiryGateway = LocalPreparedInquiryGateway(),
            aiGateway = FakeAiGateway()
        )
        assertEquals(AppLanguage.EN, viewModel.uiState.value.language)
        assertTrue(viewModel.uiState.value.isMusicEnabled)

        viewModel.toggleLanguage()
        viewModel.toggleMusic()
        assertEquals(AppLanguage.AR, viewModel.uiState.value.language)
        assertFalse(viewModel.uiState.value.isMusicEnabled)
    }

    @Test
    fun portfolioCategoryFilteringNarrowsItemsProperly() {
        val viewModel = ZaxxStudioViewModel(
            contentRepository = StudioContentRepository(),
            languagePreferences = null,
            inquiryGateway = LocalPreparedInquiryGateway(),
            aiGateway = FakeAiGateway()
        )
        val total = viewModel.uiState.value.portfolioItems.size
        assertTrue(total >= 5)

        viewModel.selectPortfolioCategory(PortfolioCategory.MOTION_3D)
        val filtered = viewModel.uiState.value.filteredPortfolioItems
        assertTrue(filtered.isNotEmpty())
        assertTrue(filtered.all { it.category == PortfolioCategory.MOTION_3D })

        viewModel.selectPortfolioCategory(PortfolioCategory.ALL)
        assertEquals(total, viewModel.uiState.value.filteredPortfolioItems.size)
    }

    @Test
    fun geminiCreativeDirectorStreamsAndAppliesToInquiryForm() = runTest {
        val viewModel = ZaxxStudioViewModel(
            contentRepository = StudioContentRepository(),
            languagePreferences = null,
            inquiryGateway = LocalPreparedInquiryGateway(),
            aiGateway = FakeAiGateway()
        )

        viewModel.openAiDirector(preselectedServiceId = "motion_graphics")
        viewModel.updateAiPromptInput("A kinetic 3D identity reveal")
        viewModel.generateAiTreatment()
        advanceUntilIdle()

        val aiState = viewModel.uiState.value.aiDirectorState
        assertTrue(aiState is AiDirectorUiState.Success)
        val text = (aiState as AiDirectorUiState.Success).treatmentText
        assertTrue(text.contains("Crimson light reveal"))

        assertTrue(viewModel.applyAiTreatmentToInquiry())
        assertEquals("motion_graphics", viewModel.uiState.value.inquiryForm.selectedServiceId)
        assertEquals(text, viewModel.uiState.value.inquiryForm.projectDescription)
    }

    @Test
    fun inquiryValidationBlocksInvalidSubmitAndPreparesHonestLocalBriefWhenValid() = runTest {
        val viewModel = ZaxxStudioViewModel(
            contentRepository = StudioContentRepository(),
            languagePreferences = null,
            inquiryGateway = LocalPreparedInquiryGateway(),
            aiGateway = FakeAiGateway()
        )

        viewModel.submitInquiry()
        val errors = viewModel.uiState.value.inquiryForm.fieldErrors
        assertTrue(errors.containsKey(InquiryField.FULL_NAME))
        assertTrue(errors.containsKey(InquiryField.EMAIL))
        assertTrue(errors.containsKey(InquiryField.SERVICE_REQUIRED))
        assertTrue(errors.containsKey(InquiryField.PROJECT_TYPE))
        assertTrue(errors.containsKey(InquiryField.PROJECT_DESCRIPTION))
        assertTrue(errors.containsKey(InquiryField.ESTIMATED_BUDGET))

        viewModel.updateFullName("Lina Haddad")
        viewModel.updateEmail("lina@brand.example")
        viewModel.updateSelectedService("cinematic_production")
        viewModel.updateProjectType("brand_film")
        viewModel.updateProjectDescription("We need a 60-second flagship launch film with moody studio lighting.")
        viewModel.updateBudgetTier("7500_15000")

        viewModel.submitInquiry()
        advanceUntilIdle()

        val result = viewModel.uiState.value.inquiryForm.preparedResult
        assertNotNull(result)
        assertEquals(EndpointStatus.NOT_CONNECTED, result!!.endpointStatus)
        assertTrue(result.formattedBrief.contains("Lina Haddad"))
        assertTrue(result.formattedBrief.contains("Cinematic Video Production"))
    }
}
