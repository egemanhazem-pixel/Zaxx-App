package com.example.ui

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.audio.BackgroundMusicController
import com.example.data.model.AppLanguage
import com.example.data.model.ZaxxDestination
import com.example.ui.components.ZaxxBottomNavBar
import com.example.ui.components.ZaxxNavRail
import com.example.ui.components.ZaxxTopBar
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.AiDirectorBottomSheet
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PortfolioDetailBottomSheet
import com.example.ui.screens.PortfolioScreen
import com.example.ui.screens.ServiceDetailBottomSheet
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.ZaxxStudioTheme
import com.example.ui.viewmodel.ZaxxStudioViewModel
import kotlinx.coroutines.launch

@Composable
fun ZaxxStudioApp(viewModel: ZaxxStudioViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isArabic = uiState.language == AppLanguage.AR
    val layoutDirection = if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val musicController = remember(context) { BackgroundMusicController(context) }

    LaunchedEffect(uiState.isMusicEnabled) {
        musicController.setMusicEnabled(uiState.isMusicEnabled)
    }

    DisposableEffect(lifecycleOwner, musicController) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> musicController.onForeground()
                Lifecycle.Event.ON_PAUSE -> musicController.onBackground()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            musicController.release()
        }
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ZaxxDestination.HOME.route
    val currentDestination = ZaxxDestination.entries.find { it.route == currentRoute }
        ?: ZaxxDestination.HOME

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    fun navigateTo(destination: ZaxxDestination) {
        if (currentDestination == destination) return
        navController.navigate(destination.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        ZaxxStudioTheme(isArabic = isArabic) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ObsidianBlack)
            ) {
                val useNavigationRail = maxWidth >= 680.dp

                Scaffold(
                    containerColor = ObsidianBlack,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                    topBar = {
                        ZaxxTopBar(
                            language = uiState.language,
                            isMusicEnabled = uiState.isMusicEnabled,
                            onToggleMusic = viewModel::toggleMusic,
                            onToggleLanguage = viewModel::toggleLanguage,
                            onStartProjectClick = { navigateTo(ZaxxDestination.CONTACT) },
                            onLogoClick = { navigateTo(ZaxxDestination.HOME) }
                        )
                    },
                    bottomBar = {
                        if (!useNavigationRail) {
                            ZaxxBottomNavBar(
                                currentDestination = currentDestination,
                                language = uiState.language,
                                onNavigate = ::navigateTo
                            )
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (useNavigationRail) {
                            ZaxxNavRail(
                                currentDestination = currentDestination,
                                language = uiState.language,
                                onNavigate = ::navigateTo
                            )
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            NavHost(
                                navController = navController,
                                startDestination = ZaxxDestination.HOME.route,
                                enterTransition = { fadeIn() },
                                exitTransition = { fadeOut() }
                            ) {
                                composable(ZaxxDestination.HOME.route) {
                                    HomeScreen(
                                        language = uiState.language,
                                        featuredServices = uiState.services.filter { it.featured },
                                        featuredPortfolio = uiState.portfolioItems.filter { it.featured },
                                        onExploreServices = { navigateTo(ZaxxDestination.SERVICES) },
                                        onStartProject = { navigateTo(ZaxxDestination.CONTACT) },
                                        onOpenAiDirector = { viewModel.openAiDirector() },
                                        onExplorePortfolio = { navigateTo(ZaxxDestination.PORTFOLIO) },
                                        onExploreAbout = { navigateTo(ZaxxDestination.ABOUT) },
                                        onServiceClick = viewModel::openServiceDetail,
                                        onPortfolioClick = viewModel::openPortfolioDetail
                                    )
                                }

                                composable(ZaxxDestination.SERVICES.route) {
                                    ServicesScreen(
                                        language = uiState.language,
                                        services = uiState.services,
                                        onLearnMore = viewModel::openServiceDetail,
                                        onRequestService = { service ->
                                            viewModel.preselectServiceForInquiry(service.id)
                                            navigateTo(ZaxxDestination.CONTACT)
                                        }
                                    )
                                }

                                composable(ZaxxDestination.PORTFOLIO.route) {
                                    PortfolioScreen(
                                        language = uiState.language,
                                        selectedCategory = uiState.selectedPortfolioCategory,
                                        items = uiState.filteredPortfolioItems,
                                        onSelectCategory = viewModel::selectPortfolioCategory,
                                        onOpenDetail = viewModel::openPortfolioDetail
                                    )
                                }

                                composable(ZaxxDestination.ABOUT.route) {
                                    AboutScreen(
                                        language = uiState.language,
                                        aboutPillars = uiState.aboutPillars,
                                        processSteps = uiState.processSteps,
                                        activeProcessStep = uiState.activeProcessStep,
                                        onSelectProcessStep = viewModel::selectProcessStep,
                                        onStartProject = { navigateTo(ZaxxDestination.CONTACT) }
                                    )
                                }

                                composable(ZaxxDestination.CONTACT.route) {
                                    ContactScreen(
                                        language = uiState.language,
                                        formState = uiState.inquiryForm,
                                        services = uiState.services,
                                        projectTypes = uiState.projectTypes,
                                        budgetTiers = uiState.budgetTiers,
                                        onFullNameChange = viewModel::updateFullName,
                                        onEmailChange = viewModel::updateEmail,
                                        onPhoneChange = viewModel::updatePhone,
                                        onCompanyChange = viewModel::updateCompany,
                                        onServiceSelected = viewModel::updateSelectedService,
                                        onProjectTypeSelected = viewModel::updateProjectType,
                                        onDescriptionChange = viewModel::updateProjectDescription,
                                        onBudgetSelected = viewModel::updateBudgetTier,
                                        onDeadlineChange = viewModel::updateDesiredDeadline,
                                        onReferenceLinksChange = viewModel::updateReferenceLinks,
                                        onAdditionalNotesChange = viewModel::updateAdditionalNotes,
                                        onSubmit = viewModel::submitInquiry,
                                        onClearForm = viewModel::clearInquiryForm,
                                        onEditBrief = viewModel::editPreparedBrief,
                                        onOpenAiDirector = {
                                            viewModel.openAiDirector(
                                                initialPrompt = uiState.inquiryForm.projectDescription,
                                                preselectedServiceId = uiState.inquiryForm.selectedServiceId
                                            )
                                        },
                                        onShowMessage = { msg ->
                                            coroutineScope.launch {
                                                snackbarHostState.showSnackbar(msg)
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                uiState.selectedServiceDetail?.let { service ->
                    ServiceDetailBottomSheet(
                        service = service,
                        language = uiState.language,
                        onDismiss = viewModel::dismissServiceDetail,
                        onRequestService = { selected ->
                            viewModel.preselectServiceForInquiry(selected.id)
                            navigateTo(ZaxxDestination.CONTACT)
                        }
                    )
                }

                uiState.selectedPortfolioDetail?.let { item ->
                    PortfolioDetailBottomSheet(
                        item = item,
                        language = uiState.language,
                        onDismiss = viewModel::dismissPortfolioDetail,
                        onRequestSimilar = { selected ->
                            viewModel.preselectCategoryForPortfolioInquiry(selected)
                            navigateTo(ZaxxDestination.CONTACT)
                        }
                    )
                }

                if (uiState.isAiDirectorOpen) {
                    AiDirectorBottomSheet(
                        language = uiState.language,
                        promptInput = uiState.aiPromptInput,
                        selectedServiceId = uiState.aiSelectedServiceId,
                        services = uiState.services,
                        aiState = uiState.aiDirectorState,
                        onPromptChange = viewModel::updateAiPromptInput,
                        onServiceChange = viewModel::updateAiServiceId,
                        onGenerate = viewModel::generateAiTreatment,
                        onApplyToInquiry = {
                            if (viewModel.applyAiTreatmentToInquiry()) {
                                navigateTo(ZaxxDestination.CONTACT)
                            }
                        },
                        onDismiss = viewModel::dismissAiDirector
                    )
                }
            }
        }
    }
}
