// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Pourya FA
package app.nagisumi.messages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import app.nagisumi.core.design.theme.NgColors
import app.nagisumi.core.design.theme.NgRadius
import app.nagisumi.core.design.theme.NgSpace
import app.nagisumi.core.design.theme.NgType

@Composable
internal fun ComposeMessageScreen(onOpenMessaging: (String, String) -> Boolean) {
    // Deliberately not rememberSaveable: drafts never enter saved instance state or backups.
    var number by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var failed by remember { mutableStateOf(false) }
    var showingAbout by remember { mutableStateOf(false) }
    val validRecipient = remember(number) { SmsDraft.recipient(number) }
    val numberError = number.isNotBlank() && validRecipient == null
    val bodyError = body.length > SmsDraft.MAX_BODY_LENGTH

    Column(
        Modifier
            .fillMaxSize()
            .background(NgColors.Background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = NgSpace.screenH, vertical = NgSpace.xl),
        verticalArrangement = Arrangement.spacedBy(NgSpace.m),
    ) {
        Text(stringResource(R.string.compose_title), style = NgType.title)
        Text(stringResource(R.string.compose_hint), color = NgColors.TextSecondary)
        OutlinedTextField(
            value = number,
            onValueChange = { number = it; failed = false },
            label = { Text(stringResource(R.string.recipient_label)) },
            isError = numberError,
            supportingText = {
                if (numberError) Text(stringResource(R.string.recipient_invalid))
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                autoCorrectEnabled = false,
            ),
            textStyle = NgType.body.copy(textDirection = TextDirection.Ltr),
            shape = NgRadius.Card,
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = body,
            onValueChange = { body = it; failed = false },
            label = { Text(stringResource(R.string.message_label)) },
            isError = bodyError,
            supportingText = {
                if (bodyError) Text(stringResource(R.string.message_too_long))
            },
            minLines = 4,
            maxLines = 8,
            shape = NgRadius.Card,
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            enabled = validRecipient != null && SmsDraft.hasBody(body),
            onClick = { failed = !onOpenMessaging(number, body) },
        ) {
            Text(stringResource(R.string.open_messaging))
        }
        if (failed) {
            Text(
                stringResource(R.string.no_messaging_app),
                color = NgColors.Danger,
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
            )
        }
        Text(stringResource(R.string.privacy_hint), color = NgColors.TextSecondary)
        TextButton(
            enabled = number.isNotEmpty() || body.isNotEmpty(),
            onClick = { number = ""; body = ""; failed = false },
        ) {
            Text(stringResource(R.string.clear_draft))
        }
        TextButton(onClick = { showingAbout = true }) { Text(stringResource(R.string.about_title)) }
    }
    if (showingAbout) {
        AlertDialog(
            onDismissRequest = { showingAbout = false },
            title = { Text(stringResource(R.string.about_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(NgSpace.s)) {
                    Text(stringResource(R.string.about_text))
                    Text(stringResource(R.string.about_license))
                }
            },
            confirmButton = {
                TextButton(onClick = { showingAbout = false }) {
                    Text(stringResource(android.R.string.ok))
                }
            },
        )
    }
}
