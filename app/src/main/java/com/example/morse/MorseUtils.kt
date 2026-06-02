package com.example.morse

import java.util.Locale

object MorseUtils {
    val charToMorse = mapOf(
        'A' to ".-", 'B' to "-...", 'C' to "-.-.", 'D' to "-..", 'E' to ".",
        'F' to "..-.", 'G' to "--.", 'H' to "....", 'I' to "..", 'J' to ".---",
        'K' to "-.-", 'L' to ".-..", 'M' to "--", 'N' to "-.", 'O' to "---",
        'P' to ".--.", 'Q' to "--.-", 'R' to ".-.", 'S' to "...", 'T' to "-",
        'U' to "..-", 'V' to "...-", 'W' to ".--", 'X' to "-..-", 'Y' to "-.--",
        'Z' to "--..",

        '1' to ".----", '2' to "..---", '3' to "...--", '4' to "....-", '5' to ".....",
        '6' to "-....", '7' to "--...", '8' to "---..", '9' to "----.", '0' to "-----",

        '.' to ".-.-.-", ',' to "--..--", '?' to "..--..", '/' to "-..-.", '=' to "-...-",
        '@' to ".--.-."
    )

    val morseToChar = charToMorse.entries.associate { it.value to it.key }

    val prosigns = mapOf(
        "AR" to ".-.-.",      // End of message
        "SK" to "...-.-",     // End of work / silent key
        "BT" to "-...-",      // Break / Pause (equal sign in text)
        "KN" to "-.--.",      // Go ahead specific station
        "CQ" to "-.-. --.-"   // Calling any station
    )

    val phoneticAlphabet = mapOf(
        'A' to "Alfa", 'B' to "Bravo", 'C' to "Charlie", 'D' to "Delta", 'E' to "Echo",
        'F' to "Foxtrot", 'G' to "Golf", 'H' to "Hotel", 'I' to "India", 'J' to "Juliett",
        'K' to "Kilo", 'L' to "Lima", 'M' to "Mike", 'N' to "November", 'O' to "Oscar",
        'P' to "Papa", 'Q' to "Quebec", 'R' to "Romeo", 'S' to "Sierra", 'T' to "Tango",
        'U' to "Uniform", 'V' to "Victor", 'W' to "Whiskey", 'X' to "X-ray", 'Y' to "Yankee",
        'Z' to "Zulu"
    )

    // Common Italian-themed phonetic city spelling equivalents for native operators
    val italianPhonetic = mapOf(
        'A' to "Ancona", 'B' to "Bari", 'C' to "Como", 'D' to "Domodossola", 'E' to "Empoli",
        'F' to "Firenze", 'G' to "Genova", 'H' to "Hotel", 'I' to "Imola", 'J' to "Jolly",
        'K' to "Kilo", 'L' to "Livorno", 'M' to "Milano", 'N' to "Napoli", 'O' to "Otranto",
        'P' to "Palermo", 'Q' to "Quarto", 'R' to "Roma", 'S' to "Savona", 'T' to "Torino",
        'U' to "Udine", 'V' to "Venezia", 'W' to "Washington", 'X' to "Xilofono", 'Y' to "York",
        'Z' to "Zara"
    )

    val sampleCallsigns = listOf(
        "IZ5XYZ", "IK3ABC", "IU1ABC", "I0AAA", "IT9ZAA", "IV3BZZ", "IW2CYY",
        "K1ABC", "W6OB", "DL2YML", "M0XCV", "OK2CW", "G4FUA", "F5PBL",
        "JA1YAA", "PY2CW", "VK4AW", "VE3XYZ", "EA5UR", "LA7W"
    )

    val sampleWords = listOf(
        "CQ", "DE", "RST", "QTH", "RIG", "ANT", "73", "88", "WX", "HR",
        "KEY", "HAM", "CW", "TEST", "INFO", "DX", "NAME", "RADIO", "CALL"
    )

    // Convert standard plain text to spaced morse representations
    fun textToMorse(text: String): String {
        return text.uppercase(Locale.ROOT).map { char ->
            charToMorse[char] ?: if (char == ' ') "/" else ""
        }.filter { it.isNotEmpty() }.joinToString(" ")
    }

    // Convert morse code block back to plain text
    fun morseToText(morse: String): String {
        val parts = morse.trim().split(" ")
        val sb = StringBuilder()
        for (part in parts) {
            if (part == "/") {
                sb.append(" ")
            } else {
                val decoded = morseToChar[part]
                if (decoded != null) {
                    sb.append(decoded)
                }
            }
        }
        return sb.toString()
    }
}
