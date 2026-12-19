package com.example.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.Emergency
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PhoneInTalk
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.i18n.AppStrings
import com.example.model.AppLanguage
import com.example.model.ScanResult
import com.example.model.ScanType
import com.example.ui.theme.LocalRiskColors
import com.example.ui.theme.SafeCheckMonoFont
import com.example.util.DemoSamples

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CallShieldScreen(
    countryCode: String,
    phoneNumber: String,
    callerTranscript: String,
    activeResult: ScanResult?,
    language: AppLanguage,
    strings: AppStrings,
    onCountryCodeChange: (String) -> Unit,
    onPhoneNumberChange: (String) -> Unit,
    onTranscriptChange: (String) -> Unit,
    onLoadDemoCall: (String, String, String) -> Unit,
    onScan: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val riskColors = LocalRiskColors.current
    val countryCodes = listOf("+91", "+1", "+44", "+92", "+971", "+234")
    var codeMenuExpanded by remember { mutableStateOf(false) }

    val voiceController = rememberVoiceInputController(
        language = language,
        strings = strings,
        onResultText = { spoken -> onTranscriptChange(spoken) }
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Prominent 1930 Cyber Helpline SOS Card
        Card(
            shape = RoundedCornerShape(22.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("sos_1930_card")
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            listOf(riskColors.sosBannerStart, riskColors.sosBannerEnd)
                        )
                    )
                    .padding(18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color.White.copy(alpha = 0.18f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Emergency,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = strings.sosBadge,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Text(
                        text = strings.sosTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = strings.sosDesc,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFFEE2E2)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:1930"))
                                runCatching { context.startActivity(dialIntent) }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color(0xFF991B1B)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("call_1930_btn")
                        ) {
                            Icon(Icons.Rounded.Call, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(strings.sosCallBtn, fontWeight = FontWeight.Bold, maxLines = 1)
                        }

                        OutlinedButton(
                            onClick = {
                                val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://cybercrime.gov.in"))
                                runCatching { context.startActivity(webIntent) }
                            },
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.6f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("open_cybercrime_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(17.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(strings.sosPortalBtn, maxLines = 1)
                        }
                    }
                }
            }
        }

        // Call Input Card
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
                        imageVector = Icons.Rounded.PhoneInTalk,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Column {
                        Text(
                            text = strings.callTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = strings.callSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Country Code + Number Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ExposedDropdownMenuBox(
                        expanded = codeMenuExpanded,
                        onExpandedChange = { codeMenuExpanded = !codeMenuExpanded },
                        modifier = Modifier.width(114.dp)
                    ) {
                        OutlinedTextField(
                            value = countryCode,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(strings.countryCodeLabel) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = codeMenuExpanded) },
                            textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = SafeCheckMonoFont),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        )
                        ExposedDropdownMenu(
                            expanded = codeMenuExpanded,
                            onDismissRequest = { codeMenuExpanded = false }
                        ) {
                            countryCodes.forEach { code ->
                                DropdownMenuItem(
                                    text = { Text(code, fontFamily = SafeCheckMonoFont) },
                                    onClick = {
                                        onCountryCodeChange(code)
                                        codeMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = phoneNumber,
                        onValueChange = onPhoneNumberChange,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("caller_phone_input"),
                        label = { Text(strings.callerPhoneLabel) },
                        placeholder = { Text(strings.callerPhonePlaceholder) },
                        textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = SafeCheckMonoFont),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                }

                OutlinedTextField(
                    value = callerTranscript,
                    onValueChange = onTranscriptChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(124.dp)
                        .testTag("caller_said_input"),
                    label = { Text(strings.callerSaidLabel) },
                    placeholder = { Text(strings.callerSaidPlaceholder) },
                    shape = RoundedCornerShape(14.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val clip = readClipboardText(context)
                            if (clip != null) onTranscriptChange(clip)
                            else onShowMessage(strings.clipboardEmptyMsg)
                        },
                        modifier = Modifier.weight(1f),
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
                            .testTag("call_voice_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.Mic, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = if (voiceController.isListening) strings.listeningLabel else strings.voiceBtn,
                            maxLines = 1
                        )
                    }

                    if (callerTranscript.isNotEmpty() || phoneNumber.isNotEmpty()) {
                        OutlinedButton(
                            onClick = {
                                onPhoneNumberChange("")
                                onTranscriptChange("")
                            },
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
                        .testTag("call_scan_btn"),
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
                            val d = DemoSamples.callBankScam(language)
                            onLoadDemoCall(d.countryCode, d.phoneNumber, d.callerSaid)
                        },
                        label = { Text(strings.demoCallBankLabel) },
                        modifier = Modifier.testTag("demo_call_bank")
                    )
                    AssistChip(
                        onClick = {
                            val d = DemoSamples.callPoliceScam(language)
                            onLoadDemoCall(d.countryCode, d.phoneNumber, d.callerSaid)
                        },
                        label = { Text(strings.demoCallPoliceLabel) },
                        modifier = Modifier.testTag("demo_call_police")
                    )
                    AssistChip(
                        onClick = {
                            val d = DemoSamples.callLotteryScam(language)
                            onLoadDemoCall(d.countryCode, d.phoneNumber, d.callerSaid)
                        },
                        label = { Text(strings.demoCallLotteryLabel) },
                        modifier = Modifier.testTag("demo_call_lottery")
                    )
                    AssistChip(
                        onClick = {
                            val d = DemoSamples.callNormalCourier(language)
                            onLoadDemoCall(d.countryCode, d.phoneNumber, d.callerSaid)
                        },
                        label = { Text(strings.demoCallCourierLabel) },
                        modifier = Modifier.testTag("demo_call_courier")
                    )
                }
            }
        }

        if (activeResult != null && activeResult.scanType == ScanType.CALL) {
            ScanResultBreakdownCard(
                result = activeResult,
                strings = strings,
                language = language
            )
        }
    }
}
