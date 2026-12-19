package com.example.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.devanagari.DevanagariTextRecognizerOptions
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

data class OcrExtractionResult(
    val text: String,
    val usedFallback: Boolean = false
)

object OcrHelper {

    const val SAMPLE_FALLBACK_TEXT =
        "URGENT SBI-ALERT: Dear Customer, your YONO SBI account will be blocked today! Update KYC & share OTP immediately at http://bit.ly/sbi-kyc-urgent-99"

    suspend fun extractTextFromUri(context: Context, uri: Uri): OcrExtractionResult {
        return try {
            val image = InputImage.fromFilePath(context, uri)
            val recognized = recognizeDualScript(image)
            if (recognized.isNotBlank()) {
                OcrExtractionResult(recognized.trim(), usedFallback = false)
            } else {
                OcrExtractionResult("", usedFallback = false)
            }
        } catch (_: Exception) {
            OcrExtractionResult(SAMPLE_FALLBACK_TEXT, usedFallback = true)
        }
    }

    suspend fun extractTextFromBitmap(bitmap: Bitmap): OcrExtractionResult {
        return try {
            val image = InputImage.fromBitmap(bitmap, 0)
            val recognized = recognizeDualScript(image)
            if (recognized.isNotBlank()) {
                OcrExtractionResult(recognized.trim(), usedFallback = false)
            } else {
                OcrExtractionResult("", usedFallback = false)
            }
        } catch (_: Exception) {
            OcrExtractionResult(SAMPLE_FALLBACK_TEXT, usedFallback = true)
        }
    }

    suspend fun extractTextFromSampleBitmap(bitmap: Bitmap): OcrExtractionResult {
        return try {
            val image = InputImage.fromBitmap(bitmap, 0)
            val recognized = recognizeDualScript(image)
            if (recognized.isNotBlank()) {
                OcrExtractionResult(recognized.trim(), usedFallback = false)
            } else {
                OcrExtractionResult(SAMPLE_FALLBACK_TEXT, usedFallback = true)
            }
        } catch (_: Exception) {
            OcrExtractionResult(SAMPLE_FALLBACK_TEXT, usedFallback = true)
        }
    }

    private suspend fun recognizeDualScript(image: InputImage): String {
        val latinText = runRecognizer(
            image = image,
            client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
        )
        // If Latin text has high confidence / non-empty and looks purely ASCII, return it;
        // otherwise also try Devanagari recognizer for Marathi/Hindi screenshots.
        val devanagariText = runRecognizer(
            image = image,
            client = TextRecognition.getClient(DevanagariTextRecognizerOptions.Builder().build())
        )
        return when {
            devanagariText.any { it in '\u0900'..'\u097F' } -> devanagariText
            latinText.isNotBlank() -> latinText
            else -> devanagariText
        }
    }

    private suspend fun runRecognizer(
        image: InputImage,
        client: com.google.mlkit.vision.text.TextRecognizer
    ): String = suspendCancellableCoroutine { cont ->
        client.process(image)
            .addOnSuccessListener { visionText ->
                client.close()
                if (cont.isActive) cont.resume(visionText.text.orEmpty())
            }
            .addOnFailureListener {
                client.close()
                if (cont.isActive) cont.resume("")
            }
    }

    fun createSampleScamScreenshotBitmap(): Bitmap {
        val width = 960
        val height = 620
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // Clean SMS app background
        canvas.drawColor(Color.parseColor("#F1F5F9"))

        // Top header bar
        val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#0F172A")
        }
        canvas.drawRect(0f, 0f, width.toFloat(), 110f, headerPaint)

        val headerTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 36f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("JX-SBIALT (SMS Alert)", 48f, 68f, headerTextPaint)

        // Message bubble
        val bubblePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
        }
        val bubbleBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#CBD5E1")
            style = Paint.Style.STROKE
            strokeWidth = 3f
        }
        val bubbleRect = RectF(44f, 150f, width - 44f, 540f)
        canvas.drawRoundRect(bubbleRect, 28f, 28f, bubblePaint)
        canvas.drawRoundRect(bubbleRect, 28f, 28f, bubbleBorder)

        val msgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#0F172A")
            textSize = 32f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        }
        val boldRedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#DC2626")
            textSize = 34f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val linkPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#2563EB")
            textSize = 31f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }

        canvas.drawText("URGENT SBI-ALERT:", 80f, 215f, boldRedPaint)
        canvas.drawText("Dear Customer, your YONO SBI", 80f, 275f, msgPaint)
        canvas.drawText("account will be blocked today!", 80f, 325f, msgPaint)
        canvas.drawText("Update KYC & share OTP immediately:", 80f, 385f, msgPaint)
        canvas.drawText("http://bit.ly/sbi-kyc-urgent-99", 80f, 450f, linkPaint)

        val timePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#64748B")
            textSize = 24f
        }
        canvas.drawText("10:42 AM • Received via SMS", 80f, 505f, timePaint)

        return bitmap
    }
}
