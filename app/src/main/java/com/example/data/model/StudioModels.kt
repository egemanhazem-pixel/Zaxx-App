package com.example.data.model

import androidx.annotation.DrawableRes

enum class AppLanguage(val code: String) {
    EN("en"),
    AR("ar")
}

data class LocalizedText(
    val en: String,
    val ar: String
) {
    fun get(language: AppLanguage): String = if (language == AppLanguage.AR) ar else en
}

enum class ZaxxDestination(val route: String) {
    HOME("home"),
    SERVICES("services"),
    PORTFOLIO("portfolio"),
    ABOUT("about"),
    CONTACT("contact")
}

enum class ServiceIconKey {
    VIDEO_EDITING,
    MOTION_GRAPHICS,
    CINEMATIC_PRODUCTION,
    AI_CREATION,
    COMMERCIAL_ADS,
    GRAPHIC_DESIGN,
    SOCIAL_MEDIA,
    WEB_EXPERIENCE,
    CREATIVE_CONSULTING
}

data class ServiceItem(
    val id: String,
    val number: String,
    val title: LocalizedText,
    val shortDescription: LocalizedText,
    val fullDescription: LocalizedText,
    val deliverables: List<LocalizedText>,
    val idealFor: LocalizedText,
    val estimatedTurnaround: LocalizedText,
    @DrawableRes val imageRes: Int,
    val iconKey: ServiceIconKey,
    val featured: Boolean = false
)

enum class PortfolioCategory(val id: String, val label: LocalizedText) {
    ALL("all", LocalizedText("All Works", "جميع الأعمال")),
    VIDEO_FILM("video_film", LocalizedText("Cinema & Film", "سينما وإنتاج فيديو")),
    MOTION_3D("motion_3d", LocalizedText("Motion & 3D", "موشن وثري دي")),
    AI_VISUALS("ai_visuals", LocalizedText("AI Visuals", "مرئيات الذكاء الاصطناعي")),
    BRAND_WEB("brand_web", LocalizedText("Brand & Web", "هوية وتجارب رقمية")),
    SOCIAL_ADS("social_ads", LocalizedText("Commercial & Social", "إعلانات وتواصل"))
}

data class PortfolioItem(
    val id: String,
    val title: LocalizedText,
    val category: PortfolioCategory,
    val formatTag: LocalizedText,
    val shortDescription: LocalizedText,
    val fullDescription: LocalizedText,
    val clientField: LocalizedText?,
    val productionCredits: LocalizedText?,
    val durationLabel: String,
    @DrawableRes val imageRes: Int,
    val isSamplePlaceholder: Boolean = true,
    val featured: Boolean = false
)

data class ProcessStep(
    val stepNumber: Int,
    val code: String,
    val title: LocalizedText,
    val summary: LocalizedText,
    val details: LocalizedText,
    val deliverables: List<LocalizedText>
)

data class AboutPillar(
    val id: String,
    val title: LocalizedText,
    val body: LocalizedText
)

enum class InquiryField {
    FULL_NAME,
    EMAIL,
    SERVICE_REQUIRED,
    PROJECT_TYPE,
    PROJECT_DESCRIPTION,
    ESTIMATED_BUDGET
}

data class SelectableOption(
    val id: String,
    val label: LocalizedText
)

enum class EndpointStatus {
    NOT_CONNECTED,
    CONNECTED
}

data class PreparedInquiryResult(
    val referenceId: String,
    val formattedBrief: String,
    val endpointStatus: EndpointStatus
)

data class InquiryFormState(
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val company: String = "",
    val selectedServiceId: String = "",
    val projectTypeId: String = "",
    val projectDescription: String = "",
    val budgetTierId: String = "",
    val desiredDeadline: String = "",
    val referenceLinks: String = "",
    val additionalNotes: String = "",
    val fieldErrors: Map<InquiryField, LocalizedText> = emptyMap(),
    val isPreparing: Boolean = false,
    val submissionError: LocalizedText? = null,
    val preparedResult: PreparedInquiryResult? = null
)
