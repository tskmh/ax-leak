package com.axjava;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
public class AXWebViewController {
    public static android.webkit.WebView sWebView;




    public AXWebViewController() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void evalJs(java.lang.String r2) {
            android.webkit.WebView r0 = com.axjava.AXWebViewController.sWebView
            if (r0 == 0) goto L8
            r1 = 0
            r0.evaluateJavascript(r2, r1)
        L8:
            return
    }

    public static java.lang.String getRandomUserAgent() {
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            r1 = 12
            int r0 = r0.nextInt(r1)
            switch(r0) {
                case 0: goto L11;
                case 1: goto L14;
                case 2: goto L17;
                case 3: goto L1a;
                case 4: goto L1d;
                case 5: goto L20;
                case 6: goto L23;
                case 7: goto L26;
                case 8: goto L29;
                case 9: goto L2c;
                case 10: goto L2f;
                case 11: goto L32;
                default: goto Le;
            }
        Le:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; SM-G998B) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L11:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; SM-G998B) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L14:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; SM-S918B) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L17:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; SM-S926B) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L1a:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Mobile Safari/537.36"
            return r0
        L1d:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L20:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; Pixel 8 Pro) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L23:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 13; 2201123G) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Mobile Safari/537.36"
            return r0
        L26:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; 23127PN0CG) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L29:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; CPH2481) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L2c:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 13; V2230) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Mobile Safari/537.36"
            return r0
        L2f:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 14; M2102J20SG) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Mobile Safari/537.36"
            return r0
        L32:
            java.lang.String r0 = "Mozilla/5.0 (Linux; Android 13; LE2123) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Mobile Safari/537.36"
            return r0
    }

    public static native void nativeOnButtonClicked();

    public static native void nativeOnJsMessage(java.lang.String r0);

    public static native void nativeOnPageFinished(java.lang.String r0);

    public static native void nativeOnPageStarted(java.lang.String r0);

    public static native void nativeOnRedirect(java.lang.String r0);

    @android.annotation.SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    public static android.app.Dialog openControlledWebView(android.app.Activity r11, java.lang.String r12) {
            android.app.Dialog r0 = new android.app.Dialog
            r0.<init>(r11)
            android.widget.LinearLayout r1 = new android.widget.LinearLayout
            r1.<init>(r11)
            r2 = 1
            r1.setOrientation(r2)
            android.view.ViewGroup$LayoutParams r3 = new android.view.ViewGroup$LayoutParams
            r4 = -1
            r3.<init>(r4, r4)
            r1.setLayoutParams(r3)
            android.widget.Button r3 = new android.widget.Button
            r3.<init>(r11)
            java.lang.String r5 = "Auto Complete Key system"
            r3.setText(r5)
            com.axjava.AXWebViewController$3 r5 = new com.axjava.AXWebViewController$3
            r5.<init>()
            r3.setOnClickListener(r5)
            android.widget.LinearLayout$LayoutParams r5 = new android.widget.LinearLayout$LayoutParams
            r6 = -2
            r5.<init>(r4, r6)
            r3.setLayoutParams(r5)
            android.webkit.WebView r7 = new android.webkit.WebView
            r7.<init>(r11)
            com.axjava.AXWebViewController.sWebView = r7
            android.widget.LinearLayout$LayoutParams r8 = new android.widget.LinearLayout$LayoutParams
            r9 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            r8.<init>(r4, r9, r10)
            r7.setLayoutParams(r8)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setJavaScriptEnabled(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setDomStorageEnabled(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setDatabaseEnabled(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            java.lang.String r9 = getRandomUserAgent()
            r8.setUserAgentString(r9)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setAllowFileAccess(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setAllowContentAccess(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setJavaScriptCanOpenWindowsAutomatically(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setSupportMultipleWindows(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setLoadWithOverviewMode(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setUseWideViewPort(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setSupportZoom(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r8.setBuiltInZoomControls(r2)
            android.webkit.WebSettings r8 = r7.getSettings()
            r9 = 0
            r8.setDisplayZoomControls(r9)
            android.webkit.WebSettings r8 = r7.getSettings()
            r9 = 2
            r8.setMixedContentMode(r9)
            android.webkit.CookieManager r8 = android.webkit.CookieManager.getInstance()
            r8.setAcceptCookie(r2)
            r8.setAcceptThirdPartyCookies(r7, r2)
            android.webkit.WebStorage r8 = android.webkit.WebStorage.getInstance()
            com.axjava.AXWebViewController$1 r8 = new com.axjava.AXWebViewController$1
            r8.<init>()
            java.lang.String r9 = "AXNative"
            r7.addJavascriptInterface(r8, r9)
            android.webkit.WebChromeClient r8 = new android.webkit.WebChromeClient
            r8.<init>()
            r7.setWebChromeClient(r8)
            com.axjava.AXWebViewController$2 r8 = new com.axjava.AXWebViewController$2
            r8.<init>()
            r7.setWebViewClient(r8)
            r7.resumeTimers()
            r7.onResume()
            r1.addView(r3)
            r1.addView(r7)
            r0.setContentView(r1)
            r0.show()
            android.view.Window r8 = r0.getWindow()
            if (r8 == 0) goto Lef
            r8.setLayout(r4, r4)
        Lef:
            r7.loadUrl(r12)
            android.webkit.CookieManager r8 = android.webkit.CookieManager.getInstance()
            r8.flush()
            return r0
    }
}
