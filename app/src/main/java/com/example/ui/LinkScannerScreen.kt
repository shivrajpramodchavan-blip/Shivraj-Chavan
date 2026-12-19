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
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.ui.theme.SafeCheckMonoFont
import com.example.util.DemoSamples

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LinkScannerScreen(
    urlInput: String,
    activeResult: ScanResult?,
    language: AppLanguage,
    strings: AppStrings,
    onUrlChange: (String) -> Unit,
    onScan: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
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
                        imageVector = Icons.Rounded.Link,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Column {
                        Text(
                            text = strings.linkTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = strings.linkSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                OutlinedTextField(
                    value = urlInput,
                    onValueChange = onUrlChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("link_input"),
                    label = { Text(strings.linkInputLabel) },
                    placeholder = { Text(strings.linkInputPlaceholder) },
                    textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = SafeCheckMonoFont),
                    maxLines = 3,
                    shape = RoundedCornerShape(14.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val clip = readClipboardText(context)
                            if (clip != null) onUrlChange(clip)
                            else onShowMessage(strings.clipboardEmptyMsg)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("link_paste_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.ContentPaste, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(strings.pasteBtn)
                    }

                    if (urlInput.isNotEmpty()) {
                        OutlinedButton(
                            onClick = { onUrlChange("") },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Rounded.Clear, contentDescription = strings.clearBtn, modifier = Modifier.size(17.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(strings.clearBtn)
                        }
                    }
                }

                Button(
                    onClick = onScan,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("link_scan_btn"),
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
                        onClick = { onUrlChange(DemoSamples.LINK_PHISH_SHORT) },
                        label = { Text(strings.demoPhishShortLabel) },
                        modifier = Modifier.testTag("demo_link_phish")
                    )
                    AssistChip(
                        onClick = { onUrlChange(DemoSamples.LINK_LOOKALIKE) },
                        label = { Text(strings.demoLookalikeLabel) },
                        modifier = Modifier.testTag("demo_link_lookalike")
                    )
                    AssistChip(
                        onClick = { onUrlChange(DemoSamples.LINK_OFFICIAL_CYBER) },
                        label = { Text(strings.demoOfficialCyberLabel) },
                        modifier = Modifier.testTag("demo_link_cyber")
                    )
                    AssistChip(
                        onClick = { onUrlChange(DemoSamples.LINK_OFFICIAL_BANK) },
                        label = { Text(strings.demoOfficialBankLabel) },
                        modifier = Modifier.testTag("demo_link_sbi")
                    )
                }
            }
        }

        if (activeResult != null && activeResult.scanType == ScanType.LINK) {
            ScanResultBreakdownCard(
                result = activeResult,
                strings = strings,
                language = language
            )
        }
    }
}
