# Fraud Scanner (फ्रॉड स्कॅनर)

**Fraud Scanner** is a native Android app built with **Kotlin, Jetpack Compose, and Material 3** to protect users from digital scams, fake news/ads, suspicious screenshots, phishing links, fake calls, live screen scams, and live camera threats.

## Key Features

- **Name & 10-Digit Mobile Login:** Sign in using your full name (e.g. `Shivraj Chavan` / `उदा. शिवराज चव्हाण`) and 10-digit mobile number with quick demo OTP **`1234`**. No Gmail required.
- **Warm Light Aesthetic UI:** Clean Orange, White, and soft Skin/Peach theme (`#EA580C`, `#FFF8F2`, `#FFFFFF`, `#FFEFE3`).
- **4-Language Support:** Instant switching between **English (EN)**, **मराठी (मर)**, **हिन्दी (हिं)**, and **ગુજરાતી (ગુજ)**.
- **3 Live Scam Counters:** Track **Scams Exposed (High Risk)**, **Suspicious (Caution)**, and **Safe Verified** counts in real time.
- **Message, News & Ad Scanner:** Paste text or use voice input to analyze SMS, WhatsApp forwards, and health/lottery ad claims.
- **Phishing & Link Scanner:** Detect shortened URLs, HTTP links, risky TLDs, lookalike domains, and phishing parameters.
- **Screenshot & Photo OCR:** Upload a screenshot, snap a photo, or try the built-in sample scam screenshot using on-device ML Kit OCR (Latin + Devanagari).
- **Live Camera & Live Screen Shield:** Scan real-world text with CameraX + ML Kit or monitor live screen alert feeds in real time.
- **Fake Call Shield & 1930 SOS Card:** Check suspicious caller numbers/transcripts and access quick **1930** cyber helpline actions.
- **0–100% Risk Score & History:** Animated arc gauge, "Why Flagged?" red-flag breakdown, local Room database history, and a toggleable Floating Quick-Check Bar.

## Download & Install APK

An automated GitHub Actions workflow (`.github/workflows/build-apk.yml`) builds **`Fraud-Scanner.apk`** on every push:

1. Open the **Releases** section on the right side of this GitHub repository and select **`Fraud Scanner APK (Latest)`** to download **`Fraud-Scanner.apk`**.
   - Alternatively, go to the **Actions** tab → open the latest **Build Fraud Scanner APK** run → download **`fraud-scanner-debug-apk`**.
2. Transfer/open the APK on your Android phone (Android 7.0 / API 24+).
3. Allow **Install from unknown sources** when prompted and install **Fraud Scanner**.

## Build Locally

```bash
./gradlew assembleDebug
```

The generated APK will be saved at `app/build/outputs/apk/debug/app-debug.apk`.
