package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DocumentScanner
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.MarkChatUnread
import androidx.compose.material.icons.outlined.PhoneInTalk
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.MarkChatUnread
import androidx.compose.material.icons.rounded.PhoneInTalk
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.i18n.StringsProvider
import com.example.model.MainTab
import com.example.model.TextScanMode
import com.example.ui.CallShieldScreen
import com.example.ui.FloatingQuickCheckBar
import com.example.ui.HistoryScreen
import com.example.ui.LinkScannerScreen
import com.example.ui.LiveScannerScreen
import com.example.ui.LoginScreen
import com.example.ui.MessageScannerScreen
import com.example.ui.SafeCheckTopHeader
import com.example.ui.ScanResultDialog
import com.example.ui.ScreenshotOcrScreen
import com.example.ui.theme.SafeCheckTheme
import com.example.viewmodel.SafeCheckViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SafeCheckTheme {
                SafeCheckRoot()
            }
        }
    }
}

@Composable
fun SafeCheckRoot(
    viewModel: SafeCheckViewModel = viewModel()
) {
    val session by viewModel.userSession.collectAsStateWithLifecycle()
    val language by viewModel.appLanguage.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val history by viewModel.scanHistory.collectAsStateWithLifecycle()
    val counters by viewModel.scamCounters.collectAsStateWithLifecycle()
    val strings = StringsProvider.get(language)

    if (!session.isLoggedIn) {
        LoginScreen(
            uiState = uiState,
            language = language,
            strings = strings,
            onSelectLanguage = viewModel::setLanguage,
            onNameChange = viewModel::updateFullNameInput,
            onMobileChange = viewModel::updateMobileInput,
            onRequestOtp = {
                viewModel.requestDemoOtp(
                    invalidNameMsg = strings.invalidNameError,
                    invalidMobileMsg = strings.invalidMobileError
                )
            },
            onOtpChange = viewModel::updateOtpInput,
            onFillDemoOtp = viewModel::fillDemoOtp,
            onVerifyLogin = {
                viewModel.verifyOtpAndLogin(strings.invalidOtpError)
            },
            onBackToIdentity = viewModel::resetOtpStep
        )
        return
    }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.feedbackMessage) {
        val msg = uiState.feedbackMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearFeedback()
        }
    }

    if (uiState.activeTab != MainTab.SCAN) {
        BackHandler {
            viewModel.selectTab(MainTab.SCAN)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            SafeCheckTopHeader(
                strings = strings,
                language = language,
                session = session,
                counters = counters,
                quickBarEnabled = uiState.quickBarEnabled,
                onSelectLanguage = viewModel::setLanguage,
                onToggleQuickBar = viewModel::toggleQuickBar,
                onLogout = viewModel::logout
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 4.dp
            ) {
                val navItems = listOf(
                    Triple(MainTab.SCAN, strings.navScan, Pair(Icons.Rounded.MarkChatUnread, Icons.Outlined.MarkChatUnread)),
                    Triple(MainTab.SCREENSHOT, strings.navScreenshot, Pair(Icons.Rounded.DocumentScanner, Icons.Outlined.DocumentScanner)),
                    Triple(MainTab.LIVE, strings.navLive, Pair(Icons.Rounded.Videocam, Icons.Outlined.Videocam)),
                    Triple(MainTab.CALLS, strings.navCalls, Pair(Icons.Rounded.PhoneInTalk, Icons.Outlined.PhoneInTalk)),
                    Triple(MainTab.HISTORY, strings.navHistory, Pair(Icons.Rounded.History, Icons.Outlined.History))
                )
                navItems.forEach { (tab, label, icons) ->
                    val selected = uiState.activeTab == tab
                    NavigationBarItem(
                        selected = selected,
                        onClick = { viewModel.selectTab(tab) },
                        icon = {
                            Icon(
                                imageVector = if (selected) icons.first else icons.second,
                                contentDescription = label
                            )
                        },
                        label = {
                            Text(
                                text = label,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxWidth()
                ) {
                    Crossfade(
                        targetState = uiState.activeTab,
                        label = "tab_crossfade"
                    ) { tab ->
                        when (tab) {
                            MainTab.SCAN -> {
                                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                                    SingleChoiceSegmentedButtonRow(
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        SegmentedButton(
                                            selected = uiState.textScanMode == TextScanMode.MESSAGE,
                                            onClick = { viewModel.selectTextScanMode(TextScanMode.MESSAGE) },
                                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                                            icon = {
                                                Icon(
                                                    Icons.Rounded.MarkChatUnread,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            },
                                            modifier = Modifier.testTag("scan_mode_message")
                                        ) {
                                            Text(strings.modeMessageTab, maxLines = 1)
                                        }
                                        SegmentedButton(
                                            selected = uiState.textScanMode == TextScanMode.LINK,
                                            onClick = { viewModel.selectTextScanMode(TextScanMode.LINK) },
                                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                                            icon = {
                                                Icon(
                                                    Icons.Rounded.Link,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            },
                                            modifier = Modifier.testTag("scan_mode_link")
                                        ) {
                                            Text(strings.modeLinkTab, maxLines = 1)
                                        }
                                    }

                                    if (uiState.textScanMode == TextScanMode.MESSAGE) {
                                        MessageScannerScreen(
                                            input = uiState.messageInput,
                                            activeResult = uiState.activeResult,
                                            language = language,
                                            strings = strings,
                                            onInputChange = viewModel::updateMessageInput,
                                            onScan = { viewModel.scanMessage(strings.enterContentMsg) },
                                            onShowMessage = viewModel::showFeedback
                                        )
                                    } else {
                                        LinkScannerScreen(
                                            urlInput = uiState.linkInput,
                                            activeResult = uiState.activeResult,
                                            language = language,
                                            strings = strings,
                                            onUrlChange = viewModel::updateLinkInput,
                                            onScan = { viewModel.scanLink(strings.enterContentMsg) },
                                            onShowMessage = viewModel::showFeedback
                                        )
                                    }
                                }
                            }
                            MainTab.SCREENSHOT -> ScreenshotOcrScreen(
                                imageUri = uiState.ocrImageUri,
                                bitmapPreview = uiState.ocrBitmapPreview,
                                extractedText = uiState.ocrExtractedText,
                                ocrInProgress = uiState.ocrInProgress,
                                usedFallback = uiState.ocrUsedFallback,
                                activeResult = uiState.activeResult,
                                language = language,
                                strings = strings,
                                onImagePicked = viewModel::onScreenshotPicked,
                                onPhotoCaptured = viewModel::onPhotoCapturedForOcr,
                                onTrySampleScreenshot = viewModel::loadSampleScamScreenshot,
                                onExtractedTextChange = viewModel::updateOcrExtractedText,
                                onScanExtracted = { viewModel.scanExtractedOcrText(strings.enterContentMsg) }
                            )
                            MainTab.LIVE -> LiveScannerScreen(
                                mode = uiState.liveScanMode,
                                liveCameraActive = uiState.liveCameraActive,
                                liveCameraDetectedText = uiState.liveCameraDetectedText,
                                liveCameraResult = uiState.liveCameraResult,
                                liveScreenWatchActive = uiState.liveScreenWatchActive,
                                liveScreenInput = uiState.liveScreenInput,
                                liveScreenResult = uiState.liveScreenFeedResult,
                                language = language,
                                strings = strings,
                                onSelectMode = viewModel::selectLiveScanMode,
                                onSetCameraActive = viewModel::setLiveCameraActive,
                                onLiveCameraTextDetected = viewModel::onLiveCameraTextFrame,
                                onTestLiveCameraDemo = { viewModel.testLiveCameraDemoFeed(language) },
                                onStartLiveScreenWatch = { viewModel.startLiveScreenWatch(language) },
                                onStopLiveScreenWatch = viewModel::stopLiveScreenWatch,
                                onLiveScreenInputChange = viewModel::updateLiveScreenInput,
                                onScanLiveScreenText = { viewModel.scanLiveScreenText(strings.enterContentMsg) },
                                onShowMessage = viewModel::showFeedback
                            )
                            MainTab.CALLS -> CallShieldScreen(
                                countryCode = uiState.callCountryCode,
                                phoneNumber = uiState.callPhoneNumber,
                                callerTranscript = uiState.callTranscript,
                                activeResult = uiState.activeResult,
                                language = language,
                                strings = strings,
                                onCountryCodeChange = viewModel::updateCallCountryCode,
                                onPhoneNumberChange = viewModel::updateCallPhoneNumber,
                                onTranscriptChange = viewModel::updateCallTranscript,
                                onLoadDemoCall = viewModel::loadDemoCall,
                                onScan = { viewModel.scanCall(strings.enterContentMsg) },
                                onShowMessage = viewModel::showFeedback
                            )
                            MainTab.HISTORY -> HistoryScreen(
                                history = history,
                                language = language,
                                strings = strings,
                                onInspectItem = viewModel::inspectHistoryItem,
                                onDeleteItem = viewModel::deleteHistoryItem,
                                onClearAll = viewModel::clearHistory
                            )
                        }
                    }
                }

                // Extra spacing so content can scroll clear of the Floating Quick Bar
                Spacer(modifier = Modifier.height(if (uiState.quickBarEnabled) 190.dp else 24.dp))
            }

            FloatingQuickCheckBar(
                visible = uiState.quickBarEnabled,
                input = uiState.quickBarInput,
                quickResult = uiState.quickBarResult,
                language = language,
                strings = strings,
                onInputChange = viewModel::updateQuickBarInput,
                onCheck = { viewModel.runQuickBarCheck(strings.enterContentMsg) },
                onOpenDetails = viewModel::openQuickBarDetails,
                onClose = { viewModel.toggleQuickBar(false) },
                onShowMessage = viewModel::showFeedback,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .widthIn(max = 640.dp)
                    .padding(bottom = 10.dp)
            )
        }
    }

    uiState.inspectedHistoryResult?.let { inspected ->
        ScanResultDialog(
            result = inspected,
            strings = strings,
            language = language,
            onDismiss = viewModel::dismissInspectedResult
        )
    }
}
