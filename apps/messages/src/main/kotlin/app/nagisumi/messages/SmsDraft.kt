// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Pourya FA
package app.nagisumi.messages

internal object SmsDraft {
    const val MAX_BODY_LENGTH = 10_000

    /** Accept ordinary display formatting, but never multiple recipients or URI syntax. */
    fun recipient(input: String): String? {
        if (input.length > 64) return null
        val number = StringBuilder()
        val text = input.trim()
        for ((index, char) in text.withIndex()) {
            when {
                char.isDigit() -> number.append(char.digitToInt())
                char == '+' && index == 0 -> number.append(char)
                char == ' ' || char == '\u00a0' || char == '\u202f' -> Unit
                char == '-' || char == '(' || char == ')' || char == '.' -> Unit
                else -> return null
            }
        }
        val minLength = if (number.startsWith("+")) 8 else 7
        val digits = number.count(Char::isDigit)
        return number.toString().takeIf { digits in minLength..15 }
    }

    fun hasBody(body: String): Boolean = body.isNotBlank() && body.length <= MAX_BODY_LENGTH
}
