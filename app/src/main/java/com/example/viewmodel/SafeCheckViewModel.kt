package com.example.viewmodel

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.SafeCheckDatabase
import com.example.data.ScanHistoryRepository
import com.example.data.SessionPreferencesRepository
import com.example.domain.ScamAnalyzer
import com.example.model.AppLanguage
import com.example.model.LiveScanMode
import com.example.model.MainTab
import com.example.model.RiskLevel
import com.example.model.ScamCounters
import com.example.model.ScanResult
import com.example.model.ScanType
import com.example.model.TextScanMode
import com.example.model.UserSession
import com.example.util.DemoSamples
import com.example.util.OcrHelper
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SafeCheckUiState(
    val activeTab: MainTab = MainTab.SCAN,
    val textScanMode: TextScanMode = TextScanMode.MESSAGE,
    val liveScanMode: LiveScanMode = LiveScanMode.CAMERA,
    // Login form state (Full Name + 10-Digit Mobile)
    val fullNameInput: String = "",
    val mobileInput: String = "",
    val otpStepActive: Boolean = false,
    val otpInput: String = "",
    val loginError: String? = null,
    // Message & Link Scanner inputs
    val messageInput: String = "",
    val linkInput: String = "",
    // Screenshot / Photo OCR inputs
    val ocrImageUri: Uri? = null,
    val ocrBitmapPreview: Bitmap? = null,
    val ocrExtractedText: String = "",
    val ocrInProgress: Boolean = false,
    val ocrUsedFallback: Boolean = false,
    // Live Camera & Live Screen
    val liveCameraActive: Boolean = false,
    val liveCameraDetectedText: String = "",
    val liveCameraResult: ScanResult? = null,
    val liveScreenWatchActive: Boolean = false,
    val liveScreenInput: String = "",
    val liveScreenFeedResult: ScanResult? = null,
    // Call Shield
    val callCountryCode: String = "+91",
    val callPhoneNumber: String = "",
    val callTranscript: String = "",
    // Results
    val activeResult: ScanResult? = null,
    val inspectedHistoryResult: ScanResult? = null,
    // Floating Quick-Check Bar
    val quickBarEnabled: Boolean = false,
    val quickBarInput: String = "",
    val quickBarResult: ScanResult? = null,
    // Feedback snackbar
    val feedbackMessage: String? = null
)

class SafeCheckViewModel(application: Application) : AndroidViewModel(application) {

    private val database = SafeCheckDatabase.getInstance(application)
    private val historyRepo = ScanHistoryRepository(database.scanHistoryDao())
    private val sessionRepo = SessionPreferencesRepository(application)

    private var liveScreenStreamJob: Job? = null
    private var lastLiveCameraTextAnalyzed: String = ""
    private var lastLiveCameraSavedAt: Long = 0L

    val userSession: StateFlow<UserSession> = sessionRepo.userSession.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserSession()
    )

    val appLanguage: StateFlow<AppLanguage> = sessionRepo.appLanguage.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AppLanguage.EN
    )

    val scanHistory: StateFlow<List<ScanResult>> = historyRepo.history.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val scamCounters: StateFlow<ScamCounters> = scanHistory.map { items ->
        ScamCounters(
            highRiskExposed = items.count { it.riskLevel == RiskLevel.HIGH_RISK },
            cautionFlagged = items.count { it.riskLevel == RiskLevel.CAUTION },
            safeVerified = items.count { it.riskLevel == RiskLevel.SAFE }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ScamCounters()
    )

    private val _uiState = MutableStateFlow(SafeCheckUiState())
    val uiState: StateFlow<SafeCheckUiState> = _uiState.asStateFlow()

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            sessionRepo.setLanguage(language)
        }
    }

    fun selectTab(tab: MainTab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun selectTextScanMode(mode: TextScanMode) {
        _uiState.update { it.copy(textScanMode = mode) }
    }

    fun selectLiveScanMode(mode: LiveScanMode) {
        _uiState.update { it.copy(liveScanMode = mode) }
    }

    // --- Name + Mobile Login Actions ---
    fun updateFullNameInput(value: String) {
        _uiState.update { it.copy(fullNameInput = value, loginError = null) }
    }

    fun updateMobileInput(value: String) {
        val sanitized = value.filter { it.isDigit() }.take(10)
        _uiState.update { it.copy(mobileInput = sanitized, loginError = null) }
    }

    fun requestDemoOtp(invalidNameMsg: String, invalidMobileMsg: String) {
        val state = _uiState.value
        if (state.fullNameInput.trim().length < 2) {
            _uiState.update { it.copy(loginError = invalidNameMsg) }
            return
        }
        if (state.mobileInput.length != 10 || !state.mobileInput.all { it.isDigit() }) {
            _uiState.update { it.copy(loginError = invalidMobileMsg) }
            return
        }
        _uiState.update { it.copy(otpStepActive = true, otpInput = "", loginError = null) }
    }

    fun updateOtpInput(value: String) {
        _uiState.update {
            it.copy(otpInput = value.filter { ch -> ch.isDigit() }.take(4), loginError = null)
        }
    }

    fun fillDemoOtp() {
        _uiState.update { it.copy(otpInput = "1234", loginError = null) }
    }

    fun resetOtpStep() {
        _uiState.update { it.copy(otpStepActive = false, otpInput = "", loginError = null) }
    }

    fun verifyOtpAndLogin(invalidOtpMsg: String) {
        val state = _uiState.value
        if (state.otpInput != "1234") {
            _uiState.update { it.copy(loginError = invalidOtpMsg) }
            return
        }
        val cleanName = state.fullNameInput.trim()
        val formattedMobile = "+91 ${state.mobileInput}"
        viewModelScope.launch {
            sessionRepo.saveSession(cleanName, formattedMobile)
            _uiState.update {
                it.copy(otpStepActive = false, otpInput = "", loginError = null)
            }
        }
    }

    fun logout() {
        stopLiveScreenWatch()
        viewModelScope.launch {
            sessionRepo.clearSession()
            _uiState.update {
                it.copy(
                    activeTab = MainTab.SCAN,
                    activeResult = null,
                    liveCameraActive = false,
                    liveScreenWatchActive = false,
                    quickBarEnabled = false,
                    quickBarResult = null
                )
            }
        }
    }

    // --- Message Scanner ---
    fun updateMessageInput(text: String) {
        _uiState.update { it.copy(messageInput = text) }
    }

    fun scanMessage(emptyWarning: String) {
        val text = _uiState.value.messageInput.trim()
        if (text.isEmpty()) {
            showFeedback(emptyWarning)
            return
        }
        val result = ScamAnalyzer.analyzeMessage(text, ScanType.MESSAGE)
        saveAndPublishResult(result)
    }

    // --- Screenshot / Camera Snap OCR Scanner ---
    fun onScreenshotPicked(uri: Uri) {
        _uiState.update {
            it.copy(
                ocrImageUri = uri,
                ocrBitmapPreview = null,
                ocrInProgress = true,
                ocrUsedFallback = false
            )
        }
        viewModelScope.launch {
            val extraction = OcrHelper.extractTextFromUri(getApplication(), uri)
            _uiState.update {
                it.copy(
                    ocrExtractedText = extraction.text,
                    ocrInProgress = false,
                    ocrUsedFallback = extraction.usedFallback
                )
            }
        }
    }

    fun onPhotoCapturedForOcr(bitmap: Bitmap) {
        _uiState.update {
            it.copy(
                ocrImageUri = null,
                ocrBitmapPreview = bitmap,
                ocrInProgress = true,
                ocrUsedFallback = false
            )
        }
        viewModelScope.launch {
            val extraction = OcrHelper.extractTextFromBitmap(bitmap)
            _uiState.update {
                it.copy(
                    ocrExtractedText = extraction.text,
                    ocrInProgress = false,
                    ocrUsedFallback = extraction.usedFallback
                )
            }
        }
    }

    fun loadSampleScamScreenshot() {
        val bitmap = OcrHelper.createSampleScamScreenshotBitmap()
        _uiState.update {
            it.copy(
                ocrImageUri = null,
                ocrBitmapPreview = bitmap,
                ocrInProgress = true,
                ocrUsedFallback = false
            )
        }
        viewModelScope.launch {
            val extraction = OcrHelper.extractTextFromSampleBitmap(bitmap)
            _uiState.update {
                it.copy(
                    ocrExtractedText = extraction.text,
                    ocrInProgress = false,
                    ocrUsedFallback = extraction.usedFallback
                )
            }
        }
    }

    fun updateOcrExtractedText(text: String) {
        _uiState.update { it.copy(ocrExtractedText = text) }
    }

    fun scanExtractedOcrText(emptyWarning: String) {
        val text = _uiState.value.ocrExtractedText.trim()
        if (text.isEmpty()) {
            showFeedback(emptyWarning)
            return
        }
        val result = ScamAnalyzer.analyzeMessage(text, ScanType.SCREENSHOT)
        saveAndPublishResult(result)
    }

    // --- Link Scanner ---
    fun updateLinkInput(url: String) {
        _uiState.update { it.copy(linkInput = url) }
    }

    fun scanLink(emptyWarning: String) {
        val url = _uiState.value.linkInput.trim()
        if (url.isEmpty()) {
            showFeedback(emptyWarning)
            return
        }
        val result = ScamAnalyzer.analyzeUrl(url)
        saveAndPublishResult(result)
    }

    // --- Live Camera Scanner ---
    fun setLiveCameraActive(active: Boolean) {
        _uiState.update {
            it.copy(
                liveCameraActive = active,
                liveCameraDetectedText = if (!active) "" else it.liveCameraDetectedText
            )
        }
    }

    fun onLiveCameraTextFrame(text: String) {
        val clean = text.trim()
        if (clean.length < 8) return
        val now = System.currentTimeMillis()
        if (clean == lastLiveCameraTextAnalyzed && (now - lastLiveCameraSavedAt) < 4000L) {
            return
        }
        lastLiveCameraTextAnalyzed = clean
        val result = ScamAnalyzer.analyzeMessage(clean, ScanType.LIVE_CAMERA)
        _uiState.update {
            it.copy(
                liveCameraDetectedText = clean,
                liveCameraResult = result
            )
        }
        if ((now - lastLiveCameraSavedAt) >= 4500L) {
            lastLiveCameraSavedAt = now
            viewModelScope.launch {
                historyRepo.saveResult(result)
            }
        }
    }

    fun testLiveCameraDemoFeed(language: AppLanguage) {
        val sample = DemoSamples.messageKyc(language)
        val result = ScamAnalyzer.analyzeMessage(sample, ScanType.LIVE_CAMERA)
        _uiState.update {
            it.copy(
                liveCameraDetectedText = sample,
                liveCameraResult = result
            )
        }
        viewModelScope.launch {
            historyRepo.saveResult(result)
        }
    }

    // --- Live Screen Shield ---
    fun startLiveScreenWatch(language: AppLanguage) {
        stopLiveScreenWatch()
        _uiState.update { it.copy(liveScreenWatchActive = true) }
        val samples = DemoSamples.liveScreenFeedSamples(language)
        liveScreenStreamJob = viewModelScope.launch {
            var idx = 0
            while (true) {
                val sample = samples[idx % samples.size]
                val result = ScamAnalyzer.analyzeMessage(sample, ScanType.LIVE_SCREEN)
                val saved = historyRepo.saveResult(result)
                _uiState.update {
                    it.copy(
                        liveScreenInput = sample,
                        liveScreenFeedResult = saved
                    )
                }
                idx++
                delay(3800L)
            }
        }
    }

    fun stopLiveScreenWatch() {
        liveScreenStreamJob?.cancel()
        liveScreenStreamJob = null
        _uiState.update { it.copy(liveScreenWatchActive = false) }
    }

    fun updateLiveScreenInput(text: String) {
        _uiState.update { it.copy(liveScreenInput = text) }
    }

    fun scanLiveScreenText(emptyWarning: String) {
        val text = _uiState.value.liveScreenInput.trim()
        if (text.isEmpty()) {
            showFeedback(emptyWarning)
            return
        }
        val result = ScamAnalyzer.analyzeMessage(text, ScanType.LIVE_SCREEN)
        viewModelScope.launch {
            val saved = historyRepo.saveResult(result)
            _uiState.update { it.copy(liveScreenFeedResult = saved) }
        }
    }

    // --- Call Shield ---
    fun updateCallCountryCode(code: String) {
        _uiState.update { it.copy(callCountryCode = code) }
    }

    fun updateCallPhoneNumber(number: String) {
        _uiState.update { it.copy(callPhoneNumber = number.filter { c -> c.isDigit() || c == '-' || c == ' ' }.take(15)) }
    }

    fun updateCallTranscript(text: String) {
        _uiState.update { it.copy(callTranscript = text) }
    }

    fun loadDemoCall(code: String, phone: String, transcript: String) {
        _uiState.update {
            it.copy(
                callCountryCode = code,
                callPhoneNumber = phone,
                callTranscript = transcript
            )
        }
    }

    fun scanCall(emptyWarning: String) {
        val state = _uiState.value
        if (state.callTranscript.isBlank() && state.callPhoneNumber.isBlank()) {
            showFeedback(emptyWarning)
            return
        }
        val result = ScamAnalyzer.analyzeCall(
            countryCode = state.callCountryCode,
            phoneNumber = state.callPhoneNumber,
            callerSaid = state.callTranscript
        )
        saveAndPublishResult(result)
    }

    // --- Floating Quick-Check Bar ---
    fun toggleQuickBar(enabled: Boolean) {
        _uiState.update { it.copy(quickBarEnabled = enabled) }
    }

    fun updateQuickBarInput(text: String) {
        _uiState.update { it.copy(quickBarInput = text) }
    }

    fun runQuickBarCheck(emptyWarning: String) {
        val text = _uiState.value.quickBarInput.trim()
        if (text.isEmpty()) {
            showFeedback(emptyWarning)
            return
        }
        val looksLikeUrl = text.startsWith("http", ignoreCase = true) ||
            text.contains("bit.ly", ignoreCase = true) ||
            text.contains("tinyurl", ignoreCase = true) ||
            (text.contains(".") && !text.contains(" "))
        val rawResult = if (looksLikeUrl) {
            ScamAnalyzer.analyzeUrl(text).copy(scanType = ScanType.QUICK_BAR)
        } else {
            ScamAnalyzer.analyzeMessage(text, ScanType.QUICK_BAR)
        }
        viewModelScope.launch {
            val saved = historyRepo.saveResult(rawResult)
            _uiState.update { it.copy(quickBarResult = saved) }
        }
    }

    fun openQuickBarDetails() {
        _uiState.value.quickBarResult?.let { result ->
            _uiState.update { it.copy(inspectedHistoryResult = result) }
        }
    }

    // --- History & Modals ---
    fun inspectHistoryItem(item: ScanResult) {
        _uiState.update { it.copy(inspectedHistoryResult = item) }
    }

    fun dismissInspectedResult() {
        _uiState.update { it.copy(inspectedHistoryResult = null) }
    }

    fun deleteHistoryItem(id: Long) {
        viewModelScope.launch {
            historyRepo.deleteById(id)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            historyRepo.clearAll()
        }
    }

    fun showFeedback(message: String) {
        _uiState.update { it.copy(feedbackMessage = message) }
    }

    fun clearFeedback() {
        _uiState.update { it.copy(feedbackMessage = null) }
    }

    private fun saveAndPublishResult(result: ScanResult) {
        viewModelScope.launch {
            val saved = historyRepo.saveResult(result)
            _uiState.update { it.copy(activeResult = saved) }
        }
    }

    override fun onCleared() {
        super.onCleared()
        liveScreenStreamJob?.cancel()
    }
}
