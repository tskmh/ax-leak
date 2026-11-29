package bl;

import mw.c;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static c f4458a;

    public static c a() {
        if (f4458a == null) {
            synchronized (b.class) {
                try {
                    if (f4458a == null) {
                        f4458a = c.b().a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f4458a;
    }
}
