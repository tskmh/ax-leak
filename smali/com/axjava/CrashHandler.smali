package com.axjava;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
public final class CrashHandler {
    public static final java.lang.Thread.UncaughtExceptionHandler DEFAULT_UNCAUGHT_EXCEPTION_HANDLER = null;


    static {
            java.lang.Thread$UncaughtExceptionHandler r0 = java.lang.Thread.getDefaultUncaughtExceptionHandler()
            com.axjava.CrashHandler.DEFAULT_UNCAUGHT_EXCEPTION_HANDLER = r0
            return
    }

    public CrashHandler() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void init(android.content.Context r1, boolean r2) {
            com.axjava.CrashHandler$1 r0 = new com.axjava.CrashHandler$1
            r0.<init>(r1)
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r0)
            return
    }
}
