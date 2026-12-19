package com.example.i18n

import com.example.model.AppLanguage
import com.example.model.RedFlag
import com.example.model.RiskLevel
import com.example.model.ScanType

data class AppStrings(
    val appName: String,
    val exhibitionTagline: String,
    val loginTitle: String,
    val loginSubtitle: String,
    val fullNameLabel: String,
    val fullNamePlaceholder: String,
    val mobileLabel: String,
    val mobileHint: String,
    val sendOtpBtn: String,
    val otpTitle: String,
    val otpSubtitle: String,
    val otpHint: String,
    val demoOtpChip: String,
    val verifyLoginBtn: String,
    val changeIdentityBtn: String,
    val invalidNameError: String,
    val invalidMobileError: String,
    val invalidOtpError: String,
    val logoutBtn: String,
    val quickBarToggle: String,
    // 3 Scam Exposure Counters
    val counterExposedTitle: String,
    val counterCautionTitle: String,
    val counterSafeTitle: String,
    // Bottom Navigation
    val navScan: String,
    val navScreenshot: String,
    val navLive: String,
    val navCalls: String,
    val navHistory: String,
    // Segmented sub-tabs
    val modeMessageTab: String,
    val modeLinkTab: String,
    val modeLiveCameraTab: String,
    val modeLiveScreenTab: String,
    // Common buttons
    val pasteBtn: String,
    val clearBtn: String,
    val voiceBtn: String,
    val listeningLabel: String,
    val scanNowBtn: String,
    val quickDemosTitle: String,
    // Message screen
    val msgTitle: String,
    val msgSubtitle: String,
    val msgInputLabel: String,
    val msgInputPlaceholder: String,
    val demoKycLabel: String,
    val demoLaptopLabel: String,
    val demoHealthLabel: String,
    val demoSafeMsgLabel: String,
    // Screenshot OCR screen
    val ocrTitle: String,
    val ocrSubtitle: String,
    val pickScreenshotBtn: String,
    val capturePhotoBtn: String,
    val trySampleScreenshotBtn: String,
    val ocrExtracting: String,
    val ocrPreviewTitle: String,
    val ocrEmptyHint: String,
    val ocrExtractedLabel: String,
    val ocrScanExtractedBtn: String,
    val ocrFallbackNotice: String,
    // Link scanner screen
    val linkTitle: String,
    val linkSubtitle: String,
    val linkInputLabel: String,
    val linkInputPlaceholder: String,
    val demoPhishShortLabel: String,
    val demoLookalikeLabel: String,
    val demoOfficialCyberLabel: String,
    val demoOfficialBankLabel: String,
    // Live Camera & Live Screen
    val liveCamTitle: String,
    val liveCamSubtitle: String,
    val liveCamStartBtn: String,
    val liveCamStopBtn: String,
    val liveCamPermissionHint: String,
    val liveCamDetectedLabel: String,
    val liveCamDemoBtn: String,
    val liveScreenTitle: String,
    val liveScreenSubtitle: String,
    val liveScreenStartBtn: String,
    val liveScreenStopBtn: String,
    val liveScreenPasteAnalyzeBtn: String,
    val liveScreenCaptureInputLabel: String,
    val liveScreenCaptureInputHint: String,
    val liveScreenWaitingText: String,
    // Call shield screen
    val callTitle: String,
    val callSubtitle: String,
    val countryCodeLabel: String,
    val callerPhoneLabel: String,
    val callerPhonePlaceholder: String,
    val callerSaidLabel: String,
    val callerSaidPlaceholder: String,
    val demoCallBankLabel: String,
    val demoCallPoliceLabel: String,
    val demoCallLotteryLabel: String,
    val demoCallCourierLabel: String,
    val sosBadge: String,
    val sosTitle: String,
    val sosDesc: String,
    val sosCallBtn: String,
    val sosPortalBtn: String,
    // Risk gauge & Judge breakdown
    val riskScoreLabel: String,
    val riskSafe: String,
    val riskCaution: String,
    val riskHigh: String,
    val whyFlaggedTitle: String,
    val triggeredFlagsTitle: String,
    val noRedFlagsPill: String,
    val safetyAdviceTitle: String,
    // History screen
    val historyTitle: String,
    val historySubtitle: String,
    val filterAll: String,
    val filterHighRisk: String,
    val filterCaution: String,
    val filterSafe: String,
    val clearHistoryBtn: String,
    val historyEmptyTitle: String,
    val historyEmptyDesc: String,
    val totalScansLabel: String,
    val threatsBlockedLabel: String,
    // Quick check bar
    val quickBarTitle: String,
    val quickBarPlaceholder: String,
    val quickBarCheckBtn: String,
    val quickBarViewFull: String,
    // Voice fallback
    val voiceDialogTitle: String,
    val voiceDialogDesc: String,
    val voiceSampleBank: String,
    val voiceSamplePolice: String,
    val voiceSampleSafe: String,
    val cancelBtn: String,
    val closeBtn: String,
    val clipboardEmptyMsg: String,
    val enterContentMsg: String
)

object StringsProvider {

    fun get(language: AppLanguage): AppStrings = when (language) {
        AppLanguage.EN -> EnglishStrings
        AppLanguage.MR -> MarathiStrings
        AppLanguage.HI -> HindiStrings
        AppLanguage.GU -> GujaratiStrings
    }

    fun scanTypeLabel(type: ScanType, language: AppLanguage): String = when (language) {
        AppLanguage.EN -> when (type) {
            ScanType.MESSAGE -> "Message / News"
            ScanType.SCREENSHOT -> "Screenshot OCR"
            ScanType.LINK -> "Link / URL"
            ScanType.CALL -> "Call Shield"
            ScanType.LIVE_SCREEN -> "Live Screen"
            ScanType.LIVE_CAMERA -> "Live Camera"
            ScanType.QUICK_BAR -> "Quick Bar"
        }
        AppLanguage.MR -> when (type) {
            ScanType.MESSAGE -> "संदेश / बातमी"
            ScanType.SCREENSHOT -> "स्क्रीनशॉट OCR"
            ScanType.LINK -> "लिंक / URL"
            ScanType.CALL -> "कॉल सुरक्षा"
            ScanType.LIVE_SCREEN -> "लाईव्ह स्क्रीन"
            ScanType.LIVE_CAMERA -> "लाईव्ह कॅमेरा"
            ScanType.QUICK_BAR -> "क्विक बार"
        }
        AppLanguage.HI -> when (type) {
            ScanType.MESSAGE -> "संदेश / खबर"
            ScanType.SCREENSHOT -> "स्क्रीनशॉट OCR"
            ScanType.LINK -> "लिंक / URL"
            ScanType.CALL -> "कॉल सुरक्षा"
            ScanType.LIVE_SCREEN -> "लाइव स्क्रीन"
            ScanType.LIVE_CAMERA -> "लाइव कैमरा"
            ScanType.QUICK_BAR -> "क्विक बार"
        }
        AppLanguage.GU -> when (type) {
            ScanType.MESSAGE -> "સંદેશ / સમાચાર"
            ScanType.SCREENSHOT -> "સ્ક્રીનશોટ OCR"
            ScanType.LINK -> "લિંક / URL"
            ScanType.CALL -> "કોલ સુરક્ષા"
            ScanType.LIVE_SCREEN -> "લાઇવ સ્ક્રીન"
            ScanType.LIVE_CAMERA -> "લાઇવ કેમેરા"
            ScanType.QUICK_BAR -> "ક્વિક બાર"
        }
    }

    fun riskStatusLabel(level: RiskLevel, language: AppLanguage): String {
        val s = get(language)
        return when (level) {
            RiskLevel.SAFE -> s.riskSafe
            RiskLevel.CAUTION -> s.riskCaution
            RiskLevel.HIGH_RISK -> s.riskHigh
        }
    }

    fun redFlagLabel(flag: RedFlag, language: AppLanguage): String = when (language) {
        AppLanguage.EN -> when (flag) {
            RedFlag.URGENCY_FEAR -> "Urgency & Panic"
            RedFlag.OTP_PIN_REQUEST -> "OTP / PIN / CVV Trap"
            RedFlag.BANK_KYC_IMPERSONATION -> "Fake Bank KYC"
            RedFlag.SUSPICIOUS_LINK -> "Suspicious Link"
            RedFlag.URL_SHORTENER -> "Hidden Short URL"
            RedFlag.UNSECURED_HTTP -> "Unsecured HTTP"
            RedFlag.TYPOSQUATTING_DOMAIN -> "Lookalike Domain"
            RedFlag.IP_OR_RISKY_TLD -> "High-Risk Domain TLD"
            RedFlag.FREE_BAIT_LOTTERY -> "Free Prize / Lottery Bait"
            RedFlag.PROCESSING_FEE_TRAP -> "Upfront Fee Scam"
            RedFlag.FAKE_AUTHORITY_ARREST -> "Fake Police / Digital Arrest"
            RedFlag.SCREEN_SHARE_APP -> "Remote Access App Bait"
            RedFlag.MEDICAL_MIRACLE_CLAIM -> "Miracle Health Claim"
            RedFlag.FOREIGN_OR_SPOOF_NUMBER -> "Foreign / Spoof Number"
            RedFlag.UNVERIFIED_SHORT_CLAIM -> "Needs Verification"
        }
        AppLanguage.MR -> when (flag) {
            RedFlag.URGENCY_FEAR -> "घाई व भीतीचे दडपण"
            RedFlag.OTP_PIN_REQUEST -> "OTP / PIN / CVV मागणी"
            RedFlag.BANK_KYC_IMPERSONATION -> "बनावट बँक KYC"
            RedFlag.SUSPICIOUS_LINK -> "संशयास्पद लिंक"
            RedFlag.URL_SHORTENER -> "लपवलेली शॉर्ट लिंक"
            RedFlag.UNSECURED_HTTP -> "असुरक्षित HTTP"
            RedFlag.TYPOSQUATTING_DOMAIN -> "बनावट हुबेहूब डोमेन"
            RedFlag.IP_OR_RISKY_TLD -> "धोकादायक डोमेन TLD"
            RedFlag.FREE_BAIT_LOTTERY -> "मोफत बक्षीस / लॉटरी आमिष"
            RedFlag.PROCESSING_FEE_TRAP -> "प्रोसेसिंग फी फसवणूक"
            RedFlag.FAKE_AUTHORITY_ARREST -> "बनावट पोलीस / डिजिटल अरेस्ट"
            RedFlag.SCREEN_SHARE_APP -> "स्क्रीन-शेअर अ‍ॅप सापळा"
            RedFlag.MEDICAL_MIRACLE_CLAIM -> "अतिशयोक्तीपूर्ण आरोग्य दावा"
            RedFlag.FOREIGN_OR_SPOOF_NUMBER -> "विदेशी / संशयास्पद नंबर"
            RedFlag.UNVERIFIED_SHORT_CLAIM -> "पडताळणी आवश्यक"
        }
        AppLanguage.HI -> when (flag) {
            RedFlag.URGENCY_FEAR -> "जल्दबाजी और डर का दबाव"
            RedFlag.OTP_PIN_REQUEST -> "OTP / PIN / CVV जाल"
            RedFlag.BANK_KYC_IMPERSONATION -> "नकली बैंक KYC"
            RedFlag.SUSPICIOUS_LINK -> "संदिग्ध लिंक"
            RedFlag.URL_SHORTENER -> "छिपा हुआ शॉर्ट URL"
            RedFlag.UNSECURED_HTTP -> "असुरक्षित HTTP"
            RedFlag.TYPOSQUATTING_DOMAIN -> "नकली मिलता-जुलता डोमेन"
            RedFlag.IP_OR_RISKY_TLD -> "उच्च-जोखिम डोमेन TLD"
            RedFlag.FREE_BAIT_LOTTERY -> "मुफ्त इनाम / लॉटरी झांसा"
            RedFlag.PROCESSING_FEE_TRAP -> "प्रोसेसिंग फीस ठगी"
            RedFlag.FAKE_AUTHORITY_ARREST -> "नकली पुलिस / डिजिटल अरेस्ट"
            RedFlag.SCREEN_SHARE_APP -> "स्क्रीन-शेयर ऐप जाल"
            RedFlag.MEDICAL_MIRACLE_CLAIM -> "चमत्कारी इलाज का झूठा दावा"
            RedFlag.FOREIGN_OR_SPOOF_NUMBER -> "विदेशी / स्पूफ नंबर"
            RedFlag.UNVERIFIED_SHORT_CLAIM -> "सत्यापन आवश्यक"
        }
        AppLanguage.GU -> when (flag) {
            RedFlag.URGENCY_FEAR -> "તાત્કાલિકતા અને ડર"
            RedFlag.OTP_PIN_REQUEST -> "OTP / PIN / CVV જાળ"
            RedFlag.BANK_KYC_IMPERSONATION -> "નકલી બેંક KYC"
            RedFlag.SUSPICIOUS_LINK -> "શંકાસ્પદ લિંક"
            RedFlag.URL_SHORTENER -> "છુપાયેલી શોર્ટ URL"
            RedFlag.UNSECURED_HTTP -> "અસુરક્ષિત HTTP"
            RedFlag.TYPOSQUATTING_DOMAIN -> "નકલી મળતું ડોમેન"
            RedFlag.IP_OR_RISKY_TLD -> "જોખમી ડોમેન TLD"
            RedFlag.FREE_BAIT_LOTTERY -> "મફત ઇનામ / લોટરી લાલચ"
            RedFlag.PROCESSING_FEE_TRAP -> "પ્રોસેસિંગ ફી છેતરપિંડી"
            RedFlag.FAKE_AUTHORITY_ARREST -> "નકલી પોલીસ / ડિજિટલ અરેસ્ટ"
            RedFlag.SCREEN_SHARE_APP -> "સ્ક્રીન-શેર એપ જાળ"
            RedFlag.MEDICAL_MIRACLE_CLAIM -> "ચમત્કારિક આરોગ્ય દાવો"
            RedFlag.FOREIGN_OR_SPOOF_NUMBER -> "વિદેશી / સ્પૂફ નંબર"
            RedFlag.UNVERIFIED_SHORT_CLAIM -> "ચકાસણી જરૂરી"
        }
    }

    fun buildReasoning(
        riskLevel: RiskLevel,
        flags: List<RedFlag>,
        isTrustedOfficial: Boolean,
        language: AppLanguage
    ): String {
        if (isTrustedOfficial && riskLevel == RiskLevel.SAFE) {
            return when (language) {
                AppLanguage.EN -> "Matches a verified official pattern with HTTPS security and zero urgency, payment, or credential-harvesting triggers."
                AppLanguage.MR -> "हे अधिकृत आणि सुरक्षित स्वरूप आहे. यात HTTPS सुरक्षा असून कोणतीही घाई, पैसे किंवा OTP ची मागणी नाही."
                AppLanguage.HI -> "यह एक सत्यापित आधिकारिक पैटर्न से मेल खाता है जिसमें HTTPS सुरक्षा है और कोई जल्दबाजी, भुगतान या OTP मांग नहीं है."
                AppLanguage.GU -> "આ ચકાસાયેલ સત્તાવાર પેટર્ન છે જેમાં HTTPS સુરક્ષા છે અને કોઈ તાત્કાલિકતા કે OTP ની માંગ નથી."
            }
        }
        if (flags.isEmpty()) {
            return when (language) {
                AppLanguage.EN -> "No common scam keywords, phishing patterns, or high-risk traps were detected in this content."
                AppLanguage.MR -> "या मजकुरात फसवणुकीचे शब्द, बनावट लिंक किंवा धोकादायक संकेत आढळले नाहीत."
                AppLanguage.HI -> "इस सामग्री में कोई सामान्य ठगी के शब्द, फ़िशिंग पैटर्न या उच्च-जोखिम संकेत नहीं मिले हैं."
                AppLanguage.GU -> "આ સામગ્રીમાં કોઈ સામાન્ય છેતરપિંડીના શબ્દો કે જોખમી સંકેતો મળ્યા નથી."
            }
        }
        val flagNames = flags.joinToString(", ") { redFlagLabel(it, language) }
        return when (language) {
            AppLanguage.EN -> when (riskLevel) {
                RiskLevel.HIGH_RISK -> "High scam likelihood detected! Triggered critical red flags: $flagNames. Fraudsters use these tactics to steal money or sensitive credentials."
                RiskLevel.CAUTION -> "Suspicious signals found ($flagNames). Verify independently from an official source before trusting or forwarding."
                RiskLevel.SAFE -> "Low risk detected with minor caution notes ($flagNames). Still verify before clicking unknown sources."
            }
            AppLanguage.MR -> when (riskLevel) {
                RiskLevel.HIGH_RISK -> "फसवणुकीचा उच्च धोका आढळला! प्रमुख कारणे: $flagNames. सायबर गुन्हेगार पैसे किंवा गोपनीय माहिती चोरण्यासाठी अशा क्लृप्त्या वापरतात."
                RiskLevel.CAUTION -> "संशयास्पद संकेत आढळले ($flagNames). विश्वास ठेवण्यापूर्वी किंवा फॉरवर्ड करण्यापूर्वी अधिकृत स्त्रोतावरून खात्री करा."
                RiskLevel.SAFE -> "कमी धोका आढळला ($flagNames). तरीही अनोळखी स्त्रोताची खात्री करूनच पुढे जा."
            }
            AppLanguage.HI -> when (riskLevel) {
                RiskLevel.HIGH_RISK -> "उच्च ठगी जोखिम का पता चला! मुख्य संकेत: $flagNames. साइबर अपराधी पैसे या गोपनीय जानकारी चुराने के लिए इन तरीकों का इस्तेमाल करते हैं."
                RiskLevel.CAUTION -> "संदिग्ध संकेत मिले ($flagNames). भरोसा करने या आगे भेजने से पहले आधिकारिक स्रोत से स्वतंत्र जांच करें."
                RiskLevel.SAFE -> "कम जोखिम मिला ($flagNames). फिर भी किसी अनजान स्रोत पर क्लिक करने से पहले जांच लें."
            }
            AppLanguage.GU -> when (riskLevel) {
                RiskLevel.HIGH_RISK -> "ઉચ્ચ છેતરપિંડીનું જોખમ મળ્યું! મુખ્ય સંકેતો: $flagNames. સાયબર ઠગો પૈસા કે માહિતી ચોરવા આવી યુક્તિઓ વાપરે છે."
                RiskLevel.CAUTION -> "શંકાસ્પદ સંકેતો મળ્યા ($flagNames). વિશ્વાસ કરતા પહેલા સત્તાવાર સ્ત્રોત પરથી ખાતરી કરો."
                RiskLevel.SAFE -> "ઓછું જોખમ મળ્યું ($flagNames). છતાં અજાણ્યા સ્ત્રોત પર ક્લિક કરતા પહેલા તપાસ કરો."
            }
        }
    }

    fun buildSafetyAdvice(
        riskLevel: RiskLevel,
        flags: List<RedFlag>,
        language: AppLanguage
    ): String {
        val hasCallOrArrest = flags.contains(RedFlag.FAKE_AUTHORITY_ARREST) ||
            flags.contains(RedFlag.SCREEN_SHARE_APP) ||
            flags.contains(RedFlag.OTP_PIN_REQUEST)

        return when (language) {
            AppLanguage.EN -> when (riskLevel) {
                RiskLevel.HIGH_RISK -> if (hasCallOrArrest) {
                    "Disconnect immediately. Never share OTP, CVV, or install screen-sharing apps. Police never conduct 'digital arrests' on call. If money was lost, dial 1930 immediately."
                } else {
                    "Do NOT click links, pay any fee, or forward this message. Block the sender and verify directly on the official app or website. Report fraud at 1930."
                }
                RiskLevel.CAUTION -> "Avoid impulsive action. Cross-check claims on official government (.gov.in) or bank portals before sharing personal details."
                RiskLevel.SAFE -> "Looks safe, yet always double-check sender identity and never share bank OTPs or PINs with anyone."
            }
            AppLanguage.MR -> when (riskLevel) {
                RiskLevel.HIGH_RISK -> if (hasCallOrArrest) {
                    "त्वरित कॉल कट करा. कधीही OTP, CVV देऊ नका किंवा स्क्रीन-शेअर अ‍ॅप इन्स्टॉल करू नका. पोलीस कॉलवर 'डिजिटल अरेस्ट' करत नाहीत. नुकसान झाल्यास लगेच 1930 वर कॉल करा."
                } else {
                    "लिंकवर क्लिक करू नका, कोणतेही शुल्क भरू नका किंवा संदेश फॉरवर्ड करू नका. पाठवणाऱ्याला ब्लॉक करा आणि फसवणुकीची तक्रार 1930 वर नोंदवा."
                }
                RiskLevel.CAUTION -> "घाईने निर्णय घेऊ नका. वैयक्तिक माहिती देण्यापूर्वी अधिकृत सरकारी (.gov.in) किंवा बँक वेबसाईटवर खात्री करा."
                RiskLevel.SAFE -> "संदेश सुरक्षित वाटत आहे, तरीही पाठवणाऱ्याची ओळख तपासा आणि बँक OTP कोणालाही देऊ नका."
            }
            AppLanguage.HI -> when (riskLevel) {
                RiskLevel.HIGH_RISK -> if (hasCallOrArrest) {
                    "तुरंत कॉल काटें. कभी भी OTP, CVV साझा न करें या स्क्रीन-शेयर ऐप इंस्टॉल न करें. पुलिस कॉल पर 'डिजिटल अरेस्ट' नहीं करती. पैसे कटने पर तुरंत 1930 पर कॉल करें."
                } else {
                    "लिंक पर क्लिक न करें, कोई फीस न दें और संदेश आगे न भेजें. भेजने वाले को ब्लॉक करें और धोखाधड़ी की शिकायत 1930 पर करें."
                }
                RiskLevel.CAUTION -> "जल्दबाजी में कोई कदम न उठाएं. व्यक्तिगत जानकारी साझा करने से पहले आधिकारिक सरकारी (.gov.in) या बैंक वेबसाइट पर जांच करें."
                RiskLevel.SAFE -> "यह सुरक्षित दिखता है, फिर भी भेजने वाले की पहचान जांचें और कभी भी बैंक OTP साझा न करें."
            }
            AppLanguage.GU -> when (riskLevel) {
                RiskLevel.HIGH_RISK -> if (hasCallOrArrest) {
                    "તરત જ કોલ કાપી નાખો. ક્યારેય OTP, CVV શેર ન કરો કે સ્ક્રીન-શેર એપ ઇન્સ્ટોલ ન કરો. નુકસાન થાય તો તરત 1930 પર કોલ કરો."
                } else {
                    "લિંક પર ક્લિક ન કરો, કોઈ ફી ન ચૂકવો. મોકલનારને બ્લોક કરો અને 1930 પર ફરિયાદ નોંધાવો."
                }
                RiskLevel.CAUTION -> "ઉતાવળમાં પગલું ન ભરો. વ્યક્તિગત વિગતો આપતા પહેલા સત્તાવાર સરકારી (.gov.in) વેબસાઇટ પર ખાતરી કરો."
                RiskLevel.SAFE -> "આ સુરક્ષિત લાગે છે, છતાં ક્યારેય બેંક OTP કે PIN કોઈની સાથે શેર ન કરો."
            }
        }
    }

    private val EnglishStrings = AppStrings(
        appName = "Fraud Scanner",
        exhibitionTagline = "Smart Scam Shield • Live Screen & Camera",
        loginTitle = "Welcome to Fraud Scanner",
        loginSubtitle = "Sign in with your Name and 10-digit Mobile Number to activate real-time fraud protection.",
        fullNameLabel = "Full Name",
        fullNamePlaceholder = "e.g. Shivraj Chavan",
        mobileLabel = "10-Digit Mobile Number",
        mobileHint = "Enter 10-digit mobile number",
        sendOtpBtn = "Get Demo OTP",
        otpTitle = "Verify Demo OTP",
        otpSubtitle = "Enter the 4-digit OTP sent to",
        otpHint = "4-digit OTP",
        demoOtpChip = "Demo OTP: 1234 (Tap to fill)",
        verifyLoginBtn = "Unlock Fraud Scanner",
        changeIdentityBtn = "Edit Name / Mobile",
        invalidNameError = "Please enter your full name.",
        invalidMobileError = "Please enter a valid 10-digit mobile number.",
        invalidOtpError = "Invalid OTP. Use demo OTP 1234.",
        logoutBtn = "Logout",
        quickBarToggle = "Quick Bar",
        counterExposedTitle = "Scams Exposed",
        counterCautionTitle = "Suspicious",
        counterSafeTitle = "Safe Verified",
        navScan = "Scan",
        navScreenshot = "Screenshot",
        navLive = "Live",
        navCalls = "Calls",
        navHistory = "History",
        modeMessageTab = "Message & Ads",
        modeLinkTab = "Link / URL",
        modeLiveCameraTab = "Live Camera",
        modeLiveScreenTab = "Live Screen",
        pasteBtn = "Paste",
        clearBtn = "Clear",
        voiceBtn = "Voice",
        listeningLabel = "Listening...",
        scanNowBtn = "Scan & Expose",
        quickDemosTitle = "Quick Exhibition Demos",
        msgTitle = "Message, News & Ad Scanner",
        msgSubtitle = "Paste any SMS, WhatsApp forward, or ad claim to expose fraud patterns immediately.",
        msgInputLabel = "Paste or type message / ad text",
        msgInputPlaceholder = "Paste SMS, WhatsApp message, news claim, or use voice...",
        demoKycLabel = "Bank KYC Scam",
        demoLaptopLabel = "Free Laptop Bait",
        demoHealthLabel = "Fake Health Ad",
        demoSafeMsgLabel = "Safe Utility Info",
        ocrTitle = "Screenshot & Photo OCR",
        ocrSubtitle = "Upload a screenshot or snap a photo to extract text automatically and expose scams.",
        pickScreenshotBtn = "Add Screenshot",
        capturePhotoBtn = "Camera Snap",
        trySampleScreenshotBtn = "Sample Scam Shot",
        ocrExtracting = "Scanning text from image...",
        ocrPreviewTitle = "Screenshot Preview",
        ocrEmptyHint = "Pick a screenshot from gallery, snap a photo, or try our sample scam screenshot.",
        ocrExtractedLabel = "Extracted Text (Editable)",
        ocrScanExtractedBtn = "Scan Extracted Text",
        ocrFallbackNotice = "Loaded offline sample OCR text. You can edit the text before scanning.",
        linkTitle = "Phishing & Link Scanner",
        linkSubtitle = "Inspect shortened links, lookalike domains, unsecured HTTP, and bait parameters.",
        linkInputLabel = "Website URL or link",
        linkInputPlaceholder = "https://... or bit.ly/...",
        demoPhishShortLabel = "Short Phishing Link",
        demoLookalikeLabel = "Fake Lookalike URL",
        demoOfficialCyberLabel = "Official cybercrime.gov.in",
        demoOfficialBankLabel = "Official SBI Portal",
        liveCamTitle = "Live Camera Scam Scanner",
        liveCamSubtitle = "Point your live camera at any flyer, poster, QR notice, or screen to expose scams in real time.",
        liveCamStartBtn = "Start Live Camera",
        liveCamStopBtn = "Stop Camera",
        liveCamPermissionHint = "Camera permission is needed for live real-time scanning. You can also test our simulated camera feed below.",
        liveCamDetectedLabel = "Live Camera OCR Feed",
        liveCamDemoBtn = "Test Live Camera Feed",
        liveScreenTitle = "Live Screen Scam Shield",
        liveScreenSubtitle = "Monitor live screen popups, chats, and copied alerts in real time to expose hidden scams.",
        liveScreenStartBtn = "Start Live Screen Watch",
        liveScreenStopBtn = "Stop Live Watch",
        liveScreenPasteAnalyzeBtn = "Paste & Expose Live Screen",
        liveScreenCaptureInputLabel = "Live Screen Text / Popup Feed",
        liveScreenCaptureInputHint = "Paste suspicious text seen on screen or start live stream...",
        liveScreenWaitingText = "Tap Start Live Screen Watch to stream real-time screen alerts, or paste screen text below.",
        callTitle = "Fake Call & Number Shield",
        callSubtitle = "Check suspicious caller numbers, country codes, and what the caller demanded.",
        countryCodeLabel = "Code",
        callerPhoneLabel = "Caller Number",
        callerPhonePlaceholder = "9876543210",
        callerSaidLabel = "What did the caller say?",
        callerSaidPlaceholder = "Describe or speak what the caller asked (OTP, parcel, lottery, courier)...",
        demoCallBankLabel = "Bank OTP/KYC Call",
        demoCallPoliceLabel = "Fake Police / Parcel",
        demoCallLotteryLabel = "Lottery Fee Scam",
        demoCallCourierLabel = "Normal Courier Call",
        sosBadge = "INDIA NATIONAL CYBER HELPLINE",
        sosTitle = "Cyber Fraud Emergency? Dial 1930",
        sosDesc = "Report UPI, bank, or digital arrest scams within the Golden Hour to freeze stolen funds.",
        sosCallBtn = "Call 1930 SOS",
        sosPortalBtn = "cybercrime.gov.in",
        riskScoreLabel = "RISK SCORE",
        riskSafe = "SAFE",
        riskCaution = "CAUTION",
        riskHigh = "HIGH RISK",
        whyFlaggedTitle = "Why Flagged? (Judge Breakdown)",
        triggeredFlagsTitle = "Triggered Red Flags",
        noRedFlagsPill = "No Red Flags Triggered",
        safetyAdviceTitle = "Safety Action Advice",
        historyTitle = "Recent Scan History",
        historySubtitle = "Saved locally on this device for audit and review.",
        filterAll = "All",
        filterHighRisk = "High Risk",
        filterCaution = "Caution",
        filterSafe = "Safe",
        clearHistoryBtn = "Clear All",
        historyEmptyTitle = "No Scans Yet",
        historyEmptyDesc = "Run a scan on Messages, Screenshots, Live Screen/Camera, Links, or Calls to see logs here.",
        totalScansLabel = "Total Scans",
        threatsBlockedLabel = "Scams Exposed",
        quickBarTitle = "Live Screen Quick-Check",
        quickBarPlaceholder = "Paste or type any phrase/URL...",
        quickBarCheckBtn = "Scan",
        quickBarViewFull = "Details",
        voiceDialogTitle = "Voice Input Assistant",
        voiceDialogDesc = "Live speech recognition isn't available on this device. Pick a spoken scenario to test:",
        voiceSampleBank = "Bank KYC + AnyDesk Voice",
        voiceSamplePolice = "CBI Digital Arrest Voice",
        voiceSampleSafe = "Safe Delivery Voice",
        cancelBtn = "Cancel",
        closeBtn = "Close",
        clipboardEmptyMsg = "Clipboard has no text to paste.",
        enterContentMsg = "Please enter or paste content to scan."
    )

    private val MarathiStrings = AppStrings(
        appName = "फ्रॉड स्कॅनर",
        exhibitionTagline = "स्मार्ट सायबर सुरक्षा • लाईव्ह स्क्रीन व कॅमेरा",
        loginTitle = "फ्रॉड स्कॅनर मध्ये स्वागत आहे",
        loginSubtitle = "फसवणूक, बनावट कॉल्स आणि स्कॅम्सपासून सुरक्षित राहण्यासाठी तुमचे नाव आणि मोबाईल नंबर टाका.",
        fullNameLabel = "पूर्ण नाव",
        fullNamePlaceholder = "उदा. शिवराज चव्हाण",
        mobileLabel = "१०-अंकी मोबाईल नंबर",
        mobileHint = "१०-अंकी मोबाईल नंबर टाका",
        sendOtpBtn = "डेमो OTP मिळवा",
        otpTitle = "डेमो OTP पडताळणी",
        otpSubtitle = "पाठवलेला ४-अंकी OTP टाका:",
        otpHint = "४-अंकी OTP",
        demoOtpChip = "डेमो OTP: 1234 (भरण्यासाठी टॅप करा)",
        verifyLoginBtn = "फ्रॉड स्कॅनर सुरू करा",
        changeIdentityBtn = "नाव / नंबर बदला",
        invalidNameError = "कृपया तुमचे पूर्ण नाव टाका.",
        invalidMobileError = "कृपया वैध १०-अंकी मोबाईल नंबर टाका.",
        invalidOtpError = "चुकीचा OTP. डेमो OTP 1234 वापरा.",
        logoutBtn = "बाहेर पडा",
        quickBarToggle = "क्विक बार",
        counterExposedTitle = "उघड स्कॅम्स",
        counterCautionTitle = "संशयास्पद",
        counterSafeTitle = "सुरक्षित",
        navScan = "स्कॅन",
        navScreenshot = "स्क्रीनशॉट",
        navLive = "लाईव्ह",
        navCalls = "कॉल्स",
        navHistory = "इतिहास",
        modeMessageTab = "संदेश व जाहिरात",
        modeLinkTab = "लिंक / URL",
        modeLiveCameraTab = "लाईव्ह कॅमेरा",
        modeLiveScreenTab = "लाईव्ह स्क्रीन",
        pasteBtn = "पेस्ट",
        clearBtn = "पुसा",
        voiceBtn = "आवाज",
        listeningLabel = "ऐकत आहे...",
        scanNowBtn = "स्कॅन करा व उघड करा",
        quickDemosTitle = "प्रदर्शन डेमो उदाहरणे",
        msgTitle = "संदेश, बातमी आणि जाहिरात स्कॅनर",
        msgSubtitle = "कोणताही SMS, WhatsApp संदेश किंवा जाहिरात पेस्ट करा आणि फसवणूक उघड करा.",
        msgInputLabel = "संदेश पेस्ट करा किंवा लिहा",
        msgInputPlaceholder = "SMS, WhatsApp संदेश, बातमी पेस्ट करा किंवा आवाज वापरा...",
        demoKycLabel = "बँक KYC फसवणूक",
        demoLaptopLabel = "मोफत लॅपटॉप आमिष",
        demoHealthLabel = "खोटी आरोग्य जाहिरात",
        demoSafeMsgLabel = "सुरक्षित बिल संदेश",
        ocrTitle = "स्क्रीनशॉट आणि फोटो OCR",
        ocrSubtitle = "स्क्रीनशॉट निवडा किंवा फोटो काढा, मजकूर आपोआप वाचून फसवणूक तपासा.",
        pickScreenshotBtn = "स्क्रीनशॉट निवडा",
        capturePhotoBtn = "फोटो काढा",
        trySampleScreenshotBtn = "नमुना स्क्रीनशॉट",
        ocrExtracting = "स्क्रीनशॉटमधील मजकूर वाचत आहे...",
        ocrPreviewTitle = "स्क्रीनशॉट प्रिव्ह्यू",
        ocrEmptyHint = "गॅलरीतून स्क्रीनशॉट निवडा, कॅमेऱ्याने फोटो काढा किंवा नमुना इमेज वापरा.",
        ocrExtractedLabel = "वाचलेला मजकूर (बदलता येतो)",
        ocrScanExtractedBtn = "मजकूर स्कॅन करा",
        ocrFallbackNotice = "ऑफलाईन नमुना OCR मजकूर लोड केला आहे. तुम्ही मजकूर बदलू शकता.",
        linkTitle = "फिशिंग आणि लिंक स्कॅनर",
        linkSubtitle = "शॉर्ट लिंक, बनावट हुबेहूब डोमेन आणि असुरक्षित HTTP लिंक तपासा.",
        linkInputLabel = "वेबसाईट URL किंवा लिंक",
        linkInputPlaceholder = "https://... किंवा bit.ly/...",
        demoPhishShortLabel = "शॉर्ट फिशिंग लिंक",
        demoLookalikeLabel = "बनावट हुबेहूब URL",
        demoOfficialCyberLabel = "अधिकृत cybercrime.gov.in",
        demoOfficialBankLabel = "अधिकृत SBI पोर्टल",
        liveCamTitle = "लाईव्ह कॅमेरा स्कॅम स्कॅनर",
        liveCamSubtitle = "कोणत्याही पोस्टर, पत्रक, QR नोटीस किंवा स्क्रीनकडे लाईव्ह कॅमेरा धरून तात्काळ स्कॅम उघड करा.",
        liveCamStartBtn = "लाईव्ह कॅमेरा सुरू करा",
        liveCamStopBtn = "कॅमेरा बंद करा",
        liveCamPermissionHint = "लाईव्ह स्कॅनिंगसाठी कॅमेरा परवानगी आवश्यक आहे. तुम्ही खालील डेमो फीड देखील तपासू शकता.",
        liveCamDetectedLabel = "लाईव्ह कॅमेरा OCR मजकूर",
        liveCamDemoBtn = "डेमो कॅमेरा फीड तपासा",
        liveScreenTitle = "लाईव्ह स्क्रीन स्कॅम कवच",
        liveScreenSubtitle = "स्क्रीनवर दिसणारे पॉपअप, चॅट्स आणि संदेश लाईव्ह तपासून लपलेले स्कॅम उघड करा.",
        liveScreenStartBtn = "लाईव्ह स्क्रीन वॉच सुरू करा",
        liveScreenStopBtn = "लाईव्ह वॉच थांबवा",
        liveScreenPasteAnalyzeBtn = "स्क्रीन मजकूर पेस्ट व स्कॅन करा",
        liveScreenCaptureInputLabel = "लाईव्ह स्क्रीनवरील मजकूर / अलर्ट",
        liveScreenCaptureInputHint = "स्क्रीनवर दिसणारा संशयास्पद मजकूर पेस्ट करा किंवा लाईव्ह वॉच सुरू करा...",
        liveScreenWaitingText = "लाईव्ह अलर्ट पाहण्यासाठी 'लाईव्ह स्क्रीन वॉच सुरू करा' दाबा किंवा खाली मजकूर पेस्ट करा.",
        callTitle = "बनावट कॉल आणि नंबर सुरक्षा",
        callSubtitle = "संशयास्पद कॉलर नंबर, कंट्री कोड आणि कॉलरने काय सांगितले ते तपासा.",
        countryCodeLabel = "कोड",
        callerPhoneLabel = "कॉलर नंबर",
        callerPhonePlaceholder = "9876543210",
        callerSaidLabel = "कॉलर काय म्हणाला?",
        callerSaidPlaceholder = "कॉलरने काय विचारले ते लिहा किंवा बोला (OTP, पार्सल, लॉटरी)...",
        demoCallBankLabel = "बँक OTP/KYC कॉल",
        demoCallPoliceLabel = "बनावट पोलीस / पार्सल",
        demoCallLotteryLabel = "लॉटरी शुल्क फसवणूक",
        demoCallCourierLabel = "सामान्य कुरिअर कॉल",
        sosBadge = "राष्ट्रीय सायबर हेल्पलाईन (भारत)",
        sosTitle = "सायबर फसवणूक झाली? 1930 डायल करा",
        sosDesc = "पैसे परत मिळवण्यासाठी 'गोल्डन अवर' मध्ये त्वरित 1930 वर कॉल करून खाते फ्रीज करा.",
        sosCallBtn = "1930 SOS कॉल",
        sosPortalBtn = "cybercrime.gov.in",
        riskScoreLabel = "धोका पातळी",
        riskSafe = "सुरक्षित",
        riskCaution = "सावधान",
        riskHigh = "उच्च धोका",
        whyFlaggedTitle = "का संशयास्पद? (परीक्षक विश्लेषण)",
        triggeredFlagsTitle = "आढळलेले धोक्याचे संकेत",
        noRedFlagsPill = "कोणताही धोका नाही",
        safetyAdviceTitle = "सुरक्षिततेचा सल्ला",
        historyTitle = "अलीकडील स्कॅन इतिहास",
        historySubtitle = "या डिव्हाइसवर सुरक्षितपणे जतन केलेले सर्व स्कॅन.",
        filterAll = "सर्व",
        filterHighRisk = "उच्च धोका",
        filterCaution = "सावधान",
        filterSafe = "सुरक्षित",
        clearHistoryBtn = "सर्व पुसा",
        historyEmptyTitle = "अजून कोणतेही स्कॅन नाहीत",
        historyEmptyDesc = "संदेश, स्क्रीनशॉट, लाईव्ह कॅमेरा/स्क्रीन, लिंक किंवा कॉल तपासा, सर्व नोंदी येथे दिसतील.",
        totalScansLabel = "एकूण स्कॅन",
        threatsBlockedLabel = "उघड केलेले स्कॅम्स",
        quickBarTitle = "लाईव्ह स्क्रीन क्विक-चेक",
        quickBarPlaceholder = "मजकूर किंवा लिंक झटपट तपासा...",
        quickBarCheckBtn = "तपासा",
        quickBarViewFull = "तपशील",
        voiceDialogTitle = "आवाज इनपुट सहाय्यक",
        voiceDialogDesc = "थेट व्हॉईस ओळख उपलब्ध नाही. तपासणीसाठी बोललेला नमुना निवडा:",
        voiceSampleBank = "बँक KYC + AnyDesk आवाज",
        voiceSamplePolice = "CBI डिजिटल अरेस्ट आवाज",
        voiceSampleSafe = "सुरक्षित डिलिव्हरी आवाज",
        cancelBtn = "रद्द करा",
        closeBtn = "बंद करा",
        clipboardEmptyMsg = "क्लिपबोर्डवर पेस्ट करण्यासाठी मजकूर नाही.",
        enterContentMsg = "कृपया तपासण्यासाठी मजकूर किंवा लिंक टाका."
    )

    private val HindiStrings = AppStrings(
        appName = "फ्रॉड स्कैनर",
        exhibitionTagline = "स्मार्ट साइबर सुरक्षा • लाइव स्क्रीन व कैमरा",
        loginTitle = "फ्रॉड स्कैनर में आपका स्वागत है",
        loginSubtitle = "ठगी, फर्जी कॉल और स्कैम से बचने के लिए अपना नाम और 10-अंकीय मोबाइल नंबर दर्ज करें.",
        fullNameLabel = "पूरा नाम",
        fullNamePlaceholder = "उदा. शिवराज चव्हाण",
        mobileLabel = "10-अंकीय मोबाइल नंबर",
        mobileHint = "10-अंकीय मोबाइल नंबर दर्ज करें",
        sendOtpBtn = "डेमो OTP प्राप्त करें",
        otpTitle = "डेमो OTP सत्यापन",
        otpSubtitle = "भेजा गया 4-अंकीय OTP दर्ज करें:",
        otpHint = "4-अंकीय OTP",
        demoOtpChip = "डेमो OTP: 1234 (भरने के लिए टैप करें)",
        verifyLoginBtn = "फ्रॉड स्कैनर शुरू करें",
        changeIdentityBtn = "नाम / नंबर बदलें",
        invalidNameError = "कृपया अपना पूरा नाम दर्ज करें.",
        invalidMobileError = "कृपया मान्य 10-अंकीय मोबाइल नंबर दर्ज करें.",
        invalidOtpError = "गलत OTP. डेमो OTP 1234 का उपयोग करें.",
        logoutBtn = "लॉगआउट",
        quickBarToggle = "क्विक बार",
        counterExposedTitle = "खुले स्कैम",
        counterCautionTitle = "संदिग्ध",
        counterSafeTitle = "सुरक्षित",
        navScan = "स्कैन",
        navScreenshot = "स्क्रीनशॉट",
        navLive = "लाइव",
        navCalls = "कॉल्स",
        navHistory = "इतिहास",
        modeMessageTab = "संदेश व विज्ञापन",
        modeLinkTab = "लिंक / URL",
        modeLiveCameraTab = "लाइव कैमरा",
        modeLiveScreenTab = "लाइव स्क्रीन",
        pasteBtn = "पेस्ट",
        clearBtn = "साफ़ करें",
        voiceBtn = "आवाज़",
        listeningLabel = "सुन रहा है...",
        scanNowBtn = "स्कैन और उजागर करें",
        quickDemosTitle = "प्रदर्शनी क्विक डेमो",
        msgTitle = "संदेश, खबर और विज्ञापन स्कैनर",
        msgSubtitle = "कोई भी SMS, WhatsApp फॉरवर्ड या विज्ञापन पेस्ट करें और ठगी तुरंत पकड़ें.",
        msgInputLabel = "संदेश पेस्ट करें या लिखें",
        msgInputPlaceholder = "SMS, WhatsApp संदेश, खबर पेस्ट करें या आवाज़ का उपयोग करें...",
        demoKycLabel = "बैंक KYC ठगी",
        demoLaptopLabel = "मुफ्त लैपटॉप झांसा",
        demoHealthLabel = "झूठा हेल्थ विज्ञापन",
        demoSafeMsgLabel = "सुरक्षित बिल सूचना",
        ocrTitle = "स्क्रीनशॉट और फोटो OCR",
        ocrSubtitle = "स्क्रीनशॉट अपलोड करें या फोटो खींचकर टेक्स्ट निकालें और ठगी की जांच करें.",
        pickScreenshotBtn = "स्क्रीनशॉट चुनें",
        capturePhotoBtn = "फोटो खींचें",
        trySampleScreenshotBtn = "नमूना स्क्रीनशॉट",
        ocrExtracting = "छवि से टेक्स्ट निकाला जा रहा है...",
        ocrPreviewTitle = "स्क्रीनशॉट प्रीव्यू",
        ocrEmptyHint = "गैलरी से स्क्रीनशॉट चुनें, कैमरे से फोटो लें या नमूना इमेज आज़माएं.",
        ocrExtractedLabel = "निकाला गया टेक्स्ट (संपादन योग्य)",
        ocrScanExtractedBtn = "टेक्स्ट स्कैन करें",
        ocrFallbackNotice = "ऑफ़लाइन नमूना OCR टेक्स्ट लोड किया गया है. स्कैन से पहले आप इसे बदल भी सकते हैं.",
        linkTitle = "फ़िशिंग और लिंक स्कैनर",
        linkSubtitle = "शॉर्ट लिंक, नकली मिलते-जुलते डोमेन और असुरक्षित HTTP लिंक जांचें.",
        linkInputLabel = "वेबसाइट URL या लिंक",
        linkInputPlaceholder = "https://... या bit.ly/...",
        demoPhishShortLabel = "शॉर्ट फ़िशिंग लिंक",
        demoLookalikeLabel = "नकली मिलता-जुलता URL",
        demoOfficialCyberLabel = "आधिकारिक cybercrime.gov.in",
        demoOfficialBankLabel = "आधिकारिक SBI पोर्टल",
        liveCamTitle = "लाइव कैमरा स्कैम स्कैनर",
        liveCamSubtitle = "किसी भी पर्चा, पोस्टर, QR नोटिस या स्क्रीन पर लाइव कैमरा दिखाकर तुरंत स्कैम पकड़ें.",
        liveCamStartBtn = "लाइव कैमरा शुरू करें",
        liveCamStopBtn = "कैमरा बंद करें",
        liveCamPermissionHint = "लाइव स्कैनिंग के लिए कैमरा अनुमति आवश्यक है. आप नीचे डेमो फ़ीड भी जांच सकते हैं.",
        liveCamDetectedLabel = "लाइव कैमरा OCR टेक्स्ट",
        liveCamDemoBtn = "डेमो कैमरा फ़ीड जांचें",
        liveScreenTitle = "लाइव स्क्रीन स्कैम सुरक्षा",
        liveScreenSubtitle = "लाइव स्क्रीन पॉपअप, चैट और कॉपी किए गए अलर्ट को रीयल-टाइम में जांचकर स्कैम उजागर करें.",
        liveScreenStartBtn = "लाइव स्क्रीन वॉच शुरू करें",
        liveScreenStopBtn = "लाइव वॉच रोकें",
        liveScreenPasteAnalyzeBtn = "स्क्रीन टेक्स्ट पेस्ट व स्कैन करें",
        liveScreenCaptureInputLabel = "लाइव स्क्रीन टेक्स्ट / अलर्ट",
        liveScreenCaptureInputHint = "स्क्रीन पर दिख रहा संदिग्ध टेक्स्ट पेस्ट करें या लाइव वॉच शुरू करें...",
        liveScreenWaitingText = "रीयल-टाइम अलर्ट देखने के लिए 'लाइव स्क्रीन वॉच शुरू करें' दबाएं या नीचे टेक्स्ट पेस्ट करें.",
        callTitle = "फर्जी कॉल और नंबर सुरक्षा",
        callSubtitle = "संदिग्ध कॉलर नंबर, कंट्री कोड और कॉलर ने क्या कहा, इसकी जांच करें.",
        countryCodeLabel = "कोड",
        callerPhoneLabel = "कॉलर नंबर",
        callerPhonePlaceholder = "9876543210",
        callerSaidLabel = "कॉलर ने क्या कहा?",
        callerSaidPlaceholder = "कॉलर ने क्या मांगा लिखें या बोलें (OTP, पार्सल, लॉटरी, कूरियर)...",
        demoCallBankLabel = "बैंक OTP/KYC कॉल",
        demoCallPoliceLabel = "नकली पुलिस / पार्सल",
        demoCallLotteryLabel = "लॉटरी फीस ठगी",
        demoCallCourierLabel = "सामान्य कूरियर कॉल",
        sosBadge = "राष्ट्रीय साइबर हेल्पलाइन (भारत)",
        sosTitle = "साइबर धोखाधड़ी हुई? 1930 डायल करें",
        sosDesc = "पैसे वापस पाने के लिए 'गोल्डन ऑवर' में तुरंत 1930 पर कॉल करके रकम फ्रीज करवाएं.",
        sosCallBtn = "1930 SOS कॉल",
        sosPortalBtn = "cybercrime.gov.in",
        riskScoreLabel = "जोखिम स्कोर",
        riskSafe = "सुरक्षित",
        riskCaution = "सावधान",
        riskHigh = "उच्च जोखिम",
        whyFlaggedTitle = "क्यों पकड़ा गया? (जज विवरण)",
        triggeredFlagsTitle = "पकड़े गए खतरे के संकेत",
        noRedFlagsPill = "कोई खतरा नहीं मिला",
        safetyAdviceTitle = "सुरक्षा सलाह",
        historyTitle = "हालिया स्कैन इतिहास",
        historySubtitle = "समीक्षा के लिए इस डिवाइस पर सुरक्षित रूप से सहेजा गया.",
        filterAll = "सभी",
        filterHighRisk = "उच्च जोखिम",
        filterCaution = "सावधान",
        filterSafe = "सुरक्षित",
        clearHistoryBtn = "सभी हटाएं",
        historyEmptyTitle = "अभी तक कोई स्कैन नहीं",
        historyEmptyDesc = "संदेश, स्क्रीनशॉट, लाइव कैमरा/स्क्रीन, लिंक या कॉल जांचें — आपका इतिहास यहां दिखेगा.",
        totalScansLabel = "कुल स्कैन",
        threatsBlockedLabel = "उजागर हुए स्कैम",
        quickBarTitle = "लाइव स्क्रीन क्विक-चेक",
        quickBarPlaceholder = "कोई भी वाक्य या लिंक तुरंत जांचें...",
        quickBarCheckBtn = "जांचें",
        quickBarViewFull = "विवरण",
        voiceDialogTitle = "वॉइस इनपुट सहायक",
        voiceDialogDesc = "लाइव वॉइस पहचान उपलब्ध नहीं है. जांच के लिए एक नमूना चुनें:",
        voiceSampleBank = "बैंक KYC + AnyDesk आवाज़",
        voiceSamplePolice = "CBI डिजिटल अरेस्ट आवाज़",
        voiceSampleSafe = "सुरक्षित डिलीवरी आवाज़",
        cancelBtn = "रद्द करें",
        closeBtn = "बंद करें",
        clipboardEmptyMsg = "क्लिपबोर्ड में पेस्ट करने के लिए कोई टेक्स्ट नहीं है.",
        enterContentMsg = "कृपया जांच करने के लिए टेक्स्ट या लिंक दर्ज करें."
    )

    private val GujaratiStrings = AppStrings(
        appName = "ફ્રોડ સ્કેનર",
        exhibitionTagline = "સ્માર્ટ સાયબર કવચ • લાઇવ સ્ક્રીન અને કેમેરા",
        loginTitle = "ફ્રોડ સ્કેનરમાં આપનું સ્વાગત છે",
        loginSubtitle = "છેતરપિંડી, નકલી કોલ્સ અને સ્કેમથી સુરક્ષિત રહેવા તમારું નામ અને મોબાઇલ નંબર દાખલ કરો.",
        fullNameLabel = "પૂરું નામ",
        fullNamePlaceholder = "દા.ત. શિવરાજ ચવ્હાણ",
        mobileLabel = "10-અંકનો મોબાઇલ નંબર",
        mobileHint = "10-અંકનો મોબાઇલ નંબર લખો",
        sendOtpBtn = "ડેમો OTP મેળવો",
        otpTitle = "ડેમો OTP ચકાસણી",
        otpSubtitle = "મોકલેલો 4-અંકનો OTP દાખલ કરો:",
        otpHint = "4-અંકનો OTP",
        demoOtpChip = "ડેમો OTP: 1234 (ભરવા માટે ટૅપ કરો)",
        verifyLoginBtn = "ફ્રોડ સ્કેનર શરૂ કરો",
        changeIdentityBtn = "નામ / નંબર બદલો",
        invalidNameError = "કૃપા કરીને તમારું પૂરું નામ દાખલ કરો.",
        invalidMobileError = "કૃપા કરીને માન્ય 10-અંકનો મોબાઇલ નંબર દાખલ કરો.",
        invalidOtpError = "ખોટો OTP. ડેમો OTP 1234 વાપરો.",
        logoutBtn = "લોગઆઉટ",
        quickBarToggle = "ક્વિક બાર",
        counterExposedTitle = "ખુલ્લા સ્કેમ",
        counterCautionTitle = "શંકાસ્પદ",
        counterSafeTitle = "સુરક્ષિત",
        navScan = "સ્કેન",
        navScreenshot = "સ્ક્રીનશોટ",
        navLive = "લાઇવ",
        navCalls = "કોલ્સ",
        navHistory = "ઇતિહાસ",
        modeMessageTab = "સંદેશ અને જાહેરાત",
        modeLinkTab = "લિંક / URL",
        modeLiveCameraTab = "લાઇવ કેમેરા",
        modeLiveScreenTab = "લાઇવ સ્ક્રીન",
        pasteBtn = "પેસ્ટ",
        clearBtn = "સાફ કરો",
        voiceBtn = "અવાજ",
        listeningLabel = "સાંભળે છે...",
        scanNowBtn = "સ્કેન કરી ખુલ્લું પાડો",
        quickDemosTitle = "પ્રદર્શન ક્વિક ડેમો",
        msgTitle = "સંદેશ, સમાચાર અને જાહેરાત સ્કેનર",
        msgSubtitle = "કોઈપણ SMS, WhatsApp ફોરવર્ડ કે જાહેરાત પેસ્ટ કરી છેતરપિંડી તરત પકડો.",
        msgInputLabel = "સંદેશ પેસ્ટ કરો અથવા લખો",
        msgInputPlaceholder = "SMS, WhatsApp સંદેશ પેસ્ટ કરો અથવા અવાજ વાપરો...",
        demoKycLabel = "બેંક KYC સ્કેમ",
        demoLaptopLabel = "મફત લેપટોપ લાલચ",
        demoHealthLabel = "ખોટી હેલ્થ જાહેરાત",
        demoSafeMsgLabel = "સુરક્ષિત બિલ માહિતી",
        ocrTitle = "સ્ક્રીનશોટ અને ફોટો OCR",
        ocrSubtitle = "સ્ક્રીનશોટ અપલોડ કરો અથવા ફોટો પાડી ટેક્સ્ટ કાઢો અને સ્કેમ તપાસો.",
        pickScreenshotBtn = "સ્ક્રીનશોટ ઉમેરો",
        capturePhotoBtn = "ફોટો પાડો",
        trySampleScreenshotBtn = "નમૂના સ્ક્રીનશોટ",
        ocrExtracting = "છબીમાંથી ટેક્સ્ટ વાંચે છે...",
        ocrPreviewTitle = "સ્ક્રીનશોટ પૂર્વાવલોકન",
        ocrEmptyHint = "ગેલેરીમાંથી સ્ક્રીનશોટ પસંદ કરો, ફોટો પાડો અથવા નમૂના છબી વાપરો.",
        ocrExtractedLabel = "વાંચેલ ટેક્સ્ટ (ફેરફાર કરી શકાય)",
        ocrScanExtractedBtn = "ટેક્સ્ટ સ્કેન કરો",
        ocrFallbackNotice = "ઓફલાઇન નમૂના OCR ટેક્સ્ટ લોડ થયો છે. સ્કેન પહેલાં તમે ફેરફાર કરી શકો છો.",
        linkTitle = "ફિશિંગ અને લિંક સ્કેનર",
        linkSubtitle = "શોર્ટ લિંક, નકલી ડોમેન અને અસુરક્ષિત HTTP લિંક તપાસો.",
        linkInputLabel = "વેબસાઇટ URL અથવા લિંક",
        linkInputPlaceholder = "https://... અથવા bit.ly/...",
        demoPhishShortLabel = "શોર્ટ ફિશિંગ લિંક",
        demoLookalikeLabel = "નકલી મળતી URL",
        demoOfficialCyberLabel = "સત્તાવાર cybercrime.gov.in",
        demoOfficialBankLabel = "સત્તાવાર SBI પોર્ટલ",
        liveCamTitle = "લાઇવ કેમેરા સ્કેમ સ્કેનર",
        liveCamSubtitle = "કોઈપણ પોસ્ટર, પત્રિકા, QR નોટિસ કે સ્ક્રીન સામે લાઇવ કેમેરા રાખી તરત સ્કેમ પકડો.",
        liveCamStartBtn = "લાઇવ કેમેરા શરૂ કરો",
        liveCamStopBtn = "કેમેરા બંધ કરો",
        liveCamPermissionHint = "લાઇવ સ્કેનિંગ માટે કેમેરા પરવાનગી જરૂરી છે. નીચે ડેમો ફીડ પણ તપાસી શકો છો.",
        liveCamDetectedLabel = "લાઇવ કેમેરા OCR ટેક્સ્ટ",
        liveCamDemoBtn = "ડેમો કેમેરા ફીડ તપાસો",
        liveScreenTitle = "લાઇવ સ્ક્રીન સ્કેમ સુરક્ષા",
        liveScreenSubtitle = "સ્ક્રીન પર દેખાતા પોપઅપ અને સંદેશાઓને રિયલ-ટાઇમમાં તપાસી સ્કેમ ખુલ્લા પાડો.",
        liveScreenStartBtn = "લાઇવ સ્ક્રીન વોચ શરૂ કરો",
        liveScreenStopBtn = "લાઇવ વોચ રોકો",
        liveScreenPasteAnalyzeBtn = "સ્ક્રીન ટેક્સ્ટ પેસ્ટ અને સ્કેન કરો",
        liveScreenCaptureInputLabel = "લાઇવ સ્ક્રીન ટેક્સ્ટ / અલર્ટ",
        liveScreenCaptureInputHint = "સ્ક્રીન પર દેખાતો શંકાસ્પદ ટેક્સ્ટ પેસ્ટ કરો અથવા લાઇવ વોચ શરૂ કરો...",
        liveScreenWaitingText = "રિયલ-ટાઇમ અલર્ટ જોવા 'લાઇવ સ્ક્રીન વોચ શરૂ કરો' દબાવો અથવા નીચે ટેક્સ્ટ પેસ્ટ કરો.",
        callTitle = "નકલી કોલ અને નંબર સુરક્ષા",
        callSubtitle = "શંકાસ્પદ કોલર નંબર, કન્ટ્રી કોડ અને કોલરે શું કહ્યું તે તપાસો.",
        countryCodeLabel = "કોડ",
        callerPhoneLabel = "કોલર નંબર",
        callerPhonePlaceholder = "9876543210",
        callerSaidLabel = "કોલરે શું કહ્યું?",
        callerSaidPlaceholder = "કોલરે શું માંગ્યું તે લખો અથવા બોલો (OTP, પાર્સલ, લોટરી)...",
        demoCallBankLabel = "બેંક OTP/KYC કોલ",
        demoCallPoliceLabel = "નકલી પોલીસ / પાર્સલ",
        demoCallLotteryLabel = "લોટરી ફી છેતરપિંડી",
        demoCallCourierLabel = "સામાન્ય કુરિયર કોલ",
        sosBadge = "રાષ્ટ્રીય સાયબર હેલ્પલાઇન (ભારત)",
        sosTitle = "સાયબર છેતરપિંડી થઈ? 1930 ડાયલ કરો",
        sosDesc = "પૈસા પાછા મેળવવા ગોલ્ડન અવરમાં તરત 1930 પર કોલ કરીને ખાતું ફ્રીઝ કરાવો.",
        sosCallBtn = "1930 SOS કોલ",
        sosPortalBtn = "cybercrime.gov.in",
        riskScoreLabel = "જોખમ સ્કોર",
        riskSafe = "સુરક્ષિત",
        riskCaution = "સાવધાન",
        riskHigh = "ઉચ્ચ જોખમ",
        whyFlaggedTitle = "કેમ પકડાયું? (જજ વિશ્લેષણ)",
        triggeredFlagsTitle = "પકડાયેલા જોખમી સંકેતો",
        noRedFlagsPill = "કોઈ જોખમ મળ્યું નથી",
        safetyAdviceTitle = "સુરક્ષા સલાહ",
        historyTitle = "તાજેતરનો સ્કેન ઇતિહાસ",
        historySubtitle = "સમીક્ષા માટે આ ઉપકરણ પર સુરક્ષિત રીતે સાચવેલ.",
        filterAll = "બધા",
        filterHighRisk = "ઉચ્ચ જોખમ",
        filterCaution = "સાવધાન",
        filterSafe = "સુરક્ષિત",
        clearHistoryBtn = "બધું સાફ કરો",
        historyEmptyTitle = "હજુ સુધી કોઈ સ્કેન નથી",
        historyEmptyDesc = "સંદેશ, સ્ક્રીનશોટ, લાઇવ કેમેરા/સ્ક્રીન, લિંક અથવા કોલ તપાસો.",
        totalScansLabel = "કુલ સ્કેન",
        threatsBlockedLabel = "ખુલ્લા પડેલા સ્કેમ",
        quickBarTitle = "લાઇવ સ્ક્રીન ક્વિક-ચેક",
        quickBarPlaceholder = "કોઈપણ વાક્ય કે લિંક તરત તપાસો...",
        quickBarCheckBtn = "તપાસો",
        quickBarViewFull = "વિગત",
        voiceDialogTitle = "વોઇસ ઇનપુટ સહાયક",
        voiceDialogDesc = "લાઇવ વોઇસ ઓળખ ઉપલબ્ધ નથી. તપાસ માટે એક નમૂનો પસંદ કરો:",
        voiceSampleBank = "બેંક KYC + AnyDesk અવાજ",
        voiceSamplePolice = "CBI ડિજિટલ અરેસ્ટ અવાજ",
        voiceSampleSafe = "સુરક્ષિત ડિલિવરી અવાજ",
        cancelBtn = "રદ કરો",
        closeBtn = "બંધ કરો",
        clipboardEmptyMsg = "ક્લિપબોર્ડમાં પેસ્ટ કરવા માટે કોઈ ટેક્સ્ટ નથી.",
        enterContentMsg = "કૃપા કરીને તપાસવા માટે ટેક્સ્ટ અથવા લિંક દાખલ કરો."
    )
}
