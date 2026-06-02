package com.example.morse

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale

class MorseViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("morse_coach_prefs", Context.MODE_PRIVATE)

    // App Navigation & Localization
    private val _language = MutableStateFlow(prefs.getString("language", "it") ?: "it")
    val language: StateFlow<String> = _language.asStateFlow()

    private val _activeTab = MutableStateFlow("home") // home, rx, table, quiz, theory
    val activeTab: StateFlow<String> = _activeTab.asStateFlow()

    // Sound customization
    private val _wpm = MutableStateFlow(prefs.getInt("wpm", 15))
    val wpm: StateFlow<Int> = _wpm.asStateFlow()

    private val _frequencyHz = MutableStateFlow(prefs.getInt("frequency_hz", 700))
    val frequencyHz: StateFlow<Int> = _frequencyHz.asStateFlow()

    private val _isFlashing = MutableStateFlow(false)
    val isFlashing: StateFlow<Boolean> = _isFlashing.asStateFlow()

    private val _isPlayingAudio = MutableStateFlow(false)
    val isPlayingAudio: StateFlow<Boolean> = _isPlayingAudio.asStateFlow()

    // Morse Rx Trainer State
    enum class RxMode { CHARACTER, WORD, CALLSIGN }
    private val _rxMode = MutableStateFlow(RxMode.CALLSIGN)
    val rxMode: StateFlow<RxMode> = _rxMode.asStateFlow()

    private val _currentChallengeText = MutableStateFlow("")
    val currentChallengeText: StateFlow<String> = _currentChallengeText.asStateFlow()

    private val _currentChallengeMorse = MutableStateFlow("")
    val currentChallengeMorse: StateFlow<String> = _currentChallengeMorse.asStateFlow()

    private val _userGuess = MutableStateFlow("")
    val userGuess: StateFlow<String> = _userGuess.asStateFlow()

    private val _checkResult = MutableStateFlow<Boolean?>(null) // null = not checked, true = correct, false = wrong
    val checkResult: StateFlow<Boolean?> = _checkResult.asStateFlow()

    private val _scoreStreak = MutableStateFlow(prefs.getInt("score_streak", 0))
    val scoreStreak: StateFlow<Int> = _scoreStreak.asStateFlow()

    private val _showAnswer = MutableStateFlow(false)
    val showAnswer: StateFlow<Boolean> = _showAnswer.asStateFlow()

    // Decoding Table Search State
    private val _tableSearchQuery = MutableStateFlow("")
    val tableSearchQuery: StateFlow<String> = _tableSearchQuery.asStateFlow()

    // Quiz State
    private val _quizQuestions = MutableStateFlow<List<QuizQuestion>>(emptyList())
    val quizQuestions: StateFlow<List<QuizQuestion>> = _quizQuestions.asStateFlow()

    private val _currentQuizIndex = MutableStateFlow(0)
    val currentQuizIndex: StateFlow<Int> = _currentQuizIndex.asStateFlow()

    private val _selectedOptionIndex = MutableStateFlow<Int?>(null)
    val selectedOptionIndex: StateFlow<Int?> = _selectedOptionIndex.asStateFlow()

    private val _quizAnswered = MutableStateFlow(false)
    val quizAnswered: StateFlow<Boolean> = _quizAnswered.asStateFlow()

    private val _quizScore = MutableStateFlow(0)
    val quizScore: StateFlow<Int> = _quizScore.asStateFlow()

    private val _highestQuizScore = MutableStateFlow(prefs.getInt("highest_quiz_score", 0))
    val highestQuizScore: StateFlow<Int> = _highestQuizScore.asStateFlow()

    private val _quizFinished = MutableStateFlow(false)
    val quizFinished: StateFlow<Boolean> = _quizFinished.asStateFlow()

    // Coroutine Job for managing audio playback safely
    private var audioJob: Job? = null

    init {
        generateNewRxChallenge(autoPlay = false)
        initNewQuiz()
    }

    // Toggle app tongue translations
    fun setLanguage(lang: String) {
        _language.value = lang
        prefs.edit().putString("language", lang).apply()
    }

    // Tab switcher
    fun setActiveTab(tab: String) {
        _activeTab.value = tab
        stopAudioPlayback() // Stop any ongoing sound when switching tabs
    }

    // Speed setting
    fun setWpm(newWpm: Int) {
        val clamped = newWpm.coerceIn(5, 40)
        _wpm.value = clamped
        prefs.edit().putInt("wpm", clamped).apply()
    }

    // Frequency setting
    fun setFrequency(newFreq: Int) {
        val clamped = newFreq.coerceIn(400, 1000)
        _frequencyHz.value = clamped
        prefs.edit().putInt("frequency_hz", clamped).apply()
    }

    fun setRxMode(mode: RxMode) {
        _rxMode.value = mode
        generateNewRxChallenge(autoPlay = true)
    }

    fun updateUserGuess(guess: String) {
        _userGuess.value = guess
    }

    fun updateTableSearchQuery(query: String) {
        _tableSearchQuery.value = query
    }

    // PLAY/REPLAY individual signals
    fun playCurrentChallenge() {
        if (_isPlayingAudio.value) {
            stopAudioPlayback()
            return
        }

        audioJob = viewModelScope.launch {
            _isPlayingAudio.value = true
            try {
                MorseAudioPlayer.playMorseString(
                    morse = _currentChallengeMorse.value,
                    wpm = _wpm.value,
                    frequencyHz = _frequencyHz.value,
                    onActiveBeepState = { isActive ->
                        _isFlashing.value = isActive
                    }
                )
            } finally {
                _isPlayingAudio.value = false
                _isFlashing.value = false
            }
        }
    }

    // Play a specific letter from the table
    fun playSingleChar(char: Char) {
        val morse = MorseUtils.charToMorse[char.uppercaseChar()] ?: return
        stopAudioPlayback()
        audioJob = viewModelScope.launch {
            _isPlayingAudio.value = true
            try {
                MorseAudioPlayer.playMorseString(
                    morse = morse,
                    wpm = _wpm.value,
                    frequencyHz = _frequencyHz.value,
                    onActiveBeepState = { isActive -> _isFlashing.value = isActive }
                )
            } finally {
                _isPlayingAudio.value = false
                _isFlashing.value = false
            }
        }
    }

    // Play arbitrary text entered by the user
    fun playAnyText(text: String) {
        if (text.isBlank()) return
        val morse = MorseUtils.textToMorse(text)
        stopAudioPlayback()
        audioJob = viewModelScope.launch {
            _isPlayingAudio.value = true
            try {
                MorseAudioPlayer.playMorseString(
                    morse = morse,
                    wpm = _wpm.value,
                    frequencyHz = _frequencyHz.value,
                    onActiveBeepState = { isActive -> _isFlashing.value = isActive }
                )
            } finally {
                _isPlayingAudio.value = false
                _isFlashing.value = false
            }
        }
    }

    fun stopAudioPlayback() {
        audioJob?.cancel()
        _isPlayingAudio.value = false
        _isFlashing.value = false
    }

    // Check Morse Typing Answer
    fun checkRxAnswer() {
        val trimmedGuess = _userGuess.value.trim().uppercase(Locale.ROOT)
        val target = _currentChallengeText.value.trim().uppercase(Locale.ROOT)
        
        if (trimmedGuess.isEmpty()) return

        if (trimmedGuess == target) {
            _checkResult.value = true
            val newStreak = _scoreStreak.value + 1
            _scoreStreak.value = newStreak
            prefs.edit().putInt("score_streak", newStreak).apply()
        } else {
            _checkResult.value = false
            _scoreStreak.value = 0
            prefs.edit().putInt("score_streak", 0).apply()
        }
    }

    fun toggleRevealAnswer() {
        _showAnswer.value = !_showAnswer.value
    }

    // Load next challenge (char / word / callsign)
    fun generateNewRxChallenge(autoPlay: Boolean = true) {
        stopAudioPlayback()
        
        val chosen = when (_rxMode.value) {
            RxMode.CHARACTER -> {
                val charactersAndNumbers = MorseUtils.charToMorse.keys.toList()
                charactersAndNumbers.random().toString()
            }
            RxMode.WORD -> {
                MorseUtils.sampleWords.random()
            }
            RxMode.CALLSIGN -> {
                MorseUtils.sampleCallsigns.random()
            }
        }

        _currentChallengeText.value = chosen
        _currentChallengeMorse.value = MorseUtils.textToMorse(chosen)
        _userGuess.value = ""
        _checkResult.value = null
        _showAnswer.value = false

        if (autoPlay) {
            playCurrentChallenge()
        }
    }

    // LICENSE QUIZ SYSTEMS
    fun initNewQuiz() {
        // Take and shuffle the questions
        val shuffled = MorseQuizData.questions.shuffled().take(10)
        _quizQuestions.value = shuffled
        _currentQuizIndex.value = 0
        _selectedOptionIndex.value = null
        _quizAnswered.value = false
        _quizScore.value = 0
        _quizFinished.value = false
    }

    fun selectQuizOption(index: Int) {
        if (_quizAnswered.value) return
        _selectedOptionIndex.value = index
    }

    fun submitQuizAnswer() {
        val selected = _selectedOptionIndex.value ?: return
        val current = _quizQuestions.value.getOrNull(_currentQuizIndex.value) ?: return
        
        _quizAnswered.value = true
        if (selected == current.correctAnswerIndex) {
            _quizScore.value += 1
        }
    }

    fun nextQuizQuestion() {
        val nextIndex = _currentQuizIndex.value + 1
        if (nextIndex < _quizQuestions.value.size) {
            _currentQuizIndex.value = nextIndex
            _selectedOptionIndex.value = null
            _quizAnswered.value = false
        } else {
            // Quiz is finished! Save high score
            _quizFinished.value = true
            val currentScore = _quizScore.value
            val previousHigh = _highestQuizScore.value
            if (currentScore > previousHigh) {
                _highestQuizScore.value = currentScore
                prefs.edit().putInt("highest_quiz_score", currentScore).apply()
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopAudioPlayback()
    }
}
