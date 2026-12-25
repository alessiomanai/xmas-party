package com.alessiomanai.xmasparty

import android.app.Activity
import android.media.RingtoneManager
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Button
import android.widget.TextView
import java.io.IOException

class GameActivity : Activity() {
    private lateinit var gameTitle: TextView
    private lateinit var instruction: TextView
    private lateinit var timerText: TextView
    private lateinit var wordText: TextView
    private lateinit var forbiddenWords: TextView
    private lateinit var status: TextView

    private var countDownTimer: CountDownTimer? = null
    private var words: List<WordEntry> = emptyList()
    private var order: List<Int> = emptyList()
    private var currentIndex = 0
    private var remainingMillis = TURN_DURATION_MILLIS
    private var timerRunning = false
    private var timeUp = false
    private var tabooMode = false
    private var chiSonoMode = false
    private var requestedDifficulty = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        when (intent.getStringExtra(EXTRA_GAME_TYPE)) {
            GAME_PICTIONARY -> {
                requestedDifficulty = intent.getIntExtra(EXTRA_DIFFICULTY, 0)
                if (requestedDifficulty !in 1..3) {
                    finish()
                    return
                }
            }
            GAME_TABOO -> tabooMode = true
            GAME_CHI_SONO -> chiSonoMode = true
            else -> {
                finish()
                return
            }
        }

        words = try {
            loadWords()
        } catch (_: IOException) {
            emptyList()
        } catch (_: IllegalArgumentException) {
            emptyList()
        }
        if (words.isEmpty()) {
            finish()
            return
        }

        setContentView(R.layout.activity_game)

        gameTitle = findViewById(R.id.gameTitle)
        instruction = findViewById(R.id.instruction)
        timerText = findViewById(R.id.timer)
        wordText = findViewById(R.id.word)
        forbiddenWords = findViewById(R.id.forbiddenWords)
        status = findViewById(R.id.status)

        val savedOrder = savedInstanceState?.getIntegerArrayList(STATE_ORDER)
        order = if (
            savedOrder != null &&
            savedOrder.size == words.size &&
            savedOrder.toSet() == words.indices.toSet()
        ) {
            savedOrder
        } else {
            words.indices.shuffled()
        }

        if (!tabooMode && !chiSonoMode && requestedDifficulty in 1..3) {
            gameTitle.text = getString(R.string.pictionary_with_difficulty, requestedDifficulty)
        } else {
            gameTitle.setText(
                when {
                    tabooMode -> R.string.taboo
                    chiSonoMode -> R.string.chi_sono
                    else -> R.string.pictionary
                }
            )
        }
        instruction.setText(
            when {
                tabooMode -> R.string.taboo_instruction
                chiSonoMode -> R.string.chi_sono_instruction
                else -> R.string.pictionary_instruction
            }
        )
        findViewById<Button>(R.id.nextWordButton).setOnClickListener {
            showNextWord()
        }

        if (savedInstanceState == null) {
            startTurn()
        } else {
            currentIndex = savedInstanceState.getInt(STATE_INDEX, 0).coerceIn(0, words.lastIndex)
            remainingMillis = savedInstanceState.getLong(STATE_REMAINING, TURN_DURATION_MILLIS)
                .coerceIn(0L, TURN_DURATION_MILLIS)
            timerRunning = savedInstanceState.getBoolean(STATE_RUNNING, false)
            timeUp = savedInstanceState.getBoolean(STATE_TIME_UP, false)
            showCurrentWord()

            when {
                timeUp -> showTimeUp(playSound = false)
                timerRunning && remainingMillis > 0L -> startTimer(remainingMillis)
                else -> startTurn()
            }
        }
    }

    private fun loadWords(): List<WordEntry> {
        val fileName = when {
            tabooMode -> "taboo_words.txt"
            chiSonoMode -> "chi_sono_words.txt"
            else -> "pictionary_words.txt"
        }
        val lines = assets.open(fileName).bufferedReader().use { it.readLines() }
        return when {
            tabooMode -> WordDeck.taboo(lines)
            chiSonoMode -> WordDeck.chiSono(lines)
            requestedDifficulty in 1..3 -> WordDeck.pictionary(lines)
                .filter { it.difficulty == requestedDifficulty }
            else -> WordDeck.pictionary(lines)
        }
    }

    private fun showNextWord() {
        currentIndex = (currentIndex + 1) % words.size
        startTurn()
    }

    private fun startTurn() {
        countDownTimer?.cancel()
        remainingMillis = TURN_DURATION_MILLIS
        timeUp = false
        showCurrentWord()
        startTimer(remainingMillis)
    }

    private fun startTimer(durationMillis: Long) {
        countDownTimer?.cancel()
        remainingMillis = durationMillis
        timerRunning = true
        timeUp = false
        showTurnStatus()
        updateTimerText()

        countDownTimer = object : CountDownTimer(durationMillis, TIMER_TICK_MILLIS) {
            override fun onTick(millisUntilFinished: Long) {
                remainingMillis = millisUntilFinished
                updateTimerText()
            }

            override fun onFinish() {
                showTimeUp()
            }
        }.start()
    }

    private fun showCurrentWord() {
        val entry = words[order[currentIndex]]
        wordText.text = entry.word

        if (tabooMode) {
            forbiddenWords.visibility = View.VISIBLE
            forbiddenWords.text = getString(
                R.string.taboo_forbidden,
                entry.forbiddenWords.joinToString(", ")
            )
        } else {
            forbiddenWords.visibility = View.GONE
        }

        showTurnStatus()
    }

    private fun showTurnStatus() {
        status.setText(R.string.turn_in_progress)
        status.setTextColor(getColor(R.color.accent))
    }

    private fun showTimeUp(playSound: Boolean = true) {
        countDownTimer?.cancel()
        remainingMillis = 0L
        timerRunning = false
        timeUp = true
        updateTimerText()
        status.setText(R.string.time_up)
        status.setTextColor(getColor(R.color.primary))
        if (playSound) {
            playTimeUpSound()
        }
    }

    private fun updateTimerText() {
        val seconds = ((remainingMillis + 999L) / 1000L).toInt()
        timerText.text = getString(R.string.time_format, seconds)
    }

    private fun playTimeUpSound() {
        val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        val ringtone = RingtoneManager.getRingtone(this, soundUri)
        ringtone?.play()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putIntegerArrayList(STATE_ORDER, ArrayList(order))
        outState.putInt(STATE_INDEX, currentIndex)
        outState.putLong(STATE_REMAINING, remainingMillis)
        outState.putBoolean(STATE_RUNNING, timerRunning)
        outState.putBoolean(STATE_TIME_UP, timeUp)
        super.onSaveInstanceState(outState)
    }

    override fun onDestroy() {
        countDownTimer?.cancel()
        countDownTimer = null
        super.onDestroy()
    }

    companion object {
        const val EXTRA_GAME_TYPE = "extra_game_type"
        const val EXTRA_DIFFICULTY = "extra_difficulty"
        const val GAME_PICTIONARY = "pictionary"
        const val GAME_TABOO = "taboo"
        const val GAME_CHI_SONO = "chi_sono"

        private const val TURN_DURATION_MILLIS = 60_000L
        private const val TIMER_TICK_MILLIS = 1_000L
        private const val STATE_ORDER = "state_order"
        private const val STATE_INDEX = "state_index"
        private const val STATE_REMAINING = "state_remaining"
        private const val STATE_RUNNING = "state_running"
        private const val STATE_TIME_UP = "state_time_up"
    }
}
