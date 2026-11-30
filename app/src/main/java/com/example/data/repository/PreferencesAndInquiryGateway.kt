package com.example.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppLanguage
import com.example.data.model.EndpointStatus
import com.example.data.model.InquiryFormState
import com.example.data.model.PreparedInquiryResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

private val Context.zaxxPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "zaxx_studio_prefs")

class LanguagePreferencesRepository(private val context: Context) {
    private val languageKey = stringPreferencesKey("app_language")
    private val musicEnabledKey = booleanPreferencesKey("background_music_enabled")

    val languageFlow: Flow<AppLanguage> = context.zaxxPrefsDataStore.data.map { prefs ->
        when (prefs[languageKey]) {
            AppLanguage.AR.code -> AppLanguage.AR
            else -> AppLanguage.EN
        }
    }

    val musicEnabledFlow: Flow<Boolean> = context.zaxxPrefsDataStore.data.map { prefs ->
        prefs[musicEnabledKey] ?: true
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.zaxxPrefsDataStore.edit { prefs ->
            prefs[languageKey] = language.code
        }
    }

    suspend fun setMusicEnabled(enabled: Boolean) {
        context.zaxxPrefsDataStore.edit { prefs ->
            prefs[musicEnabledKey] = enabled
        }
    }
}

/**
 * Abstraction prepared for future backend / email service integration.
 * Swap [LocalPreparedInquiryGateway] with a Retrofit, Firebase Function, or SMTP gateway once connected.
 */
interface ProjectInquiryGateway {
    suspend fun prepareOrSubmit(
        form: InquiryFormState,
        serviceLabel: String,
        projectTypeLabel: String,
        budgetLabel: String,
        language: AppLanguage
    ): PreparedInquiryResult
}

class LocalPreparedInquiryGateway : ProjectInquiryGateway {
    override suspend fun prepareOrSubmit(
        form: InquiryFormState,
        serviceLabel: String,
        projectTypeLabel: String,
        budgetLabel: String,
        language: AppLanguage
    ): PreparedInquiryResult {
        delay(280)
        val shortRef = "ZX-${UUID.randomUUID().toString().take(6).uppercase()}"
        val brief = buildString {
            if (language == AppLanguage.AR) {
                appendLine("=== ملخص طلب مشروع — زاكس ستوديو ===")
                appendLine("المرجع المحلي: $shortRef")
                appendLine("الحالة: تم التجهيز محلياً (لا يوجد خادم إرسال متصل)")
                appendLine("الاسم الكامل: ${form.fullName.trim()}")
                appendLine("البريد الإلكتروني: ${form.email.trim()}")
                if (form.phone.isNotBlank()) appendLine("رقم الهاتف: ${form.phone.trim()}")
                if (form.company.isNotBlank()) appendLine("الشركة / العلامة: ${form.company.trim()}")
                appendLine("الخدمة المطلوبة: $serviceLabel")
                appendLine("نوع المشروع: $projectTypeLabel")
                appendLine("الميزانية التقديرية: $budgetLabel")
                if (form.desiredDeadline.isNotBlank()) appendLine("الموعد المستهدف: ${form.desiredDeadline.trim()}")
                appendLine("وصف المشروع:")
                appendLine(form.projectDescription.trim())
                if (form.referenceLinks.isNotBlank()) appendLine("روابط مرجعية: ${form.referenceLinks.trim()}")
                if (form.additionalNotes.isNotBlank()) appendLine("ملاحظات إضافية: ${form.additionalNotes.trim()}")
            } else {
                appendLine("=== ZAXX STUDIO — PROJECT BRIEF ===")
                appendLine("Local Reference: $shortRef")
                appendLine("Endpoint Status: Prepared Locally (No live backend connected)")
                appendLine("Full Name: ${form.fullName.trim()}")
                appendLine("Email Address: ${form.email.trim()}")
                if (form.phone.isNotBlank()) appendLine("Phone Number: ${form.phone.trim()}")
                if (form.company.isNotBlank()) appendLine("Company / Brand: ${form.company.trim()}")
                appendLine("Service Required: $serviceLabel")
                appendLine("Project Type: $projectTypeLabel")
                appendLine("Estimated Budget: $budgetLabel")
                if (form.desiredDeadline.isNotBlank()) appendLine("Desired Deadline: ${form.desiredDeadline.trim()}")
                appendLine("Project Description:")
                appendLine(form.projectDescription.trim())
                if (form.referenceLinks.isNotBlank()) appendLine("Reference Links: ${form.referenceLinks.trim()}")
                if (form.additionalNotes.isNotBlank()) appendLine("Additional Notes: ${form.additionalNotes.trim()}")
            }
        }
        return PreparedInquiryResult(
            referenceId = shortRef,
            formattedBrief = brief,
            endpointStatus = EndpointStatus.NOT_CONNECTED
        )
    }
}
