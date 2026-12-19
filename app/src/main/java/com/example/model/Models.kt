package com.example.model

enum class AppLanguage(val code: String, val nativeLabel: String, val shortLabel: String) {
    EN("en", "English", "EN"),
    MR("mr", "मराठी", "मर"),
    HI("hi", "हिन्दी", "हिं"),
    GU("gu", "ગુજરાતી", "ગુજ");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: EN
    }
}

enum class MainTab {
    SCAN,
    SCREENSHOT,
    LIVE,
    CALLS,
    HISTORY
}

enum class TextScanMode {
    MESSAGE,
    LINK
}

enum class LiveScanMode {
    CAMERA,
    SCREEN
}

enum class ScanType {
    MESSAGE,
    SCREENSHOT,
    LINK,
    CALL,
    LIVE_SCREEN,
    LIVE_CAMERA,
    QUICK_BAR
}

enum class RiskLevel {
    SAFE,
    CAUTION,
    HIGH_RISK;

    companion object {
        fun fromScore(score: Int): RiskLevel = when {
            score >= 65 -> HIGH_RISK
            score >= 30 -> CAUTION
            else -> SAFE
        }
    }
}

enum class RedFlag {
    URGENCY_FEAR,
    OTP_PIN_REQUEST,
    BANK_KYC_IMPERSONATION,
    SUSPICIOUS_LINK,
    URL_SHORTENER,
    UNSECURED_HTTP,
    TYPOSQUATTING_DOMAIN,
    IP_OR_RISKY_TLD,
    FREE_BAIT_LOTTERY,
    PROCESSING_FEE_TRAP,
    FAKE_AUTHORITY_ARREST,
    SCREEN_SHARE_APP,
    MEDICAL_MIRACLE_CLAIM,
    FOREIGN_OR_SPOOF_NUMBER,
    UNVERIFIED_SHORT_CLAIM
}

data class ScanResult(
    val id: Long = 0L,
    val scanType: ScanType,
    val inputPreview: String,
    val callerNumber: String = "",
    val riskScore: Int,
    val riskLevel: RiskLevel,
    val triggeredFlags: List<RedFlag>,
    val isTrustedOfficial: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

data class ScamCounters(
    val highRiskExposed: Int = 0,
    val cautionFlagged: Int = 0,
    val safeVerified: Int = 0
)

data class UserSession(
    val isLoggedIn: Boolean = false,
    val fullName: String = "",
    val mobileNumber: String = ""
)
