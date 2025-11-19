package com.stressbuddy.app.ui

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity

class PaymentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val serverUrl = intent.getStringExtra("serverUrl") ?: "https://YOUR_SERVER/create-payment"
        val amount = intent.getStringExtra("amount") ?: "10.00"
        val firstname = intent.getStringExtra("firstname") ?: "Guest"
        val email = intent.getStringExtra("email") ?: "guest@example.com"
        val phone = intent.getStringExtra("phone") ?: ""
        val productinfo = intent.getStringExtra("productinfo") ?: "StressBuddy"

        val webView = WebView(this)
        setContentView(webView)
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = object: WebViewClient() {
            override fun onPageFinished(view: WebView, url: String) {
                if (url.contains("/success")) {
                    finish()
                } else if (url.contains("/failure")) {
                    finish()
                }
            }
        }

        val js = """
           (function() {
             var xhr = new XMLHttpRequest();
             xhr.open('POST', '$serverUrl', true);
             xhr.setRequestHeader('Content-Type', 'application/json');
             xhr.onreadystatechange = function() {
                if(xhr.readyState === 4) {
                   document.open();
                   document.write(xhr.responseText);
                   document.close();
                }
             };
             xhr.send(JSON.stringify({
               amount: '${"$"}{amount}',
               firstname: '${"$"}{firstname}',
               email: '${"$"}{email}',
               phone: '${"$"}{phone}',
               productinfo: '${"$"}{productinfo}'
             }));
           })();
        """.trimIndent()

        webView.loadDataWithBaseURL(null, "<html><body></body></html>", "text/html", "utf-8", null)
        webView.evaluateJavascript(js, null)
    }
}
