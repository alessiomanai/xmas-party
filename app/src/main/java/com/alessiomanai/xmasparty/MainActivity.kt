package com.alessiomanai.xmasparty

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.pictionaryButton).setOnClickListener {
            openGame(GameActivity.GAME_PICTIONARY)
        }
        findViewById<Button>(R.id.tabooButton).setOnClickListener {
            openGame(GameActivity.GAME_TABOO)
        }
    }

    private fun openGame(gameType: String) {
        val intent = Intent(this, GameActivity::class.java)
            .putExtra(GameActivity.EXTRA_GAME_TYPE, gameType)
        startActivity(intent)
    }
}
