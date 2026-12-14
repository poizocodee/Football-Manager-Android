package com.example

import android.annotation.SuppressLint
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.viewinterop.AndroidView
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
      navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
    )
    setContent {
      MyApplicationTheme(darkTheme = true, dynamicColor = false) {
        PitchBossHostScreen(onExitApp = { finish() })
      }
    }
  }
}

private class PitchBossBridge(private val context: Context) {
  @JavascriptInterface
  fun copySaveJson(json: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText("PitchBossSave", json))
  }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun PitchBossHostScreen(onExitApp: () -> Unit) {
  val context = LocalContext.current
  var webViewRef by remember { mutableStateOf<WebView?>(null) }
  var webViewResetKey by remember { mutableStateOf(0) }

  BackHandler {
    val webView = webViewRef
    if (webView != null) {
      webView.evaluateJavascript("(window.handleAndroidBack && window.handleAndroidBack()) || false") { result ->
        if (result != "true") {
          onExitApp()
        }
      }
    } else {
      onExitApp()
    }
  }

  DisposableEffect(webViewResetKey) {
    onDispose {
      webViewRef?.destroy()
      webViewRef = null
    }
  }

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = Color(0xFF080F16),
    contentWindowInsets = WindowInsets.safeDrawing,
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      androidx.compose.runtime.key(webViewResetKey) {
        AndroidView(
          modifier = Modifier
            .fillMaxSize()
            .testTag("pitchboss_webview"),
          factory = { ctx ->
            WebView(ctx).apply {
              layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
              )
              setBackgroundColor(android.graphics.Color.parseColor("#080F16"))
              isHorizontalScrollBarEnabled = false
              overScrollMode = View.OVER_SCROLL_NEVER

              settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                allowFileAccess = true
                loadsImagesAutomatically = true
                useWideViewPort = true
                loadWithOverviewMode = false
                cacheMode = WebSettings.LOAD_DEFAULT
                mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                builtInZoomControls = false
                displayZoomControls = false
                setSupportZoom(false)
              }

              addJavascriptInterface(PitchBossBridge(context), "AndroidBridge")
              webChromeClient = WebChromeClient()
              webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                  view: WebView?,
                  request: WebResourceRequest?,
                ): Boolean {
                  val url = request?.url?.toString().orEmpty()
                  return !url.startsWith("file:///android_asset/")
                }

                override fun onRenderProcessGone(
                  view: WebView?,
                  detail: RenderProcessGoneDetail?,
                ): Boolean {
                  if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    webViewRef = null
                    webViewResetKey++
                    return true
                  }
                  return super.onRenderProcessGone(view, detail)
                }
              }
              loadUrl("file:///android_asset/football_manager.html")
              webViewRef = this
            }
          },
        )
      }
    }
  }
}
