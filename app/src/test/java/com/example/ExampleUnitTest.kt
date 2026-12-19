package com.example

import com.example.domain.ScamAnalyzer
import com.example.model.AppLanguage
import com.example.model.RedFlag
import com.example.model.RiskLevel
import com.example.util.DemoSamples
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `kyc scam message scores high risk`() {
        val result = ScamAnalyzer.analyzeMessage(DemoSamples.messageKyc(AppLanguage.EN))
        assertEquals(RiskLevel.HIGH_RISK, result.riskLevel)
        assertTrue(result.riskScore >= 65)
        assertTrue(result.triggeredFlags.contains(RedFlag.BANK_KYC_IMPERSONATION))
    }

    @Test
    fun `safe utility message scores safe`() {
        val result = ScamAnalyzer.analyzeMessage(DemoSamples.messageSafeUtility(AppLanguage.EN))
        assertEquals(RiskLevel.SAFE, result.riskLevel)
        assertTrue(result.riskScore < 30)
    }

    @Test
    fun `phishing link and official cybercrime link score accurately`() {
        val phish = ScamAnalyzer.analyzeUrl(DemoSamples.LINK_PHISH_SHORT)
        assertEquals(RiskLevel.HIGH_RISK, phish.riskLevel)
        assertTrue(phish.triggeredFlags.contains(RedFlag.URL_SHORTENER))

        val official = ScamAnalyzer.analyzeUrl(DemoSamples.LINK_OFFICIAL_CYBER)
        assertEquals(RiskLevel.SAFE, official.riskLevel)
        assertTrue(official.riskScore < 20)
    }

    @Test
    fun `scam call vs normal courier call score accurately`() {
        val policeDemo = DemoSamples.callPoliceScam(AppLanguage.EN)
        val scamResult = ScamAnalyzer.analyzeCall(policeDemo.countryCode, policeDemo.phoneNumber, policeDemo.callerSaid)
        assertEquals(RiskLevel.HIGH_RISK, scamResult.riskLevel)
        assertTrue(scamResult.triggeredFlags.contains(RedFlag.FAKE_AUTHORITY_ARREST))

        val courierDemo = DemoSamples.callNormalCourier(AppLanguage.EN)
        val safeResult = ScamAnalyzer.analyzeCall(courierDemo.countryCode, courierDemo.phoneNumber, courierDemo.callerSaid)
        assertEquals(RiskLevel.SAFE, safeResult.riskLevel)
    }
}
