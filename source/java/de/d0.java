package de;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class d0 extends RuntimeException {
    public d0(String str) {
        super(str);
    }

    public d0(String str, Throwable th2) {
        super("Failed to initialize FileStorage", th2);
    }
}
