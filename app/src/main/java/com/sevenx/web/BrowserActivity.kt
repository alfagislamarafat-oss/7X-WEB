package com.sevenx.web

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast

class BrowserActivity : Activity() {

    private lateinit var webView: WebView
    private lateinit var addressBar: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(12, 12, 12, 12)

        val controls = LinearLayout(this)

        addressBar = EditText(this).apply {
            hint = "Enter website or search"
            maxLines = 1
            imeOptions = EditorInfo.IME_ACTION_GO
        }

        val goButton = Button(this).apply {
            text = "GO"
        }

        controls.addView(
            addressBar,
            LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                1f
            )
        )

        controls.addView(goButton)

        webView = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
        }

        layout.addView(controls)

        layout.addView(
            webView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(layout)

        goButton.setOnClickListener {
            openWebsite()
        }

        addressBar.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_GO) {
                openWebsite()
                true
            } else {
                false
            }
        }

        webView.loadUrl("https://www.google.com")
    }

    private fun openWebsite() {
        val text = addressBar.text.toString().trim()

        if (text.isEmpty()) {
            Toast.makeText(this, "Enter a website", Toast.LENGTH_SHORT).show()
            return
        }

        val url = if (
            text.startsWith("http://") ||
            text.startsWith("https://")
        ) {
            text
        } else if (text.contains(".") && !text.contains(" ")) {
            "https://$text"
        } else {
            "https://www.google.com/search?q=" +
                android.net.Uri.encode(text)
        }

        webView.loadUrl(url)
    }

    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        if (::webView.isInitialized) {
            webView.destroy()
        }
        super.onDestroy()
    }
}
