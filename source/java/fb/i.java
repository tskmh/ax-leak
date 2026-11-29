package fb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f15778a = new Object();
    public static volatile h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f15779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile h f15780d;

    public static void a() {
        f15779c = true;
    }

    public static void b() {
        if (f15780d == null) {
            f15780d = new h(null);
        }
    }

    public static void c() {
        if (b == null) {
            b = new h(null);
        }
    }

    public static boolean d() {
        synchronized (f15778a) {
        }
        return false;
    }
}
