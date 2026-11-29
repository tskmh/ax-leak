package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f7233a;

    static {
        c0 qVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            qVar = new p();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            qVar = new q();
        }
        f7233a = qVar;
    }

    public static c0 a() {
        return f7233a;
    }
}
