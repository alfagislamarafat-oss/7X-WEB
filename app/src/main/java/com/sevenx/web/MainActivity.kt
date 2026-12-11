
package com.sevenx.web

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout

class MainActivity : Activity() {

    private lateinit var webView: WebView
    private lateinit var urlBar: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(12, 18, 35)
        window.navigationBarColor = Color.BLACK

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val toolbar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(8, 8, 8, 8)
        }

        urlBar = EditText(this).apply {
            hint = "Search or enter website"
            setSingleLine(true)
            textSize = 14f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            setPadding(12, 4, 12, 4)
            imeOptions = EditorInfo.IME_ACTION_GO
        }

        val goButton = Button(this).apply {
            text = "GO"
        }

        toolbar.addView(
            urlBar,
            LinearLayout.LayoutParams(0, 52, 1f)
        )
        toolbar.addView(goButton)

        webView = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
        }

        val controls = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            orientation = LinearLayout.HORIZONTAL
        }

        fun addControl(label: String, action: () -> Unit) {
            val button = Button(this@MainActivity).apply {
                text = label
                setOnClickListener { action() }
            }
            controls.addView(
                button,
                LinearLayout.LayoutParams(0, 48, 1f)
            )
        }

        addControl("Back") {
            if (webView.canGoBack()) webView.goBack()
        }

        addControl("Forward") {
            if (webView.canGoForward()) webView.goForward()
        }

        addControl("Refresh") {
            webView.reload()
        }

        fun loadAddress() {
            var address = urlBar.text.toString().trim()
            if (address.isEmpty()) return

            if (!address.contains("://")) {
                address = if (address.contains(" ") ||
                    !address.contains(".")) {
                    "https://www.google.com/search?q=" +
                        android.net.Uri.encode(address)
                } else {
                    "https://$address"
                }
            }

            webView.loadUrl(address)

            val manager = getSystemService(
                Context.INPUT_METHOD_SERVICE
            ) as InputMethodManager

            manager.hideSoftInputFromWindow(
                urlBar.windowToken, 0
            )
        }

        goButton.setOnClickListener { loadAddress() }

        urlBar.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_GO) {
                loadAddress()
                true
            } else {
                false
            }
        }

        webView.setDownloadListener { url, _, _, _, _ ->
            android.widget.Toast.makeText(
                this,
                "Download link detected",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }

        root.addView(toolbar)
        root.addView(
            webView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0, 1f
            )
        )
        root.addView(controls)

        setContentView(root)

        webView.loadUrl("https://www.google.com")
    }

    @Deprecated("Deprecated in Android")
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
