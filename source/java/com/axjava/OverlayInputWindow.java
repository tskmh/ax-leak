package com.axjava;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
public final class OverlayInputWindow {
    private static Dialog dialog;
    private static volatile boolean failed;
    private static View observed;
    private static volatile boolean wanted;
    private static final Handler UI = new Handler(Looper.getMainLooper());
    private static final ArrayDeque<String> EVENTS = new ArrayDeque<>();
    private static volatile WeakReference<Activity> activity = new WeakReference<>(null);
    private static volatile int gameFocus = -1;
    private static final ViewTreeObserver.OnWindowFocusChangeListener FOCUS = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.axjava.OverlayInputWindow$$ExternalSyntheticLambda2
        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z10) {
            OverlayInputWindow.gameFocus = z10 ? 1 : 0;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static void push(String str) {
        ArrayDeque<String> arrayDeque = EVENTS;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= 512) {
                arrayDeque.clear();
                arrayDeque.add("F 0");
            }
            arrayDeque.add(str);
        }
    }

    public static String poll() {
        String strPollFirst;
        ArrayDeque<String> arrayDeque = EVENTS;
        synchronized (arrayDeque) {
            strPollFirst = arrayDeque.pollFirst();
        }
        return strPollFirst;
    }

    public static void attach(final Activity activity2) {
        if (activity2 == null || activity.get() == activity2) {
            return;
        }
        activity = new WeakReference<>(activity2);
        gameFocus = -1;
        failed = false;
        UI.post(new Runnable() { // from class: com.axjava.OverlayInputWindow$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OverlayInputWindow.lambda$attach$1(activity2);
            }
        });
    }

    static /* synthetic */ void lambda$attach$1(Activity activity2) {
        if (activity.get() != activity2) {
            return;
        }
        View view = observed;
        if (view != null && view.getViewTreeObserver().isAlive()) {
            observed.getViewTreeObserver().removeOnWindowFocusChangeListener(FOCUS);
        }
        Dialog dialog2 = dialog;
        if (dialog2 != null) {
            dialog2.dismiss();
            dialog = null;
        }
        View decorView = activity2.getWindow().getDecorView();
        observed = decorView;
        decorView.getViewTreeObserver().addOnWindowFocusChangeListener(FOCUS);
        gameFocus = observed.hasWindowFocus() ? 1 : 0;
        apply();
    }

    public static int gameFocus() {
        return gameFocus;
    }

    public static boolean request(boolean z10) {
        Activity activity2 = activity.get();
        if (activity2 == null || activity2.isFinishing() || activity2.isDestroyed()) {
            return false;
        }
        if (z10 && failed) {
            return false;
        }
        if (wanted != z10) {
            wanted = z10;
            UI.post(new Runnable() { // from class: com.axjava.OverlayInputWindow$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    OverlayInputWindow.apply();
                }
            });
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void apply() {
        final Activity activity2 = activity.get();
        if (!wanted || activity2 == null || activity2.isFinishing() || activity2.isDestroyed()) {
            Dialog dialog2 = dialog;
            if (dialog2 != null) {
                dialog2.dismiss();
                dialog = null;
            }
            push("F 0");
            return;
        }
        if (dialog != null) {
            return;
        }
        try {
            Dialog dialog3 = new Dialog(activity2) { // from class: com.axjava.OverlayInputWindow.1
                private void position(MotionEvent motionEvent) {
                    int[] iArr = new int[2];
                    activity2.getWindow().getDecorView().getLocationOnScreen(iArr);
                    OverlayInputWindow.push("M " + (motionEvent.getRawX() - iArr[0]) + " " + (motionEvent.getRawY() - iArr[1]));
                }

                @Override // android.app.Dialog, android.view.Window.Callback
                public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                    position(motionEvent);
                    switch (motionEvent.getActionMasked()) {
                        case 0:
                            OverlayInputWindow.push("B 1");
                            break;
                        case 1:
                        case 3:
                            OverlayInputWindow.push("B 0");
                            break;
                    }
                    return true;
                }

                @Override // android.app.Dialog, android.view.Window.Callback
                public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                    position(motionEvent);
                    if (motionEvent.getActionMasked() == 8) {
                        OverlayInputWindow.push("W " + motionEvent.getAxisValue(9));
                        return true;
                    }
                    return true;
                }

                @Override // android.app.Dialog, android.view.Window.Callback
                public boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    String str;
                    int i10 = keyEvent.getAction() == 0 ? 1 : 0;
                    switch (keyEvent.getKeyCode()) {
                        case 4:
                        case 111:
                            str = "Escape";
                            break;
                        case MotionEventCompat.AXIS_WHEEL /* 21 */:
                            str = "Left";
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            str = "Right";
                            break;
                        case 66:
                        case 160:
                            str = "Return";
                            break;
                        case 67:
                            str = "Backspace";
                            break;
                        case 112:
                            str = "Delete";
                            break;
                        case 122:
                            str = "Home";
                            break;
                        case 123:
                            str = "End";
                            break;
                        default:
                            str = null;
                            break;
                    }
                    if (str != null) {
                        OverlayInputWindow.push("K " + str + " " + i10);
                        return true;
                    }
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if (i10 != 0 && unicodeChar >= 32 && unicodeChar <= 126) {
                        OverlayInputWindow.push("C " + unicodeChar);
                        return true;
                    }
                    return super.dispatchKeyEvent(keyEvent);
                }

                @Override // android.app.Dialog, android.view.Window.Callback
                public void onWindowFocusChanged(boolean z10) {
                    super.onWindowFocusChanged(z10);
                    if (!z10) {
                        OverlayInputWindow.push("F 0");
                    }
                }
            };
            dialog3.requestWindowFeature(1);
            dialog3.setCancelable(false);
            dialog3.setContentView(new FrameLayout(activity2));
            Window window = dialog3.getWindow();
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.clearFlags(10);
            window.setSoftInputMode(3);
            window.getDecorView().setSystemUiVisibility(activity2.getWindow().getDecorView().getSystemUiVisibility());
            dialog3.show();
            window.setLayout(-1, -1);
            dialog = dialog3;
        } catch (RuntimeException e10) {
            wanted = false;
            failed = true;
            Log.e("ArceusOverlay", "Cannot show input window", e10);
        }
    }
}
