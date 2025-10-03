package com.example.umbprueba

import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient

class PageUMB: AppCompatActivity()  {

    private lateinit var webView: WebView;
    private lateinit var webSettings: WebSettings;
    private val URL_UMB = "https://www.umb.edu.co/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_page_umb)

        webView = findViewById(R.id.webView)
        webView.setWebViewClient(WebViewClient()); // to open it within of app
        webSettings = webView.settings;
        webSettings.javaScriptEnabled = true;
        webView.loadUrl(URL_UMB);
    }
}