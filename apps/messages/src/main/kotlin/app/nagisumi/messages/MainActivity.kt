// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Pourya FA
package app.nagisumi.messages

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import app.nagisumi.core.design.theme.NagisumiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NagisumiTheme {
                ComposeMessageScreen(onOpenMessaging = ::openMessaging)
            }
        }
    }

    private fun openMessaging(number: String, body: String): Boolean {
        val recipient = SmsDraft.recipient(number) ?: return false
        if (!SmsDraft.hasBody(body)) return false
        val intent = Intent(Intent.ACTION_SENDTO, Uri.fromParts("smsto", recipient, null))
            .putExtra("sms_body", body)
        return try {
            // This opens the other app's composer. Only that app can send the SMS.
            startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            false
        } catch (_: SecurityException) {
            false
        }
    }
}
