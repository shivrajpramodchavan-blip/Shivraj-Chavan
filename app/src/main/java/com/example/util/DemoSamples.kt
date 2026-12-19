package com.example.util

import com.example.model.AppLanguage

object DemoSamples {

    fun messageKyc(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "URGENT: Your SBI YONO account will be blocked today! Update your PAN KYC immediately at http://bit.ly/sbi-kyc-urgent-99 and verify with OTP."
        AppLanguage.MR -> "तात्काळ: तुमचे SBI YONO बँक खाते आजच बंद होणार आहे! केवायसी व OTP अपडेट करण्यासाठी http://bit.ly/sbi-kyc-urgent-99 वर क्लिक करा."
        AppLanguage.HI -> "तुरंत सूचना: आपका SBI YONO बैंक खाता आज ही बंद हो जाएगा! अपना पैन केवाईसी और OTP तुरंत http://bit.ly/sbi-kyc-urgent-99 पर अपडेट करें."
        AppLanguage.GU -> "તાત્કાલિક: તમારું SBI YONO બેંક ખાતું આજે જ બંધ થઈ જશે! KYC અને OTP અપડેટ કરવા http://bit.ly/sbi-kyc-urgent-99 પર ક્લિક કરો."
    }

    fun messageFreeLaptop(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Congratulations! PM Free Laptop Yojana 2026: Students get a free laptop today. Claim prize now at http://pm-laptop-free.xyz/claim?fee=499"
        AppLanguage.MR -> "अभिनंदन! मोफत लॅपटॉप योजना 2026 अंतर्गत विद्यार्थ्यांना मोफत लॅपटॉप! बक्षीस मिळवण्यासाठी http://pm-laptop-free.xyz/claim वर शुल्क भरा."
        AppLanguage.HI -> "बधाई हो! मुफ्त लैपटॉप योजना 2026 के तहत छात्रों को मुफ्त लैपटॉप मिल रहा है. इनाम पाने के लिए http://pm-laptop-free.xyz/claim पर क्लिक करें."
        AppLanguage.GU -> "અભિનંદન! ફ્રી લેપટોપ યોજના 2026 હેઠળ વિદ્યાર્થીઓને મફત લેપટોપ! ઇનામ મેળવવા http://pm-laptop-free.xyz/claim પર ક્લિક કરો."
    }

    fun messageHealthAd(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "MIRACLE OFFER: Doctors hate this! Herbal drops cure diabetes 100% in 7 days guaranteed. Order now for 90% OFF at http://tinyurl.com/miracle-cure99"
        AppLanguage.MR -> "चमत्कारी ऑफर: ७ दिवसात मधुमेहावर 100% इलाज! 90% सूट मिळवण्यासाठी आत्ताच ऑर्डर करा: http://tinyurl.com/miracle-cure99"
        AppLanguage.HI -> "चमत्कारी ऑफर: 7 दिनों में डायबिटीज का 100% इलाज की गारंटी! 90% छूट के साथ अभी ऑर्डर करें: http://tinyurl.com/miracle-cure99"
        AppLanguage.GU -> "ચમત્કારિક ઓફર: 7 દિવસમાં ડાયાબિટીસનો 100% ઈલાજ ગેરંટી સાથે! 90% ડિસ્કાઉન્ટ માટે http://tinyurl.com/miracle-cure99 પર ઓર્ડર કરો."
    }

    fun messageSafeUtility(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Reminder: Your electricity bill of Rs 1,240 for December is due on 22 Dec. Pay safely via official portal https://www.mahavitaran.in"
        AppLanguage.MR -> "सूचना: तुमचे डिसेंबर महिन्याचे वीज बिल ₹1,240 दि. 22 डिसेंबरपर्यंत देय आहे. अधिकृत वेबसाईट https://www.mahavitaran.in वर सुरक्षित भरा."
        AppLanguage.HI -> "सूचना: दिसंबर महीने का आपका बिजली बिल ₹1,240 है जिसकी अंतिम तिथि 22 दिसंबर है. आधिकारिक पोर्टल https://www.mahavitaran.in पर भुगतान करें."
        AppLanguage.GU -> "સૂચના: ડિસેમ્બર મહિનાનું તમારું વીજળી બિલ ₹1,240 છે. સત્તાવાર પોર્ટલ https://www.mahavitaran.in પર સુરક્ષિત ચૂકવણી કરો."
    }

    const val LINK_PHISH_SHORT = "http://bit.ly/sbi-kyc-update-urgent-99"
    const val LINK_LOOKALIKE = "http://amaz0n-prize-claim-india.xyz/login?otp=verify"
    const val LINK_OFFICIAL_CYBER = "https://www.cybercrime.gov.in"
    const val LINK_OFFICIAL_BANK = "https://www.onlinesbi.sbi"

    data class CallDemo(
        val countryCode: String,
        val phoneNumber: String,
        val callerSaid: String
    )

    fun callBankScam(lang: AppLanguage): CallDemo = CallDemo(
        countryCode = "+91",
        phoneNumber = "9876543210",
        callerSaid = when (lang) {
            AppLanguage.EN -> "Calling from RBI Bank KYC department. Your debit card will be blocked today. Install AnyDesk and share the 6-digit OTP immediately."
            AppLanguage.MR -> "मी बँक KYC विभागातून बोलत आहे. तुमचे कार्ड आजच बंद होईल. AnyDesk अ‍ॅप डाउनलोड करा आणि तात्काळ OTP सांगा."
            AppLanguage.HI -> "मैं बैंक KYC विभाग से बोल रहा हूं. आपका कार्ड आज बंद हो जाएगा. तुरंत AnyDesk ऐप इंस्टॉल करें और 6-अंकीय OTP बताएं."
            AppLanguage.GU -> "હું બેંક KYC વિભાગમાંથી બોલું છું. તમારું કાર્ડ આજે બંધ થઈ જશે. તરત AnyDesk ઇન્સ્ટોલ કરો અને OTP આપો."
        }
    )

    fun callPoliceScam(lang: AppLanguage): CallDemo = CallDemo(
        countryCode = "+1",
        phoneNumber = "8005550199",
        callerSaid = when (lang) {
            AppLanguage.EN -> "CBI Cyber Cell: A FedEx parcel in your Aadhaar name contains illegal drugs. You are under Digital Arrest! Stay on Skype video call and pay security deposit."
            AppLanguage.MR -> "CBI सायबर सेल मधून बोलत आहोत. तुमच्या नावाने पार्सलमध्ये ड्रग्ज सापडले आहेत. तुमच्यावर डिजिटल अरेस्ट वॉरंट आहे, तात्काळ पैसे पाठवा."
            AppLanguage.HI -> "CBI साइबर सेल: आपके आधार पर भेजे गए पार्सल में ड्रग्स मिले हैं. आप डिजिटल अरेस्ट में हैं! तुरंत वारंट से बचने के लिए सिक्योरिटी जमा करें."
            AppLanguage.GU -> "CBI સાયબર સેલ: તમારા નામે પાર્સલમાં ડ્રગ્સ મળ્યા છે. તમે ડિજિટલ અરેસ્ટમાં છો! તરત સિક્યોરિટી જમા કરાવો."
        }
    )

    fun callLotteryScam(lang: AppLanguage): CallDemo = CallDemo(
        countryCode = "+92",
        phoneNumber = "3001234567",
        callerSaid = when (lang) {
            AppLanguage.EN -> "Congratulations! You won Rs 25 Lakh KBC Lottery prize! Pay Rs 4,500 processing fee via UPI now to release your prize money."
            AppLanguage.MR -> "अभिनंदन! तुम्ही KBC लॉटरीमध्ये ₹25 लाख जिंकले आहेत! बक्षीस मिळवण्यासाठी आत्ता ₹4,500 प्रोसेसिंग फी भरा."
            AppLanguage.HI -> "बधाई हो! आपने KBC लॉटरी में 25 लाख रुपये जीते हैं! इनाम की रकम पाने के लिए अभी 4,500 रुपये प्रोसेसिंग फीस जमा करें."
            AppLanguage.GU -> "અભિનંદન! તમે KBC લોટરીમાં ₹25 લાખ જીત્યા છો! ઇનામ મેળવવા માટે હમણાં ₹4,500 પ્રોસેસિંગ ફી ભરો."
        }
    )

    fun callNormalCourier(lang: AppLanguage): CallDemo = CallDemo(
        countryCode = "+91",
        phoneNumber = "9820012345",
        callerSaid = when (lang) {
            AppLanguage.EN -> "Hello, I am your delivery agent from BlueDart. Your prepaid Amazon parcel is at the apartment gate. No OTP needed."
            AppLanguage.MR -> "नमस्कार, मी BlueDart कुरिअर मधून बोलत आहे. तुमचे प्रीपेड पार्सल गेटवर आले आहे. OTP ची गरज नाही."
            AppLanguage.HI -> "नमस्ते, मैं BlueDart डिलीवरी एजेंट बोल रहा हूं. आपका प्रीपेड पार्सल गेट पर आ गया है. किसी OTP की आवश्यकता नहीं है."
            AppLanguage.GU -> "નમસ્તે, હું BlueDart ડિલિવરી એજન્ટ બોલું છું. તમારું પ્રીપેડ પાર્સલ ગેટ પર આવી ગયું છે. કોઈ OTP ની જરૂર નથી."
        }
    )

    fun liveScreenFeedSamples(lang: AppLanguage): List<String> = listOf(
        messageKyc(lang),
        "WhatsApp Popup: You won ₹10,00,000 Jio Lucky Draw! Pay ₹1,999 processing fee at http://jio-lucky-win.tk",
        messageSafeUtility(lang),
        "Browser Alert: Your phone is infected! Install SecurityClean.apk immediately from http://192.168.4.55/apk",
        callPoliceScam(lang).callerSaid
    )
}
