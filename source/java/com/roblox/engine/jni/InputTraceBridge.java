package com.roblox.engine.jni;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.core.view.InputDeviceCompat;
import com.github.luben.zstd.BuildConfig;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Keep
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003*\u0001\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0007J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0007J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0012H\u0007J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007J \u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001aH\u0007J!\u0010!\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001aH\u0083 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\""}, d2 = {"Lcom/roblox/engine/jni/InputTraceBridge;", BuildConfig.FLAVOR, "<init>", "()V", "mainHandler", "Landroid/os/Handler;", "forwardingEnabled", BuildConfig.FLAVOR, "viewRef", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "observedViewRef", "replayDownTime", BuildConfig.FLAVOR, "attachStateListener", "com/roblox/engine/jni/InputTraceBridge$attachStateListener$1", "Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;", "attach", BuildConfig.FLAVOR, "view", "detach", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "enableTouchForwarding", "getViewMetrics", BuildConfig.FLAVOR, "injectTouchEvent", "action", BuildConfig.FLAVOR, "pointerIds", BuildConfig.FLAVOR, "coords", "nativeRecordTouchEvent", "robloxengine_commonDefaultProtectionRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InputTraceBridge {
    private static boolean forwardingEnabled;

    @Nullable
    private static WeakReference<View> observedViewRef;
    private static long replayDownTime;

    @Nullable
    private static volatile WeakReference<View> viewRef;

    @NotNull
    public static final InputTraceBridge INSTANCE = new InputTraceBridge();

    @NotNull
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    @NotNull
    private static final InputTraceBridge$attachStateListener$1 attachStateListener = new View.OnAttachStateChangeListener() { // from class: com.roblox.engine.jni.InputTraceBridge$attachStateListener$1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            WeakReference weakReference = InputTraceBridge.observedViewRef;
            if ((weakReference != null ? (View) weakReference.get() : null) == view) {
                InputTraceBridge.viewRef = new WeakReference(view);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            WeakReference weakReference = InputTraceBridge.viewRef;
            if ((weakReference != null ? (View) weakReference.get() : null) == view) {
                InputTraceBridge.viewRef = null;
            }
        }
    };

    private InputTraceBridge() {
    }

    public static final void attach(@NotNull View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<View> weakReference = observedViewRef;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            view2.removeOnAttachStateChangeListener(attachStateListener);
        }
        observedViewRef = new WeakReference<>(view);
        view.addOnAttachStateChangeListener(attachStateListener);
        viewRef = view.isAttachedToWindow() ? new WeakReference<>(view) : null;
    }

    public static final void detach(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.removeOnAttachStateChangeListener(attachStateListener);
        WeakReference<View> weakReference = observedViewRef;
        if ((weakReference != null ? weakReference.get() : null) == view) {
            observedViewRef = null;
        }
        WeakReference<View> weakReference2 = viewRef;
        if ((weakReference2 != null ? weakReference2.get() : null) == view) {
            viewRef = null;
        }
    }

    public static final void enableTouchForwarding() {
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper())) {
            forwardingEnabled = true;
        } else {
            mainHandler.post(new Runnable() { // from class: com.roblox.engine.jni.a
                @Override // java.lang.Runnable
                public final void run() {
                    InputTraceBridge.forwardingEnabled = true;
                }
            });
        }
    }

    @Nullable
    public static final float[] getViewMetrics() {
        View view;
        WeakReference<View> weakReference = viewRef;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return null;
        }
        return new float[]{view.getWidth(), view.getHeight(), view.getResources().getDisplayMetrics().density};
    }

    public static final boolean injectTouchEvent(final int action, @NotNull final int[] pointerIds, @NotNull final float[] coords) {
        final View view;
        Handler handler;
        Intrinsics.checkNotNullParameter(pointerIds, "pointerIds");
        Intrinsics.checkNotNullParameter(coords, "coords");
        WeakReference<View> weakReference = viewRef;
        if (weakReference == null || (view = weakReference.get()) == null || (handler = view.getHandler()) == null) {
            return false;
        }
        return handler.post(new Runnable() { // from class: com.roblox.engine.jni.b
            @Override // java.lang.Runnable
            public final void run() {
                InputTraceBridge.injectTouchEvent$lambda$0(view, action, pointerIds, coords);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void injectTouchEvent$lambda$0(View view, int i10, int[] iArr, float[] fArr) {
        WeakReference<View> weakReference = viewRef;
        if ((weakReference != null ? weakReference.get() : null) == view && view.isAttachedToWindow()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if ((i10 & 255) == 0) {
                replayDownTime = jUptimeMillis;
            }
            int length = iArr.length;
            MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[length];
            for (int i11 = 0; i11 < length; i11++) {
                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                pointerProperties.id = iArr[i11];
                pointerProperties.toolType = 1;
                Unit unit = Unit.f21539a;
                pointerPropertiesArr[i11] = pointerProperties;
            }
            int length2 = iArr.length;
            MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[length2];
            for (int i12 = 0; i12 < length2; i12++) {
                MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                int i13 = i12 * 2;
                pointerCoords.x = fArr[i13];
                pointerCoords.y = fArr[i13 + 1];
                pointerCoords.pressure = 1.0f;
                pointerCoords.size = 1.0f;
                Unit unit2 = Unit.f21539a;
                pointerCoordsArr[i12] = pointerCoords;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(replayDownTime, jUptimeMillis, i10, iArr.length, pointerPropertiesArr, pointerCoordsArr, 0, 0, 1.0f, 1.0f, 0, 0, InputDeviceCompat.SOURCE_TOUCHSCREEN, 0);
            view.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
    }

    private static final native boolean nativeRecordTouchEvent(int action, int[] pointerIds, float[] coords);

    public static final void onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (forwardingEnabled) {
            int pointerCount = event.getPointerCount();
            int[] iArr = new int[pointerCount];
            float[] fArr = new float[pointerCount * 2];
            for (int i10 = 0; i10 < pointerCount; i10++) {
                iArr[i10] = event.getPointerId(i10);
                int i11 = i10 * 2;
                fArr[i11] = event.getX(i10);
                fArr[i11 + 1] = event.getY(i10);
            }
            forwardingEnabled = nativeRecordTouchEvent(event.getAction(), iArr, fArr);
        }
    }
}
