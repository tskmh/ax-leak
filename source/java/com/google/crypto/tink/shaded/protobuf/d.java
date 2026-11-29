package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f8342a;
    public static final Class<?> b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f8343c;

    static {
        f8343c = (f8342a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    public static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class<?> b() {
        return b;
    }

    public static boolean c() {
        if (f8342a) {
            return true;
        }
        return (b == null || f8343c) ? false : true;
    }
}
