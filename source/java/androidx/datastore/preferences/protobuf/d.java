package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f1962a;
    public static final Class<?> b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f1963c;

    static {
        f1963c = (f1962a || a("org.robolectric.Robolectric") == null) ? false : true;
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
        if (f1962a) {
            return true;
        }
        return (b == null || f1963c) ? false : true;
    }
}
