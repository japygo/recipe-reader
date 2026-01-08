package com.japygo.recipereader.core.util

object KoreanChosungSearch {
    private const val HANGUL_BASE = 0xAC00
    private const val HANGUL_END = 0xD7A3
    private const val CHOSUNG_BASE = 588
    private val CHOSUNG = charArrayOf(
        'ㄱ', 'ㄲ', 'ㄴ', 'ㄷ', 'ㄸ', 'ㄹ', 'ㅁ', 'ㅂ', 'ㅃ', 'ㅅ',
        'ㅆ', 'ㅇ', 'ㅈ', 'ㅉ', 'ㅊ', 'ㅋ', 'ㅌ', 'ㅍ', 'ㅎ'
    )

    fun match(query: String, target: String): Boolean {
        if (query.isEmpty()) return true
        
        // If query contains non-Chosung characters (e.g., complete Hangul), use standard contains
        if (query.any { it !in CHOSUNG }) {
            return target.contains(query, ignoreCase = true)
        }

        val targetChosung = getChosungString(target)
        // Check if the Chosung string contains the query
        return targetChosung.contains(query)
    }

    private fun getChosungString(text: String): String {
        return text.map { c ->
            if (c.code in HANGUL_BASE..HANGUL_END) {
                val index = (c.code - HANGUL_BASE) / CHOSUNG_BASE
                CHOSUNG[index]
            } else {
                c // Keep non-Hangul characters as they are
            }
        }.joinToString("")
    }
}
