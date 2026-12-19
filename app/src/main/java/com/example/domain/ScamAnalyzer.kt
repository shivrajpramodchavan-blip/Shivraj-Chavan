package com.example.domain

import com.example.model.RedFlag
import com.example.model.RiskLevel
import com.example.model.ScanResult
import com.example.model.ScanType
import java.net.URI

object ScamAnalyzer {

    private val urgencyKeywords = listOf(
        "urgent", "immediately", "today", "blocked", "suspend", "suspended", "deactivate",
        "within 24", "expire", "last chance", "act now", "final warning", "legal action",
        "तुरंत", "आज ही", "बंद हो जाएगा", "आखिरी मौका", "त्वरित", "आजच", "खाते बंद", "तात्काळ",
        "તાત્કાલિક", "આજે જ", "બંધ થઈ જશે"
    )

    private val otpPinKeywords = listOf(
        "otp", "cvv", "pin", "password", "passcode", "mpin", "upi pin", "atm pin",
        "share code", "verification code", "ओटीपी", "पिन", "सीवीवी", "ઓટીપી", "પિન"
    )

    private val bankKycKeywords = listOf(
        "kyc", "pan card", "aadhaar", "aadhar", "yono", "sbi", "hdfc", "icici", "axis",
        "bank account", "credit card", "debit card", "wallet blocked", "netbanking",
        "केवाईसी", "बैंक खाता", "पैन कार्ड", "बँक खाते", "केवायसी", "બેંક ખાતું", "કેવાયસી"
    )

    private val screenShareKeywords = listOf(
        "anydesk", "teamviewer", "quicksupport", "rustdesk", "screen share", "remote access",
        ".apk", "apk", "download app", "install app", "infected"
    )

    private val freeBaitLotteryKeywords = listOf(
        "free laptop", "free phone", "free recharge", "lottery", "kbc", "crore", "lakh",
        "congratulations", "winner", "won", "prize", "jackpot", "yojana", "gift voucher",
        "scratch card", "lucky draw", "मोफत", "लॉटरी", "बक्षीस", "योजना", "मुफ्त", "इनाम",
        "लाख", "करोड़", "મફત", "લોટરી", "ઇનામ"
    )

    private val processingFeeKeywords = listOf(
        "processing fee", "registration fee", "tax fee", "advance fee", "pay rs", "pay ₹",
        "courier charge", "release fee", "security deposit", "प्रोसेसिंग फी", "प्रोसेसिंग फीस",
        "शुल्क भर", "फीस जमा", "પ્રોસેસિંગ ફી"
    )

    private val fakeAuthorityKeywords = listOf(
        "police", "cbi", "ncb", "ed ", "customs", "fedex", "dhl", "drugs", "narcotics",
        "money laundering", "digital arrest", "arrest warrant", "supreme court", "cyber cell",
        "illegal parcel", "parcel seized", "drugs in parcel", "skype call", "video call statement",
        "पोलिस", "डिजिटल अरेस्ट", "पुलिस", "वारंट", "सीबीआई", "પોલીસ", "ડિજિટલ અરેસ્ટ"
    )

    private val healthMiracleKeywords = listOf(
        "100% cure", "cure diabetes", "miracle", "7 days", "overnight", "doctors hate",
        "guaranteed weight", "90% off", "limited stock", "herbal cure", "cancer cure",
        "७ दिवसात", "100% इलाज", "चमत्कारी", "गारंटी", "ચમત્કારિક", "100% ઈલાજ", "ગેરંટી"
    )

    private val shortenerDomains = listOf(
        "bit.ly", "tinyurl.com", "t.co", "rb.gy", "cutt.ly", "is.gd", "goo.gl",
        "ow.ly", "shorturl.at", "tiny.cc", "rebrand.ly"
    )

    private val riskyTlds = listOf(
        ".xyz", ".tk", ".top", ".click", ".gq", ".ml", ".cf", ".ga", ".buzz", ".loan", ".work", ".vip"
    )

    private val lookalikePatterns = listOf(
        "amaz0n", "paypa1", "g00gle", "faceb00k", "sbi-kyc", "yono-sbi", "hdfc-kyc",
        "icici-verify", "gpay-reward", "phonepe-gift", "paytm-kyc", "pm-laptop",
        "free-laptop", "kbc-win", "prize-claim", "verify-account", "kyc-update",
        "parcel-customs", "india-post-track"
    )

    private val trustedDomains = listOf(
        "cybercrime.gov.in", "onlinesbi.sbi", "sbi.co.in", "rbi.org.in", "gov.in",
        "nic.in", "uidai.gov.in", "incometax.gov.in", "mahavitaran.in", "mahadiscom.in"
    )

    private val safeRoutineKeywords = listOf(
        "electricity bill", "due on", "prepaid order", "prepaid parcel", "at the gate", "delivery agent",
        "bluedart", "delhivery", "scheduled", "reminder", "official portal", "receipt",
        "वीज बिल", "बिजली बिल", "डिलिव्हरी", "डिलीवरी"
    )

    private val riskyCountryCodes = listOf("+92", "+234", "+254", "+880", "+44", "+1")

    fun analyzeMessage(text: String, scanType: ScanType = ScanType.MESSAGE): ScanResult {
        val clean = text.trim()
        val lower = clean.lowercase()
        val flags = linkedSetOf<RedFlag>()
        var score = 4

        val explicitlyNoOtp = lower.contains("no otp") ||
            lower.contains("otp not needed") ||
            lower.contains("without otp") ||
            lower.contains("otp ची गरज नाही") ||
            lower.contains("otp की आवश्यकता नहीं")

        val hasUrgency = urgencyKeywords.any { lower.contains(it) }
        val hasOtp = !explicitlyNoOtp && otpPinKeywords.any { lower.contains(it) }
        val hasBankKyc = bankKycKeywords.any { lower.contains(it) }
        val hasScreenShare = screenShareKeywords.any { lower.contains(it) }
        val hasFreeBait = freeBaitLotteryKeywords.any { lower.contains(it) }
        val hasFeeTrap = processingFeeKeywords.any { lower.contains(it) }
        val hasAuthority = fakeAuthorityKeywords.any { lower.contains(it) }
        val hasHealthMiracle = healthMiracleKeywords.any { lower.contains(it) }

        if (hasUrgency) {
            flags.add(RedFlag.URGENCY_FEAR)
            score += 24
        }
        if (hasOtp) {
            flags.add(RedFlag.OTP_PIN_REQUEST)
            score += 32
        }
        if (hasBankKyc) {
            flags.add(RedFlag.BANK_KYC_IMPERSONATION)
            score += 22
        }
        if (hasScreenShare) {
            flags.add(RedFlag.SCREEN_SHARE_APP)
            score += 35
        }
        if (hasFreeBait) {
            flags.add(RedFlag.FREE_BAIT_LOTTERY)
            score += 34
        }
        if (hasFeeTrap) {
            flags.add(RedFlag.PROCESSING_FEE_TRAP)
            score += 30
        }
        if (hasAuthority) {
            flags.add(RedFlag.FAKE_AUTHORITY_ARREST)
            score += 40
        }
        if (hasHealthMiracle) {
            flags.add(RedFlag.MEDICAL_MIRACLE_CLAIM)
            score += 38
        }

        // Check embedded URLs inside text
        val urlRegex = Regex("""(https?://\S+|www\.\S+|(?:bit\.ly|tinyurl\.com|rb\.gy|cutt\.ly)/\S+)""", RegexOption.IGNORE_CASE)
        val urls = urlRegex.findAll(clean).map { it.value }.toList()
        var hasTrustedUrl = false
        for (url in urls) {
            val urlAnalysis = evaluateUrlSignals(url)
            flags.addAll(urlAnalysis.first)
            score += urlAnalysis.second
            if (urlAnalysis.third) hasTrustedUrl = true
        }

        // Combo boost when multiple scam vectors appear together
        if (hasBankKyc && (hasUrgency || hasOtp || urls.isNotEmpty())) score += 16
        if (hasFreeBait && (hasFeeTrap || urls.isNotEmpty())) score += 14
        if (hasHealthMiracle && (lower.contains("90%") || lower.contains("order now") || lower.contains("free"))) score += 14

        // Safe routine dampening if no high-severity red flags exist
        val hasSafeRoutine = safeRoutineKeywords.any { lower.contains(it) }
        val isTrusted = (hasTrustedUrl || hasSafeRoutine) &&
            !hasOtp && !hasScreenShare && !hasAuthority && !hasFreeBait && !hasHealthMiracle &&
            flags.none { it == RedFlag.SUSPICIOUS_LINK || it == RedFlag.URL_SHORTENER || it == RedFlag.TYPOSQUATTING_DOMAIN }

        if (isTrusted) {
            flags.clear()
            score = if (hasTrustedUrl) 8 else 12
        } else if (flags.isEmpty() && clean.length in 1..25 && lower.contains("http")) {
            flags.add(RedFlag.UNVERIFIED_SHORT_CLAIM)
            score = 32
        }

        val finalScore = score.coerceIn(4, 99)
        return ScanResult(
            scanType = scanType,
            inputPreview = clean.take(180),
            riskScore = finalScore,
            riskLevel = RiskLevel.fromScore(finalScore),
            triggeredFlags = flags.toList(),
            isTrustedOfficial = isTrusted
        )
    }

    fun analyzeUrl(rawUrl: String): ScanResult {
        val clean = rawUrl.trim()
        val (flags, rawScore, isTrusted) = evaluateUrlSignals(clean)
        val finalScore = if (isTrusted) 6 else rawScore.coerceIn(6, 98)
        return ScanResult(
            scanType = ScanType.LINK,
            inputPreview = clean.take(180),
            riskScore = finalScore,
            riskLevel = RiskLevel.fromScore(finalScore),
            triggeredFlags = flags.toList(),
            isTrustedOfficial = isTrusted
        )
    }

    fun analyzeCall(countryCode: String, phoneNumber: String, callerSaid: String): ScanResult {
        val code = countryCode.trim().ifEmpty { "+91" }
        val digits = phoneNumber.filter { it.isDigit() }
        val fullNumber = "$code ${phoneNumber.trim()}".trim()
        val base = analyzeMessage(callerSaid, ScanType.CALL)
        val flags = base.triggeredFlags.toMutableSet()
        var score = base.riskScore
        var isTrusted = base.isTrustedOfficial

        val isForeignClaimingLocal = riskyCountryCodes.contains(code) &&
            (code != "+91") &&
            (callerSaid.lowercase().contains("police") ||
                callerSaid.lowercase().contains("bank") ||
                callerSaid.lowercase().contains("kbc") ||
                callerSaid.lowercase().contains("customs") ||
                callerSaid.lowercase().contains("cbi") ||
                callerSaid.lowercase().contains("lottery") ||
                callerSaid.lowercase().contains("rbi"))

        val hasSuspiciousPatternDigits = digits.length >= 6 &&
            (digits.toSet().size <= 2 || digits.startsWith("140") || digits.startsWith("000"))

        if (isForeignClaimingLocal || hasSuspiciousPatternDigits || (code != "+91" && code != "+1" && flags.isNotEmpty())) {
            flags.add(RedFlag.FOREIGN_OR_SPOOF_NUMBER)
            score += 22
            isTrusted = false
        }

        if (callerSaid.lowercase().contains("no otp") ||
            (callerSaid.lowercase().contains("courier") && !callerSaid.lowercase().contains("fee") && !callerSaid.lowercase().contains("drugs") && !callerSaid.lowercase().contains("customs"))
        ) {
            if (flags.isEmpty()) {
                score = 10
                isTrusted = true
            }
        }

        val finalScore = if (isTrusted) 10 else score.coerceIn(8, 99)
        return ScanResult(
            scanType = ScanType.CALL,
            inputPreview = callerSaid.trim().ifEmpty { fullNumber }.take(180),
            callerNumber = fullNumber,
            riskScore = finalScore,
            riskLevel = RiskLevel.fromScore(finalScore),
            triggeredFlags = flags.toList(),
            isTrustedOfficial = isTrusted
        )
    }

    private fun evaluateUrlSignals(rawUrl: String): Triple<Set<RedFlag>, Int, Boolean> {
        val clean = rawUrl.trim()
        val lower = clean.lowercase()
        val normalized = if (lower.startsWith("http://") || lower.startsWith("https://")) clean else "https://$clean"
        val flags = linkedSetOf<RedFlag>()
        var score = 6

        val host = try {
            URI(normalized).host?.lowercase().orEmpty()
        } catch (_: Exception) {
            lower.substringAfter("://").substringBefore("/")
        }

        val isTrustedDomain = trustedDomains.any { domain ->
            host == domain || host.endsWith(".$domain")
        }

        if (lower.startsWith("http://")) {
            flags.add(RedFlag.UNSECURED_HTTP)
            score += 24
        }

        if (shortenerDomains.any { host == it || lower.contains("$it/") }) {
            flags.add(RedFlag.URL_SHORTENER)
            flags.add(RedFlag.SUSPICIOUS_LINK)
            score += 38
        }

        if (Regex("""^\d{1,3}(\.\d{1,3}){3}$""").matches(host) || riskyTlds.any { host.endsWith(it) }) {
            flags.add(RedFlag.IP_OR_RISKY_TLD)
            flags.add(RedFlag.SUSPICIOUS_LINK)
            score += 34
        }

        if (lookalikePatterns.any { lower.contains(it) }) {
            flags.add(RedFlag.TYPOSQUATTING_DOMAIN)
            flags.add(RedFlag.SUSPICIOUS_LINK)
            score += 42
        }

        if (lower.contains("@") || host.count { it == '-' } >= 2 || host.count { it == '.' } >= 4) {
            flags.add(RedFlag.SUSPICIOUS_LINK)
            score += 20
        }

        if (listOf("otp=", "kyc=", "verify=", "claim=", "prize=", "urgent", "login-").any { lower.contains(it) }) {
            flags.add(RedFlag.BANK_KYC_IMPERSONATION)
            score += 22
        }

        val trustedClean = isTrustedDomain &&
            !lower.startsWith("http://") &&
            flags.isEmpty()

        if (trustedClean) {
            return Triple(emptySet(), 6, true)
        }

        return Triple(flags, score, false)
    }
}
