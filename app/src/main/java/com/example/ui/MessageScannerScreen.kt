package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.MarkChatUnread
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.i18n.AppStrings
import com.example.model.AppLanguage
import com.example.model.ScanResult
import com.example.model.ScanType
import com.example.util.DemoSamples

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MessageScannerScreen(
    input: String,
    activeResult: ScanResult?,
    language: AppLanguage,
    strings: AppStrings,
    onInputChange: (String) -> Unit,
    onScan: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val voiceController = rememberVoiceInputController(
        language = language,
        strings = strings,
        onResultText = { spoken ->
            onInputChange(spoken)
        }
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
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
                        imageVector = Icons.Rounded.MarkChatUnread,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Column {
                        Text(
                            text = strings.msgTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = strings.msgSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                OutlinedTextField(
                    value = input,
                    onValueChange = onInputChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .testTag("message_input"),
                    label = { Text(strings.msgInputLabel) },
                    placeholder = { Text(strings.msgInputPlaceholder) },
                    shape = RoundedCornerShape(14.dp)
                )

                // Paste / Voice / Clear Action Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val clip = readClipboardText(context)
                            if (clip != null) onInputChange(clip)
                            else onShowMessage(strings.clipboardEmptyMsg)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("message_paste_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.ContentPaste, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(strings.pasteBtn, maxLines = 1)
                    }

                    FilledTonalButton(
                        onClick = voiceController.startListening,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("message_voice_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.Mic, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = if (voiceController.isListening) strings.listeningLabel else strings.voiceBtn,
                            maxLines = 1
                        )
                    }

                    if (input.isNotEmpty()) {
                        OutlinedButton(
                            onClick = { onInputChange("") },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Rounded.Clear, contentDescription = strings.clearBtn, modifier = Modifier.size(17.dp))
                        }
                    }
                }

                Button(
                    onClick = onScan,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("message_scan_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(strings.scanNowBtn, style = MaterialTheme.typography.labelLarge)
                }

                Text(
                    text = strings.quickDemosTitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AssistChip(
                        onClick = {
                            onInputChange(DemoSamples.messageKyc(language))
                        },
                        label = { Text(strings.demoKycLabel) },
                        modifier = Modifier.testTag("demo_msg_kyc")
                    )
                    AssistChip(
                        onClick = {
                            onInputChange(DemoSamples.messageFreeLaptop(language))
                        },
                        label = { Text(strings.demoLaptopLabel) },
                        modifier = Modifier.testTag("demo_msg_laptop")
                    )
                    AssistChip(
                        onClick = {
                            onInputChange(DemoSamples.messageHealthAd(language))
                        },
                        label = { Text(strings.demoHealthLabel) },
                        modifier = Modifier.testTag("demo_msg_health")
                    )
                    AssistChip(
                        onClick = {
                            onInputChange(DemoSamples.messageSafeUtility(language))
                        },
                        label = { Text(strings.demoSafeMsgLabel) },
                        modifier = Modifier.testTag("demo_msg_safe")
                    )
                }
            }
        }

        if (activeResult != null && activeResult.scanType == ScanType.MESSAGE) {
            ScanResultBreakdownCard(
                result = activeResult,
                strings = strings,
                language = language
            )
        }
    }
}
