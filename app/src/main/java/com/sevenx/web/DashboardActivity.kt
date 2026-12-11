package com.sevenx.web

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.Toast

class DashboardActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_dashboard)

        findViewById<Button>(R.id.browserButton).setOnClickListener {
            startActivity(
                Intent(this, BrowserActivity::class.java)
            )
        }

        val buttons = listOf(
            R.id.toolsButton to "Web Tools",
            R.id.bookmarksButton to "Bookmarks",
            R.id.downloadsButton to "Downloads",
            R.id.settingsButton to "Settings"
        )

        buttons.forEach { (id, name) ->
            findViewById<Button>(id).setOnClickListener {
                Toast.makeText(
                    this,
                    "$name is coming soon",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
