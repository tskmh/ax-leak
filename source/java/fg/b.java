package fg;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f16137a;

    public static b b() {
        if (f16137a == null) {
            f16137a = new b();
        }
        return f16137a;
    }

    @Override // fg.a
    public long a() {
        return System.currentTimeMillis();
    }
}
