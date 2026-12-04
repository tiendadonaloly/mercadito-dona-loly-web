package com.mercaditodonaloly.app

import android.annotation.SuppressLint
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebSettings
import android.widget.Button
import android.widget.FrameLayout
import android.widget.Toast
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {
    private lateinit var webView: WebView
    private lateinit var loadingView: TextView
    private var pendingFileCallback: ValueCallback<Array<Uri>>? = null

    // Abre el selector de imágenes del teléfono y devuelve el archivo elegido
    // al campo <input type="file"> de la página cargada en el WebView.
    private val imagePickerLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        pendingFileCallback?.onReceiveValue(uri?.let { arrayOf(it) })
        pendingFileCallback = null
    }

    private val storeUrl = "https://tiendadonaloly.github.io/mercadito-dona-loly-web/"
    private val storeHost = "tiendadonaloly.github.io"
    private val deepGreen = Color.rgb(20, 66, 47)
    private val gold = Color.rgb(198, 163, 74)

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Reservar el espacio real de las barras del sistema para que el
        // encabezado de la tienda no quede debajo del reloj o la cámara.
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = deepGreen
        window.navigationBarColor = deepGreen
        window.decorView.systemUiVisibility = 0

        val root = FrameLayout(this).apply {
            setBackgroundColor(deepGreen)
            clipToPadding = false
        }
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        webView = WebView(this).apply {
            setBackgroundColor(Color.WHITE)
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.cacheMode = WebSettings.LOAD_DEFAULT
            settings.loadsImagesAutomatically = true
            settings.javaScriptCanOpenWindowsAutomatically = true
            settings.setSupportMultipleWindows(false)
            settings.useWideViewPort = true
            settings.loadWithOverviewMode = true
            webChromeClient = object : WebChromeClient() {
                override fun onShowFileChooser(
                    webView: WebView?,
                    filePathCallback: ValueCallback<Array<Uri>>?,
                    fileChooserParams: FileChooserParams?
                ): Boolean {
                    // Cerrar una selección anterior si el usuario vuelve a abrir el selector.
                    pendingFileCallback?.onReceiveValue(null)
                    pendingFileCallback = filePathCallback

                    if (filePathCallback == null) return false

                    return try {
                        imagePickerLauncher.launch("image/*")
                        true
                    } catch (_: Exception) {
                        pendingFileCallback?.onReceiveValue(null)
                        pendingFileCallback = null
                        Toast.makeText(this@MainActivity, "No se pudo abrir la galería", Toast.LENGTH_SHORT).show()
                        false
                    }
                }
            }
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                    val url = request?.url ?: return false
                    if (url.scheme == "https" && url.host == storeHost) return false
                    return openExternal(url.toString())
                }

                override fun onPageCommitVisible(view: WebView?, url: String?) {
                    loadingView.visibility = View.GONE
                }

                override fun onReceivedError(
                    view: WebView?,
                    request: WebResourceRequest?,
                    error: android.webkit.WebResourceError?
                ) {
                    if (request?.isForMainFrame == true) {
                        loadingView.text = "No se pudo conectar. Comprueba la conexión a Internet."
                        loadingView.visibility = View.VISIBLE
                    }
                }
            }
        }
        root.addView(webView, FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        ))

        // Pantalla local inmediata: la aplicación muestra algo útil mientras carga la tienda.
        loadingView = TextView(this).apply {
            text = "MERCADITO DOÑA LOLY\n\nConectando con la tienda…"
            textSize = 18f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setLineSpacing(dp(5).toFloat(), 1f)
            setBackgroundColor(deepGreen)
            elevation = dp(2).toFloat()
        }
        root.addView(loadingView, FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        ))

        // Botón compacto flotante: no ocupa una franja permanente de la tienda.
        val shareButton = Button(this).apply {
            text = "Compartir"
            isAllCaps = false
            textSize = 13f
            minHeight = 0
            minimumHeight = 0
            minWidth = 0
            minimumWidth = 0
            setPadding(dp(18), 0, dp(18), 0)
            setTextColor(deepGreen)
            backgroundTintList = ColorStateList.valueOf(Color.TRANSPARENT)
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = dp(24).toFloat()
                setColor(gold)
            }
            elevation = dp(5).toFloat()
            contentDescription = "Compartir Mercadito Doña Loly"
            setOnClickListener { shareApp() }
        }
        val shareParams = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            dp(40),
            Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
        ).apply {
            bottomMargin = dp(12)
        }
        root.addView(shareButton, shareParams)

        setContentView(root)
        ViewCompat.requestApplyInsets(root)

        if (savedInstanceState == null) webView.loadUrl(storeUrl)
        else webView.restoreState(savedInstanceState)
    }

    private fun shareApp() {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Mercadito Doña Loly")
            putExtra(
                Intent.EXTRA_TEXT,
                "¡Visita Mercadito Doña Loly! Puedes ver nuestra tienda aquí: $storeUrl"
            )
        }
        startActivity(Intent.createChooser(sendIntent, "Compartir Mercadito Doña Loly"))
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun openExternal(url: String): Boolean {
        return try {
            startActivity(Intent(Intent.ACTION_VIEW, android.net.Uri.parse(url)))
            true
        } catch (_: Exception) {
            Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
            true
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        webView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) webView.goBack()
        else super.onBackPressed()
    }

    override fun onDestroy() {
        if (::webView.isInitialized) webView.destroy()
        super.onDestroy()
    }
}