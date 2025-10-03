package com.example.umbprueba

import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText

public class SearchPages: AppCompatActivity() {

    private lateinit var urlInput: EditText;
    private lateinit var loadButton: Button;
    private lateinit var webView: WebView;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_pages)

        urlInput = findViewById(R.id.urlInput);
        loadButton = findViewById(R.id.loadButton);
        webView = findViewById(R.id.webView);

        webView.setWebViewClient(WebViewClient());
        val settings = webView.settings;
        settings.javaScriptEnabled = true;
        loadButton.setOnClickListener {
            var url:String = urlInput.text.toString();
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
            }
            webView.loadUrl(url);
        }
    }
}