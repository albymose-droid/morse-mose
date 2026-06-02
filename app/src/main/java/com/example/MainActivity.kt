package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import java.util.Locale
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.morse.MorseUtils
import com.example.morse.MorseViewModel
import com.example.morse.MorseTheoryData
import com.example.morse.MorseQuizData
import com.example.ui.theme.MyApplicationTheme

// Professional Polish styling tokens (elegant, accessible, Material 3 soft-light palette)
val AppBg = Color(0xFFFDFBFF)
val SurfacePolish = Color(0xFFFFFFFF)
val BluePrimary = Color(0xFF005AC1)
val LightBlueAccent = Color(0xFFD8E2FF)
val DeepNavyText = Color(0xFF001A41)
val PolishTextDark = Color(0xFF1B1B1F)
val PolishTextMuted = Color(0xFF44474E)
val PurpleBanner = Color(0xFFF3F0F5)
val PurpleAccent = Color(0xFF6750A4)
val RedBanner = Color(0xFFFDECEB)
val RedAccent = Color(0xFFB3261E)
val BorderLight = Color(0xFFE0E2EC)

val ActiveGreen = Color(0xFF1B5E20)
val LightGreenBanner = Color(0xFFE8F5E9)
val SignalVolt = Color(0xFF005AC1)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                // Apply a dedicated polished light material style scaffold
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = AppBg
                ) {
                    MorseAppContent()
                }
            }
        }
    }
}

@Composable
fun MorseAppContent() {
    val model: MorseViewModel = viewModel()
    val language by model.language.collectAsStateWithLifecycle()
    val activeTab by model.activeTab.collectAsStateWithLifecycle()
    val scoreStreak by model.scoreStreak.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            MorseBottomNavigation(
                activeTab = activeTab,
                onTabSelected = { model.setActiveTab(it) },
                language = language
            )
        },
        containerColor = AppBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // App Header
            MorseAppHeader(
                language = language,
                streak = scoreStreak,
                onLanguageToggle = {
                    val nextLang = if (language == "it") "en" else "it"
                    model.setLanguage(nextLang)
                }
            )

            // Content matching active tab
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                AnimatedContent(
                    targetState = activeTab,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(220))
                    },
                    label = "TabTransition"
                ) { targetTab ->
                    when (targetTab) {
                        "home" -> HomeScreen(model = model, language = language)
                        "rx" -> RxTrainerScreen(model = model, language = language)
                        "table" -> DecodingTableScreen(model = model, language = language)
                        "quiz" -> QuizScreen(model = model, language = language)
                        "theory" -> TheoryScreen(model = model, language = language)
                        else -> HomeScreen(model = model, language = language)
                    }
                }
            }
        }
    }
}

@Composable
fun MorseAppHeader(
    language: String,
    streak: Int,
    onLanguageToggle: () -> Unit
) {
    val title = if (language == "it") "Morse Master" else "Morse Master"
    val sub = if (language == "it") "Prep. Patente Radio" else "Radio License Prep"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .drawBehind {
                drawLine(
                    color = BorderLight,
                    start = Offset(0f, size.height),
                    end = Offset(size.width, size.height),
                    strokeWidth = 2f
                )
            }
            .background(AppBg)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(BluePrimary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Radio,
                    contentDescription = "Radio Icon",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column {
                Text(
                    text = title,
                    color = PolishTextDark,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = sub,
                    color = PolishTextMuted,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.SansSerif
                )
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            // Score streak tracker
            if (streak > 0) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFFFF3E0))
                        .border(1.dp, Color(0xFFFFB74D), RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔥 $streak",
                        color = Color(0xFFE65100),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
            }

            // Language Toggle
            Button(
                onClick = onLanguageToggle,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF1F5F9),
                    contentColor = PolishTextDark
                ),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                modifier = Modifier
                    .height(32.dp)
                    .border(1.dp, BorderLight, RoundedCornerShape(8.dp))
                    .testTag("lang_toggle"),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (language == "it") "🇮🇹 IT" else "🇬🇧 EN",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun MorseBottomNavigation(
    activeTab: String,
    onTabSelected: (String) -> Unit,
    language: String
) {
    NavigationBar(
        containerColor = Color(0xFFF3F3F7),
        tonalElevation = 0.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        val tabs = listOf(
            Triple("home", if (language == "it") "Pannello" else "Dashboard", Icons.Default.Home),
            Triple("rx", if (language == "it") "Ricezione" else "Rx Practice", Icons.Default.SettingsVoice),
            Triple("table", if (language == "it") "Tabella" else "Lookup", Icons.Default.TableChart),
            Triple("quiz", if (language == "it") "Quiz" else "Exam", Icons.Default.Quiz),
            Triple("theory", if (language == "it") "Teoria" else "Theory", Icons.Default.MenuBook)
        )

        tabs.forEach { (tabId, label, icon) ->
            val isSelected = activeTab == tabId
            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabSelected(tabId) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label
                    )
                },
                label = {
                    Text(
                        text = label,
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = LightBlueAccent,
                    selectedIconColor = DeepNavyText,
                    selectedTextColor = DeepNavyText,
                    unselectedIconColor = PolishTextMuted,
                    unselectedTextColor = PolishTextMuted
                ),
                modifier = Modifier.testTag("nav_tab_$tabId")
            )
        }
    }
}

// ==================== DASHBOARD / HOME SCREEN ====================
@Composable
fun HomeScreen(model: MorseViewModel, language: String) {
    var rawText by remember { mutableStateOf("") }
    val isPlaying by model.isPlayingAudio.collectAsStateWithLifecycle()
    val isFlashing by model.isFlashing.collectAsStateWithLifecycle()
    val activeWpm by model.wpm.collectAsStateWithLifecycle()
    val activeFreq by model.frequencyHz.collectAsStateWithLifecycle()
    val highestScore by model.highestQuizScore.collectAsStateWithLifecycle()

    val focusManager = LocalFocusManager.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Welcome and Intro Card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = LightBlueAccent),
                shape = RoundedCornerShape(24.dp),
                border = null
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = if (language == "it") "Benvenuto Operatore!" else "Welcome Operator!",
                        color = DeepNavyText,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (language == "it") {
                            "Questo programma offline simula i segnali CW reali per radioamatori. Modifica la velocità o la frequenza acustica, esercitati nella decodifica a orecchio dei nominativi e supera i quiz ministeriali."
                        } else {
                            "This offline tool replicates genuine CW telegraphy for amateur radio operators. Adjust your WPM speed or tone frequency, practice real ear-decoding of international callsigns, and test yourself on license quizzes."
                        },
                        color = DeepNavyText,
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                }
            }
        }

        // Quick Controls Settings Box
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfacePolish),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderLight)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (language == "it") "⚙️ Impostazioni Audio CW" else "⚙️ CW Sound Calibration",
                        color = DeepNavyText,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Speed Slider
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (language == "it") "Velocità: $activeWpm WPM" else "Speed: $activeWpm WPM",
                            color = PolishTextDark,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (activeWpm < 12) "Novice" else if (activeWpm < 22) "Hobbyist" else "Pro CW",
                            color = BluePrimary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Slider(
                        value = activeWpm.toFloat(),
                        onValueChange = { model.setWpm(it.toInt()) },
                        valueRange = 5f..40f,
                        steps = 35,
                        colors = SliderDefaults.colors(
                            thumbColor = BluePrimary,
                            activeTrackColor = BluePrimary,
                            inactiveTrackColor = Color(0xFFF1F5F9)
                        ),
                        modifier = Modifier.testTag("wpm_slider")
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Frequency Slider
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (language == "it") "Frequenza: $activeFreq Hz" else "Frequency: $activeFreq Hz",
                            color = PolishTextDark,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (activeFreq < 550) "Low Pitch" else if (activeFreq < 850) "Medium" else "High Pitch",
                            color = BluePrimary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Slider(
                        value = activeFreq.toFloat(),
                        onValueChange = { model.setFrequency(it.toInt()) },
                        valueRange = 400f..1000f,
                        steps = 12,
                        colors = SliderDefaults.colors(
                            thumbColor = BluePrimary,
                            activeTrackColor = BluePrimary,
                            inactiveTrackColor = Color(0xFFF1F5F9)
                        ),
                        modifier = Modifier.testTag("freq_slider")
                    )
                }
            }
        }

        // Live Arbitrary Keyer / Morse Code Player
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfacePolish),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderLight)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (language == "it") "⌨️ Invia Testo Personalizzato" else "⌨️ Personal CW Transmitter",
                        color = PolishTextDark,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (language == "it") "Scrivi qualcosa e ascolta come suona in telegrafia." else "Type anything below and play its telegraphy beep.",
                        color = PolishTextMuted,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = rawText,
                            onValueChange = { rawText = it },
                            label = { Text(if (language == "it") "Testo da tradurre" else "Text to transmit") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("arbitrary_text_input"),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Characters,
                                autoCorrectEnabled = false,
                                keyboardType = KeyboardType.Text,
                                imeAction = ImeAction.Done
                            ),
                            keyboardActions = KeyboardActions(
                                onDone = {
                                    focusManager.clearFocus()
                                    if (!isPlaying) model.playAnyText(rawText)
                                }
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = PolishTextDark,
                                unfocusedTextColor = PolishTextDark,
                                focusedBorderColor = BluePrimary,
                                unfocusedBorderColor = BorderLight,
                                focusedLabelColor = BluePrimary
                            )
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        // Play/Stop circular button
                        IconButton(
                            onClick = {
                                focusManager.clearFocus()
                                if (isPlaying) {
                                    model.stopAudioPlayback()
                                } else {
                                    model.playAnyText(rawText)
                                }
                            },
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(if (isPlaying) RedAccent else BluePrimary)
                                .testTag("play_any_text_button")
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                contentDescription = "Play custom text",
                                tint = Color.White
                            )
                        }
                    }

                    // Display live translated Morse characters under the field as you type!
                    if (rawText.isNotBlank()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        val morseTranslation = MorseUtils.textToMorse(rawText)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(AppBg)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = morseTranslation,
                                color = DeepNavyText,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }

        // Quick statistics Overview
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfacePolish),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderLight)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (language == "it") "🏆 Record d'Esame Quiz" else "🏆 Best Quiz Score",
                            color = PolishTextMuted,
                            fontSize = 12.sp,
                            fontFamily = FontFamily.SansSerif
                        )
                        Text(
                            text = "$highestScore / 10",
                            color = PolishTextDark,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = if (language == "it") "Stato Licenza" else "License Status",
                            color = PolishTextMuted,
                            fontSize = 12.sp,
                            fontFamily = FontFamily.SansSerif
                        )
                        val statusText = if (highestScore >= 8) {
                            if (language == "it") "PRONTO PER L'ESAME" else "EXAM READY"
                        } else {
                            if (language == "it") "STUDIO NECESSARIO" else "STUDYING / AMATEUR"
                        }
                        Text(
                            text = statusText,
                            color = if (highestScore >= 8) Color(0xFF2E7D32) else Color(0xFFD84315),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// ==================== RX TRAINER / SIGNAL SIMULATOR ====================
@Composable
fun RxTrainerScreen(model: MorseViewModel, language: String) {
    val isPlaying by model.isPlayingAudio.collectAsStateWithLifecycle()
    val isFlashing by model.isFlashing.collectAsStateWithLifecycle()
    val rxMode by model.rxMode.collectAsStateWithLifecycle()
    val challengeMorse by model.currentChallengeMorse.collectAsStateWithLifecycle()
    val challengeText by model.currentChallengeText.collectAsStateWithLifecycle()
    val userGuess by model.userGuess.collectAsStateWithLifecycle()
    val checkResult by model.checkResult.collectAsStateWithLifecycle()
    val showAnswer by model.showAnswer.collectAsStateWithLifecycle()
    val textStreak by model.scoreStreak.collectAsStateWithLifecycle()

    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Toggle training material types
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfacePolish),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, BorderLight)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (language == "it") "Seleziona Materiale di Ricezione" else "Select Rx Simulator Content",
                    color = PolishTextMuted,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val modes = listOf(
                        MorseViewModel.RxMode.CHARACTER to if (language == "it") "Caratteri" else "Chars",
                        MorseViewModel.RxMode.WORD to if (language == "it") "Parole" else "Words",
                        MorseViewModel.RxMode.CALLSIGN to if (language == "it") "Nominativi" else "Callsigns"
                    )

                    modes.forEach { (mode, label) ->
                        val isSelected = rxMode == mode
                        Button(
                            onClick = { model.setRxMode(mode) },
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                                .testTag("rx_mode_btn_${mode.name.lowercase()}"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSelected) BluePrimary else Color(0xFFF1F5F9),
                                contentColor = if (isSelected) Color.White else PolishTextDark
                            ),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Dynamic Signal Beaming Card (The "Virtual Ship Signaling Room")
        Card(
            colors = CardDefaults.cardColors(containerColor = LightBlueAccent),
            shape = RoundedCornerShape(24.dp),
            border = null
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (language == "it") "💡 Segnalatore Ottico / Acustico" else "💡 Optical & Acoustic Beacon",
                    color = DeepNavyText,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start
                )

                Spacer(modifier = Modifier.height(24.dp))

                // The glowing signal beacon lamp!
                val bulbColor = if (isFlashing) BluePrimary else Color(0xFFBFCAD6)

                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(bulbColor)
                        .drawBehind {
                            if (isFlashing) {
                                drawCircle(
                                    color = BluePrimary.copy(alpha = 0.25f),
                                    radius = size.width / 1.3f
                                )
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.FlashOn,
                        contentDescription = "Signal Flash",
                        tint = if (isFlashing) Color.White else DeepNavyText.copy(alpha = 0.6f),
                        modifier = Modifier.size(50.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Play/Listen button
                    Button(
                        onClick = { model.playCurrentChallenge() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isPlaying) RedAccent else BluePrimary,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .weight(1f)
                            .testTag("play_rx_challenge"),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.Hearing,
                                contentDescription = "Play"
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isPlaying) {
                                    if (language == "it") "Interrompi" else "Stop"
                                } else {
                                    if (language == "it") "Ascolta" else "Listen Signal"
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }

                    // Next Sound button
                    Button(
                        onClick = { model.generateNewRxChallenge(autoPlay = true) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF1F5F9),
                            contentColor = PolishTextDark
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .border(1.dp, BorderLight, RoundedCornerShape(50.dp))
                            .testTag("skip_rx_challenge"),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 4.dp)) {
                            Icon(imageVector = Icons.Default.SkipNext, contentDescription = "Next")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (language == "it") "Nuovo" else "Next Code",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }

        // Typing verification feedback card
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfacePolish),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, BorderLight)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (language == "it") "📝 Trascrivi il segnale ricevuto" else "📝 Transcribe Received Symbol",
                    color = PolishTextDark,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = userGuess,
                        onValueChange = { model.updateUserGuess(it) },
                        label = { Text(if (language == "it") "La tua risposta" else "Your transcription") },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("rx_guess_input"),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Characters,
                            autoCorrectEnabled = false,
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Send
                        ),
                        keyboardActions = KeyboardActions(
                            onSend = {
                                focusManager.clearFocus()
                                model.checkRxAnswer()
                            }
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = PolishTextDark,
                            unfocusedTextColor = PolishTextDark,
                            focusedBorderColor = BluePrimary,
                            unfocusedBorderColor = BorderLight,
                            focusedLabelColor = BluePrimary
                        )
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = {
                            focusManager.clearFocus()
                            model.checkRxAnswer()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BluePrimary),
                        modifier = Modifier
                            .height(56.dp)
                            .testTag("verify_rx_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (language == "it") "Verifica" else "Check",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                // Correct / Incorrect alert visual states
                if (checkResult != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    val isCorrect = checkResult == true
                    val bannerBg = if (isCorrect) LightGreenBanner else RedBanner
                    val borderCol = if (isCorrect) Color(0xFF81C784) else Color(0xFFE57373)
                    val textColor = if (isCorrect) Color(0xFF1B5E20) else Color(0xFFB3261E)
                    val alertText = if (isCorrect) {
                        if (language == "it") "Corretto! Ottimo lavoro, operatore. 🔥" else "Correct! Excellent typing, operator. 🔥"
                    } else {
                        if (language == "it") "Errore! Riascolta o premi Svela per aiuto." else "Mismatch! Try hearing again or press Reveal."
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(bannerBg)
                            .border(1.dp, borderCol, RoundedCornerShape(12.dp))
                            .padding(14.dp)
                    ) {
                        Text(
                            text = alertText,
                            color = textColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Streak text helper
                    Text(
                        text = "${if (language == "it") "Filotto di risposte:" else "Current streak:"} $textStreak",
                        color = BluePrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    // Reveal Answer Button
                    TextButton(
                        onClick = { model.toggleRevealAnswer() },
                        modifier = Modifier.testTag("reveal_rx_button")
                    ) {
                        Text(
                            text = if (showAnswer) {
                                  if (language == "it") "Nascondi Soluzione" else "Hide Answer"
                            } else {
                                  if (language == "it") "Svela Soluzione" else "Reveal Answer"
                            },
                            color = BluePrimary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Solution reveal pane
                AnimatedVisibility(visible = showAnswer) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(AppBg)
                            .border(1.dp, BorderLight, RoundedCornerShape(12.dp))
                            .padding(14.dp)
                    ) {
                        Text(
                            text = if (language == "it") "Identità Segreta:" else "Secret Identity:",
                            color = PolishTextMuted,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = challengeText,
                            color = PolishTextDark,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (language == "it") "Rappresentazione Morse:" else "Morse Representation:",
                            color = PolishTextMuted,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = challengeMorse,
                            color = BluePrimary,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )

                        // Phonetic translation helper for letters/callsigns!
                        if (rxMode == MorseViewModel.RxMode.CHARACTER || rxMode == MorseViewModel.RxMode.CALLSIGN) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (language == "it") "Compitazione ICAO:" else "Phonetic Spelling:",
                                color = PolishTextMuted,
                                fontSize = 11.sp,
                                fontFamily = FontFamily.SansSerif,
                                fontWeight = FontWeight.Bold
                            )
                            val phoneticSpell = challengeText.map { char ->
                                MorseUtils.phoneticAlphabet[char.uppercaseChar()] ?: char.toString()
                            }.joinToString(" - ")
                            Text(
                                text = phoneticSpell,
                                color = BluePrimary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==================== SEARCHABLE DECODING TABLE ====================
@Composable
fun DecodingTableScreen(model: MorseViewModel, language: String) {
    val searchQuery by model.tableSearchQuery.collectAsStateWithLifecycle()
    val isPlaying by model.isPlayingAudio.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Search header widget
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfacePolish),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, BorderLight)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (language == "it") "🔍 Cerca nel Codice Morse" else "🔍 Search Morse Codes",
                    color = PolishTextDark,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { model.updateTableSearchQuery(it) },
                    placeholder = { Text(if (language == "it") "Cerca Lettera, Numero o Codice..." else "Filter letters, digits, prosigns...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("table_search_input"),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search icon", tint = PolishTextMuted) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = PolishTextDark,
                        unfocusedTextColor = PolishTextDark,
                        focusedBorderColor = BluePrimary,
                        unfocusedBorderColor = BorderLight,
                        focusedLabelColor = BluePrimary
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (language == "it") "Tocca qualsiasi elemento per ascoltare il suo segnale acustico!" else "Tap any row to hear its Morse audio signal instantly!",
                    color = BluePrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Collect and build searchable lists
        // Letters, Digits, and Prosigns combined
        val letterRows = MorseUtils.charToMorse.filter { it.key in 'A'..'Z' }.map { entry ->
            val phon = MorseUtils.phoneticAlphabet[entry.key] ?: ""
            val itPhon = MorseUtils.italianPhonetic[entry.key] ?: ""
            TableItem(
                symbol = entry.key.toString(),
                code = entry.value,
                descEn = phon,
                descIt = "Fon: $phon / Città: $itPhon",
                isChar = true
            )
        }

        val digitRows = MorseUtils.charToMorse.filter { it.key in '0'..'9' }.map { entry ->
            TableItem(
                symbol = entry.key.toString(),
                code = entry.value,
                descEn = "Digit",
                descIt = "Cifra numerica",
                isChar = true
            )
        }

        val prosignRows = MorseUtils.prosigns.map { entry ->
            val usageDetail = when (entry.key) {
                "AR" -> "End of Transmission / Fine trasmissione"
                "SK" -> "Silent Key / Fine definitivo del QSO"
                "BT" -> "Break / Separatore paragrafo"
                "KN" -> "Specific station go ahead / Passo specifico"
                "CQ" -> "General broadcast / Chiamata generale aperta"
                else -> "Procedural code"
            }
            TableItem(
                symbol = "<${entry.key}>",
                code = entry.value,
                descEn = usageDetail,
                descIt = usageDetail,
                isChar = false
            )
        }

        val allItems = letterRows + digitRows + prosignRows

        // Filter based on search query
        val query = searchQuery.trim().uppercase(Locale.ROOT)
        val filteredList = if (query.isEmpty()) {
            allItems
        } else {
            allItems.filter { item ->
                item.symbol.uppercase(Locale.ROOT).contains(query) ||
                        item.code.contains(query) ||
                        item.descEn.uppercase(Locale.ROOT).contains(query) ||
                        item.descIt.uppercase(Locale.ROOT).contains(query)
            }
        }

        // Searchable Scrollable grid
        Box(modifier = Modifier.weight(1f)) {
            if (filteredList.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (language == "it") "Nessun codice corrisponde alla ricerca." else "No Morse elements match your description.",
                        color = PolishTextMuted,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filteredList) { item ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (item.isChar) {
                                        model.playSingleChar(item.symbol.first())
                                    } else {
                                        // It is a prosign
                                        val realProsignCode = when (item.symbol) {
                                            "<AR>" -> ".-.-."
                                            "<SK>" -> "...-.-"
                                            "<BT>" -> "-...-"
                                            "<KN>" -> "-.--."
                                            "<CQ>" -> "-.-. --.-"
                                            else -> item.code
                                        }
                                        model.playAnyText(realProsignCode)
                                    }
                                }
                                .testTag("table_row_${item.symbol.replace("<","").replace(">","")}"),
                            colors = CardDefaults.cardColors(containerColor = SurfacePolish),
                            border = BorderStroke(1.dp, BorderLight)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    // Symbol Name Badge
                                    Box(
                                        modifier = Modifier
                                            .size(45.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(LightBlueAccent),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = item.symbol,
                                            color = DeepNavyText,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = FontFamily.Monospace
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(16.dp))

                                    // Descriptions Column
                                    Column {
                                        Text(
                                            text = if (language == "it") item.descIt else item.descEn,
                                            color = PolishTextDark,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(
                                            text = if (item.isChar) "ITU Radio Standard" else "Procedural Signal",
                                            color = PolishTextMuted,
                                            fontSize = 11.sp
                                        )
                                    }
                                }

                                // Code dash visual
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = item.code,
                                        color = BluePrimary,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.Monospace
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Icon(
                                        imageVector = Icons.Default.VolumeUp,
                                        contentDescription = "Hear beep sound",
                                        tint = BluePrimary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class TableItem(
    val symbol: String,
    val code: String,
    val descEn: String,
    val descIt: String,
    val isChar: Boolean
)

// ==================== EXAM QUIZZES SECTION ====================
@Composable
fun QuizScreen(model: MorseViewModel, language: String) {
    val quizQuestions by model.quizQuestions.collectAsStateWithLifecycle()
    val currentIndex by model.currentQuizIndex.collectAsStateWithLifecycle()
    val selectedIndex by model.selectedOptionIndex.collectAsStateWithLifecycle()
    val answered by model.quizAnswered.collectAsStateWithLifecycle()
    val currentScore by model.quizScore.collectAsStateWithLifecycle()
    val highestScore by model.highestQuizScore.collectAsStateWithLifecycle()
    val isFinished by model.quizFinished.collectAsStateWithLifecycle()

    if (quizQuestions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = BluePrimary)
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Welcome quiz or high score card
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfacePolish),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, BorderLight)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (language == "it") "📝 Patente Radioamatoriale: Quiz" else "📝 Ham Radio: Amateur License Quiz",
                    color = PolishTextDark,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${if (language == "it") "Record:" else "High score:"} $highestScore / 10",
                    color = BluePrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Active Exam Loop Screen
        if (!isFinished) {
            val q = quizQuestions[currentIndex]
            val questionText = if (language == "it") q.questionIt else q.questionEn
            val optionsList = if (language == "it") q.optionsIt else q.optionsEn

            // Progress bar
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${if (language == "it") "Domanda" else "Question"} ${currentIndex + 1} / 10",
                        color = PolishTextMuted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "${if (language == "it") "Parziale:" else "Current Score:"} $currentScore / ${currentIndex + 1}",
                        color = BluePrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { (currentIndex + 1) / 10f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = BluePrimary,
                    trackColor = Color(0xFFF1F5F9)
                )
            }

            // Question Card
            Card(
                colors = CardDefaults.cardColors(containerColor = LightBlueAccent),
                shape = RoundedCornerShape(24.dp),
                border = null
            ) {
                Text(
                    text = questionText,
                    color = DeepNavyText,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 22.sp,
                    modifier = Modifier.padding(20.dp)
                )
            }

            // Options list
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                optionsList.forEachIndexed { optIndex, optionText ->
                    val isSelected = selectedIndex == optIndex
                    val isCorrectIdx = optIndex == q.correctAnswerIndex
                    
                    val cardBg = when {
                        answered && isCorrectIdx -> LightGreenBanner // Correct answer glows Green
                        answered && isSelected && !isCorrectIdx -> RedBanner // Wrong selection glows Red
                        isSelected -> LightBlueAccent // Selected pre-answer
                        else -> SurfacePolish
                    }

                    val borderCol = when {
                        answered && isCorrectIdx -> Color(0xFF81C784)
                        answered && isSelected && !isCorrectIdx -> Color(0xFFE57373)
                        isSelected -> BluePrimary
                        else -> BorderLight
                    }

                    val badgeBgColor = when {
                        answered && isCorrectIdx -> Color(0xFF2E7D32)
                        answered && isSelected && !isCorrectIdx -> Color(0xFFC62828)
                        isSelected -> BluePrimary
                        else -> Color(0xFFF1F5F9)
                    }

                    val badgeTextColor = when {
                        answered && isCorrectIdx -> Color.White
                        answered && isSelected && !isCorrectIdx -> Color.White
                        isSelected -> Color.White
                        else -> PolishTextDark
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !answered) { model.selectQuizOption(optIndex) }
                            .testTag("quiz_option_$optIndex"),
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        border = BorderStroke(1.dp, borderCol),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Circle badge
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(badgeBgColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = ('A'.code + optIndex).toChar().toString(),
                                    color = badgeTextColor,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Text(
                                text = optionText,
                                color = PolishTextDark,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Action Buttons
            if (!answered) {
                Button(
                    onClick = { model.submitQuizAnswer() },
                    enabled = selectedIndex != null,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BluePrimary,
                        disabledContainerColor = Color(0xFFE2E8F0)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("submit_quiz_button"),
                    shape = RoundedCornerShape(50.dp)
                ) {
                    Text(
                        text = if (language == "it") "Valuta Risposta" else "Verify Answer",
                        fontWeight = FontWeight.Bold,
                        color = if (selectedIndex != null) Color.White else PolishTextMuted
                    )
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Educational Explanation
                    Card(
                        colors = CardDefaults.cardColors(containerColor = PurpleBanner),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color(0xFFE0D7E5))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (language == "it") "ℹ️ Spiegazione:" else "ℹ️ Educational Insight:",
                                color = PurpleAccent,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.SansSerif
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (language == "it") q.explanationIt else q.explanationEn,
                                color = PolishTextDark,
                                fontSize = 12.sp,
                                lineHeight = 18.sp
                            )
                        }
                    }

                    // Next question trigger
                    Button(
                        onClick = { model.nextQuizQuestion() },
                        colors = ButtonDefaults.buttonColors(containerColor = BluePrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("next_quiz_button"),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text(
                            text = if (currentIndex == 9) {
                                if (language == "it") "Vedi Risultato Finale" else "See Final Results"
                            } else {
                                if (language == "it") "Domanda Successiva" else "Proceed to Next"
                            },
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        } else {
            // QUIZ FINISHED COMPLETED
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfacePolish),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = if (currentScore >= 6) Icons.Default.CheckCircle else Icons.Default.Cancel,
                        contentDescription = "Success icon",
                        tint = if (currentScore >= 6) Color(0xFF2E7D32) else Color(0xFFC62828),
                        modifier = Modifier.size(70.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = if (language == "it") "Esame Concluso!" else "Exam Session Terminated!",
                        color = PolishTextDark,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (language == "it") {
                            "Hai risposto correttamente a $currentScore domande su 10."
                        } else {
                            "You correctly solved $currentScore equations out of 10."
                        },
                        color = PolishTextMuted,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Final assessment check
                    val isPass = currentScore >= 8
                    val bannerBg = if (isPass) LightGreenBanner else RedBanner
                    val borderCol = if (isPass) Color(0xFF81C784) else Color(0xFFE57373)
                    val textColor = if (isPass) Color(0xFF1B5E20) else Color(0xFFB3261E)
                    val criteriaText = if (isPass) {
                        if (language == "it") {
                            "PROVA SUPERATA! Complimenti operatore, possiedi i fondamentali teorici della licenza radioamatoriale CW."
                        } else {
                            "PASS! Congratulations operator, you fully comprehend the fundamental CW criteria of the licensing body."
                        }
                    } else {
                        if (language == "it") {
                            "PROVA NON SUPERATA. Hai bisogno di indovinare almeno 8 risposte per qualificarti. Approfondisci sulla scheda Teoria e riprova!"
                        } else {
                            "FAIL. Under standard exams, a score of 8/10 is required to claim the telegraphy competency endorsement. Go read the Theory tab to drill more!"
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(bannerBg)
                            .border(1.dp, borderCol, RoundedCornerShape(12.dp))
                            .padding(14.dp)
                    ) {
                        Text(
                            text = criteriaText,
                            color = textColor,
                            textAlign = TextAlign.Center,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { model.initNewQuiz() },
                        colors = ButtonDefaults.buttonColors(containerColor = BluePrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("restart_quiz_button"),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text(
                            text = if (language == "it") "Ricomincia Nuovo Esame" else "Re-Launch Trial Exam",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

// ==================== THEORY & STUDY GUIDE ====================
@Composable
fun TheoryScreen(model: MorseViewModel, language: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Explanatory title
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfacePolish),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, BorderLight)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (language == "it") "📚 Compendio Teorico Radioamatoriale" else "📚 Amateur Licensing Syllabus",
                    color = PolishTextDark,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (language == "it") "Manuale per la preparazione all'esame CW di Stazione" else "Study deck for state-administered licensing checks",
                    color = PolishTextMuted,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Scrollable list of theories
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(MorseTheoryData.sections) { sec ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfacePolish),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (language == "it") sec.categoryIt else sec.categoryEn,
                                color = BluePrimary,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFFF1F5F9))
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = if (language == "it") "ESAME" else "INFO",
                                    color = PolishTextDark,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = if (language == "it") sec.titleIt else sec.titleEn,
                            color = PolishTextDark,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = if (language == "it") sec.contentIt else sec.contentEn,
                            color = PolishTextMuted,
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            textAlign = TextAlign.Justify
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfacePolish),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, BorderLight)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Morse Radio Coach",
                fontWeight = FontWeight.Bold,
                color = BluePrimary,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Developing secure offline telegrafia systems. Authorized operator call: $name",
                color = PolishTextDark,
                fontSize = 14.sp
            )
        }
    }
}
