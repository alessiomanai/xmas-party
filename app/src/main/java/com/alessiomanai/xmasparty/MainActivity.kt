package com.alessiomanai.xmasparty

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Spinner

class MainActivity : Activity() {
    private lateinit var difficultySpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        difficultySpinner = findViewById(R.id.difficultySpinner)
        if (savedInstanceState == null) {
            difficultySpinner.setSelection(1)
        }

        findViewById<Button>(R.id.pictionaryButton).setOnClickListener {
            openGame(GameActivity.GAME_PICTIONARY, difficultySpinner.selectedItemPosition + 1)
        }
        findViewById<Button>(R.id.tabooButton).setOnClickListener {
            openGame(GameActivity.GAME_TABOO)
        }
        findViewById<Button>(R.id.chiSonoButton).setOnClickListener {
            openGame(GameActivity.GAME_CHI_SONO)
        }
    }

    private fun openGame(gameType: String, difficulty: Int = 0) {
        val intent = Intent(this, GameActivity::class.java)
            .putExtra(GameActivity.EXTRA_GAME_TYPE, gameType)
            .putExtra(GameActivity.EXTRA_DIFFICULTY, difficulty)
        startActivity(intent)
    }
}
