// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Pourya FA
package app.nagisumi.messages

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SmsDraftTest {
    @Test
    fun acceptsFormattedLocalAndInternationalNumbers() {
        assertEquals("+12025550123", SmsDraft.recipient(" +1 (202) 555-0123 "))
        assertEquals("2025550123", SmsDraft.recipient("۲۰۲.۵۵۵.۰۱۲۳"))
        assertEquals("+12025550123", SmsDraft.recipient("+١\u00a0٢٠٢\u202f٥٥٥٠١٢٣"))
    }

    @Test
    fun rejectsUriSyntaxServiceCodesExtensionsAndMultipleRecipients() {
        for (value in listOf(
            "*#06#", "911", "+1234567", "1234567890123456", "2025550123 x12",
            "2025550123;2025550124", "2025550123,2025550124", "smsto:2025550123",
            "2025550123?sms_body=injected", "2025550123%3B2025550124", "20+25550123",
            "２０２５５５０１２３".repeat(7),
        )) {
            assertNull(value, SmsDraft.recipient(value))
        }
        assertNull(SmsDraft.recipient("202\n5550123"))
    }

    @Test
    fun validatesBodyWithoutChangingItsContent() {
        assertTrue(SmsDraft.hasBody("Synthetic draft\nSecond line"))
        assertTrue(SmsDraft.hasBody("x".repeat(SmsDraft.MAX_BODY_LENGTH)))
        assertFalse(SmsDraft.hasBody("  \n"))
        assertFalse(SmsDraft.hasBody("x".repeat(SmsDraft.MAX_BODY_LENGTH + 1)))
    }
}
