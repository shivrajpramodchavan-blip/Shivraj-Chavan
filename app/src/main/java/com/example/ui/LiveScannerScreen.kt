package com.example.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
import androidx.camera.core.CameraSelector
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.Monitor
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.i18n.AppStrings
import com.example.model.AppLanguage
import com.example.model.LiveScanMode
import com.example.model.ScanResult
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import java.util.concurrent.Executors

@Composable
fun LiveScannerScreen(
    mode: LiveScanMode,
    liveCameraActive: Boolean,
    liveCameraDetectedText: String,
    liveCameraResult: ScanResult?,
    liveScreenWatchActive: Boolean,
    liveScreenInput: String,
    liveScreenResult: ScanResult?,
    language: AppLanguage,
    strings: AppStrings,
    onSelectMode: (LiveScanMode) -> Unit,
    onSetCameraActive: (Boolean) -> Unit,
    onLiveCameraTextDetected: (String) -> Unit,
    onTestLiveCameraDemo: () -> Unit,
    onStartLiveScreenWatch: () -> Unit,
    onStopLiveScreenWatch: () -> Unit,
    onLiveScreenInputChange: (String) -> Unit,
    onScanLiveScreenText: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = mode == LiveScanMode.CAMERA,
                onClick = { onSelectMode(LiveScanMode.CAMERA) },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                icon = {
                    Icon(Icons.Rounded.Videocam, contentDescription = null, modifier = Modifier.size(18.dp))
                },
                modifier = Modifier.testTag("live_mode_camera")
            ) {
                Text(strings.modeLiveCameraTab, maxLines = 1)
            }
            SegmentedButton(
                selected = mode == LiveScanMode.SCREEN,
                onClick = { onSelectMode(LiveScanMode.SCREEN) },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                icon = {
                    Icon(Icons.Rounded.Monitor, contentDescription = null, modifier = Modifier.size(18.dp))
                },
                modifier = Modifier.testTag("live_mode_screen")
            ) {
                Text(strings.modeLiveScreenTab, maxLines = 1)
            }
        }

        if (mode == LiveScanMode.CAMERA) {
            LiveCameraSection(
                liveCameraActive = liveCameraActive,
                detectedText = liveCameraDetectedText,
                result = liveCameraResult,
                language = language,
                strings = strings,
                onSetCameraActive = onSetCameraActive,
                onLiveCameraTextDetected = onLiveCameraTextDetected,
                onTestDemoFeed = onTestLiveCameraDemo
            )
        } else {
            LiveScreenSection(
                watchActive = liveScreenWatchActive,
                screenInput = liveScreenInput,
                result = liveScreenResult,
                language = language,
                strings = strings,
                onStartWatch = onStartLiveScreenWatch,
                onStopWatch = onStopLiveScreenWatch,
                onInputChange = onLiveScreenInputChange,
                onScanNow = onScanLiveScreenText,
                onShowMessage = onShowMessage
            )
        }
    }
}

@OptIn(ExperimentalGetImage::class)
@Composable
private fun LiveCameraSection(
    liveCameraActive: Boolean,
    detectedText: String,
    result: ScanResult?,
    language: AppLanguage,
    strings: AppStrings,
    onSetCameraActive: (Boolean) -> Unit,
    onLiveCameraTextDetected: (String) -> Unit,
    onTestDemoFeed: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
        if (granted) {
            onSetCameraActive(true)
        }
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.CameraAlt,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Column {
                    Text(
                        text = strings.liveCamTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = strings.liveCamSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Camera Viewfinder Container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(225.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFF1F140E))
                    .border(
                        width = 2.dp,
                        color = if (liveCameraActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                        shape = RoundedCornerShape(18.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (liveCameraActive && hasPermission) {
                    val analysisExecutor = remember { Executors.newSingleThreadExecutor() }
                    val recognizer = remember { TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS) }
                    var lastAnalyzeTime by remember { mutableLongStateOf(0L) }

                    DisposableEffect(Unit) {
                        onDispose {
                            runCatching { recognizer.close() }
                            analysisExecutor.shutdown()
                        }
                    }

                    AndroidView(
                        factory = { ctx ->
                            val previewView = PreviewView(ctx).apply {
                                scaleType = PreviewView.ScaleType.FILL_CENTER
                            }
                            val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
                            cameraProviderFuture.addListener({
                                val cameraProvider = runCatching { cameraProviderFuture.get() }.getOrNull()
                                    ?: return@addListener
                                val preview = Preview.Builder().build().also {
                                    it.surfaceProvider = previewView.surfaceProvider
                                }
                                val imageAnalysis = ImageAnalysis.Builder()
                                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                                    .build()
                                    .also { analysis ->
                                        analysis.setAnalyzer(analysisExecutor) { imageProxy ->
                                            val now = System.currentTimeMillis()
                                            val mediaImage = imageProxy.image
                                            if (mediaImage != null && (now - lastAnalyzeTime) >= 1100L) {
                                                lastAnalyzeTime = now
                                                val inputImage = InputImage.fromMediaImage(
                                                    mediaImage,
                                                    imageProxy.imageInfo.rotationDegrees
                                                )
                                                recognizer.process(inputImage)
                                                    .addOnSuccessListener { visionText ->
                                                        val txt = visionText.text.orEmpty().trim()
                                                        if (txt.isNotBlank()) {
                                                            onLiveCameraTextDetected(txt)
                                                        }
                                                    }
                                                    .addOnCompleteListener {
                                                        imageProxy.close()
                                                    }
                                            } else {
                                                imageProxy.close()
                                            }
                                        }
                                    }

                                runCatching {
                                    cameraProvider.unbindAll()
                                    cameraProvider.bindToLifecycle(
                                        lifecycleOwner,
                                        CameraSelector.DEFAULT_BACK_CAMERA,
                                        preview,
                                        imageAnalysis
                                    )
                                }
                            }, ContextCompat.getMainExecutor(ctx))
                            previewView
                        },
                        modifier = Modifier.fillMaxSize()
                    )

                    // Live Scanner Frame Reticle Badge
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xCCEA580C),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(Color.White)
                            )
                            Text(
                                text = "LIVE OCR",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Videocam,
                            contentDescription = null,
                            tint = Color(0xFFFDBA74),
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = strings.liveCamPermissionHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFFFEDD5)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        if (liveCameraActive) {
                            onSetCameraActive(false)
                        } else if (hasPermission) {
                            onSetCameraActive(true)
                        } else {
                            permissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (liveCameraActive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("live_camera_toggle_btn")
                ) {
                    Icon(
                        imageVector = if (liveCameraActive) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (liveCameraActive) strings.liveCamStopBtn else strings.liveCamStartBtn,
                        maxLines = 1
                    )
                }

                FilledTonalButton(
                    onClick = onTestDemoFeed,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("live_camera_demo_btn")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(strings.liveCamDemoBtn, maxLines = 1)
                }
            }

            if (detectedText.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = strings.liveCamDetectedLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = detectedText,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }

    if (result != null) {
        ScanResultBreakdownCard(
            result = result,
            strings = strings,
            language = language
        )
    }
}

@Composable
private fun LiveScreenSection(
    watchActive: Boolean,
    screenInput: String,
    result: ScanResult?,
    language: AppLanguage,
    strings: AppStrings,
    onStartWatch: () -> Unit,
    onStopWatch: () -> Unit,
    onInputChange: (String) -> Unit,
    onScanNow: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val statusBorder by animateColorAsState(
        targetValue = if (watchActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
        label = "live_screen_border"
    )

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, statusBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Monitor,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Column {
                    Text(
                        text = strings.liveScreenTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = strings.liveScreenSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Live Screen Status Banner
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (watchActive) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(if (watchActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                    Text(
                        text = if (watchActive) screenInput.ifBlank { strings.liveScreenWaitingText } else strings.liveScreenWaitingText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Button(
                onClick = { if (watchActive) onStopWatch() else onStartWatch() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (watchActive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("live_screen_watch_btn")
            ) {
                Icon(
                    imageVector = if (watchActive) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (watchActive) strings.liveScreenStopBtn else strings.liveScreenStartBtn,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            OutlinedTextField(
                value = screenInput,
                onValueChange = onInputChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(115.dp)
                    .testTag("live_screen_input"),
                label = { Text(strings.liveScreenCaptureInputLabel) },
                placeholder = { Text(strings.liveScreenCaptureInputHint) },
                shape = RoundedCornerShape(14.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        val clip = readClipboardText(context)
                        if (clip != null) {
                            onInputChange(clip)
                        } else {
                            onShowMessage(strings.clipboardEmptyMsg)
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.ContentPaste, contentDescription = null, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.pasteBtn, maxLines = 1)
                }

                Button(
                    onClick = onScanNow,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1.4f)
                        .testTag("live_screen_scan_btn")
                ) {
                    Text(strings.liveScreenPasteAnalyzeBtn, maxLines = 1)
                }
            }
        }
    }

    if (result != null) {
        ScanResultBreakdownCard(
            result = result,
            strings = strings,
            language = language
        )
    }
}
