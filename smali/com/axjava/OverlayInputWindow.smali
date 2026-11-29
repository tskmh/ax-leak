package com.axjava;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
public final class OverlayInputWindow {
    private static final java.util.ArrayDeque<java.lang.String> EVENTS = null;
    private static final android.view.ViewTreeObserver.OnWindowFocusChangeListener FOCUS = null;
    private static final android.os.Handler UI = null;
    private static volatile java.lang.ref.WeakReference<android.app.Activity> activity;
    private static android.app.Dialog dialog;
    private static volatile boolean failed;
    private static volatile int gameFocus;
    private static android.view.View observed;
    private static volatile boolean wanted;


    /* JADX INFO: renamed from: $r8$lambda$YVU4R66ycLn-jUj58ofFYzYRC7A, reason: not valid java name */
    public static /* synthetic */ void m4$r8$lambda$YVU4R66ycLnjUj58ofFYzYRC7A() {
            apply()
            return
    }

    static {
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.axjava.OverlayInputWindow.UI = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            com.axjava.OverlayInputWindow.EVENTS = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r1 = 0
            r0.<init>(r1)
            com.axjava.OverlayInputWindow.activity = r0
            r0 = -1
            com.axjava.OverlayInputWindow.gameFocus = r0
            com.axjava.OverlayInputWindow$$ExternalSyntheticLambda2 r0 = new com.axjava.OverlayInputWindow$$ExternalSyntheticLambda2
            r0.<init>()
            com.axjava.OverlayInputWindow.FOCUS = r0
            return
    }

    public OverlayInputWindow() {
            r0 = this;
            r0.<init>()
            return
    }

    static /* synthetic */ void access$000(java.lang.String r0) {
            push(r0)
            return
    }

    private static void apply() {
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.axjava.OverlayInputWindow.activity
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r1 = com.axjava.OverlayInputWindow.wanted
            if (r1 == 0) goto L74
            if (r0 == 0) goto L74
            boolean r1 = r0.isFinishing()
            if (r1 != 0) goto L74
            boolean r1 = r0.isDestroyed()
            if (r1 == 0) goto L1b
            goto L74
        L1b:
            android.app.Dialog r1 = com.axjava.OverlayInputWindow.dialog
            if (r1 == 0) goto L20
            return
        L20:
            r1 = 1
            r2 = 0
            com.axjava.OverlayInputWindow$1 r3 = new com.axjava.OverlayInputWindow$1     // Catch: java.lang.RuntimeException -> L67
            r3.<init>(r0, r0)     // Catch: java.lang.RuntimeException -> L67
            r3.requestWindowFeature(r1)     // Catch: java.lang.RuntimeException -> L67
            r3.setCancelable(r2)     // Catch: java.lang.RuntimeException -> L67
            android.widget.FrameLayout r4 = new android.widget.FrameLayout     // Catch: java.lang.RuntimeException -> L67
            r4.<init>(r0)     // Catch: java.lang.RuntimeException -> L67
            r3.setContentView(r4)     // Catch: java.lang.RuntimeException -> L67
            android.view.Window r4 = r3.getWindow()     // Catch: java.lang.RuntimeException -> L67
            android.graphics.drawable.ColorDrawable r5 = new android.graphics.drawable.ColorDrawable     // Catch: java.lang.RuntimeException -> L67
            r5.<init>(r2)     // Catch: java.lang.RuntimeException -> L67
            r4.setBackgroundDrawable(r5)     // Catch: java.lang.RuntimeException -> L67
            r5 = 10
            r4.clearFlags(r5)     // Catch: java.lang.RuntimeException -> L67
            r5 = 3
            r4.setSoftInputMode(r5)     // Catch: java.lang.RuntimeException -> L67
            android.view.View r5 = r4.getDecorView()     // Catch: java.lang.RuntimeException -> L67
            android.view.Window r0 = r0.getWindow()     // Catch: java.lang.RuntimeException -> L67
            android.view.View r0 = r0.getDecorView()     // Catch: java.lang.RuntimeException -> L67
            int r0 = r0.getSystemUiVisibility()     // Catch: java.lang.RuntimeException -> L67
            r5.setSystemUiVisibility(r0)     // Catch: java.lang.RuntimeException -> L67
            r3.show()     // Catch: java.lang.RuntimeException -> L67
            r0 = -1
            r4.setLayout(r0, r0)     // Catch: java.lang.RuntimeException -> L67
            com.axjava.OverlayInputWindow.dialog = r3     // Catch: java.lang.RuntimeException -> L67
            goto L73
        L67:
            r0 = move-exception
            com.axjava.OverlayInputWindow.wanted = r2
            com.axjava.OverlayInputWindow.failed = r1
            java.lang.String r1 = "ArceusOverlay"
            java.lang.String r2 = "Cannot show input window"
            android.util.Log.e(r1, r2, r0)
        L73:
            return
        L74:
            android.app.Dialog r0 = com.axjava.OverlayInputWindow.dialog
            if (r0 == 0) goto L7e
            r0.dismiss()
            r0 = 0
            com.axjava.OverlayInputWindow.dialog = r0
        L7e:
            java.lang.String r0 = "F 0"
            push(r0)
            return
    }

    public static void attach(android.app.Activity r2) {
            if (r2 == 0) goto L23
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.axjava.OverlayInputWindow.activity
            java.lang.Object r0 = r0.get()
            if (r0 != r2) goto Lb
            goto L23
        Lb:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            com.axjava.OverlayInputWindow.activity = r0
            r0 = -1
            com.axjava.OverlayInputWindow.gameFocus = r0
            r0 = 0
            com.axjava.OverlayInputWindow.failed = r0
            android.os.Handler r0 = com.axjava.OverlayInputWindow.UI
            com.axjava.OverlayInputWindow$$ExternalSyntheticLambda0 r1 = new com.axjava.OverlayInputWindow$$ExternalSyntheticLambda0
            r1.<init>(r2)
            r0.post(r1)
            return
        L23:
            return
    }

    public static int gameFocus() {
            int r0 = com.axjava.OverlayInputWindow.gameFocus
            return r0
    }

    static /* synthetic */ void lambda$attach$1(android.app.Activity r2) {
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.axjava.OverlayInputWindow.activity
            java.lang.Object r0 = r0.get()
            if (r0 == r2) goto L9
            return
        L9:
            android.view.View r0 = com.axjava.OverlayInputWindow.observed
            if (r0 == 0) goto L22
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            boolean r0 = r0.isAlive()
            if (r0 == 0) goto L22
            android.view.View r0 = com.axjava.OverlayInputWindow.observed
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            android.view.ViewTreeObserver$OnWindowFocusChangeListener r1 = com.axjava.OverlayInputWindow.FOCUS
            r0.removeOnWindowFocusChangeListener(r1)
        L22:
            android.app.Dialog r0 = com.axjava.OverlayInputWindow.dialog
            if (r0 == 0) goto L2c
            r0.dismiss()
            r0 = 0
            com.axjava.OverlayInputWindow.dialog = r0
        L2c:
            android.view.Window r2 = r2.getWindow()
            android.view.View r2 = r2.getDecorView()
            com.axjava.OverlayInputWindow.observed = r2
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            android.view.ViewTreeObserver$OnWindowFocusChangeListener r0 = com.axjava.OverlayInputWindow.FOCUS
            r2.addOnWindowFocusChangeListener(r0)
            android.view.View r2 = com.axjava.OverlayInputWindow.observed
            boolean r2 = r2.hasWindowFocus()
            com.axjava.OverlayInputWindow.gameFocus = r2
            apply()
            return
    }

    static /* synthetic */ void lambda$static$0(boolean r0) {
            com.axjava.OverlayInputWindow.gameFocus = r0
            return
    }

    public static java.lang.String poll() {
            java.util.ArrayDeque<java.lang.String> r0 = com.axjava.OverlayInputWindow.EVENTS
            monitor-enter(r0)
            java.lang.Object r1 = r0.pollFirst()     // Catch: java.lang.Throwable -> Lb
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return r1
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    private static void push(java.lang.String r3) {
            java.util.ArrayDeque<java.lang.String> r0 = com.axjava.OverlayInputWindow.EVENTS
            monitor-enter(r0)
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L18
            r2 = 512(0x200, float:7.17E-43)
            if (r1 < r2) goto L13
            r0.clear()     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = "F 0"
            r0.add(r1)     // Catch: java.lang.Throwable -> L18
        L13:
            r0.add(r3)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return
        L18:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r3
    }

    public static boolean request(boolean r3) {
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.axjava.OverlayInputWindow.activity
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            r1 = 0
            if (r0 == 0) goto L31
            boolean r2 = r0.isFinishing()
            if (r2 != 0) goto L31
            boolean r0 = r0.isDestroyed()
            if (r0 == 0) goto L18
            goto L31
        L18:
            if (r3 == 0) goto L1f
            boolean r0 = com.axjava.OverlayInputWindow.failed
            if (r0 == 0) goto L1f
            return r1
        L1f:
            boolean r0 = com.axjava.OverlayInputWindow.wanted
            if (r0 == r3) goto L2f
            com.axjava.OverlayInputWindow.wanted = r3
            android.os.Handler r3 = com.axjava.OverlayInputWindow.UI
            com.axjava.OverlayInputWindow$$ExternalSyntheticLambda1 r0 = new com.axjava.OverlayInputWindow$$ExternalSyntheticLambda1
            r0.<init>()
            r3.post(r0)
        L2f:
            r3 = 1
            return r3
        L31:
            return r1
    }
}
