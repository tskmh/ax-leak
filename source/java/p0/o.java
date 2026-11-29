package p0;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Handler f28676a;

    public static Handler a() {
        if (f28676a != null) {
            return f28676a;
        }
        synchronized (o.class) {
            try {
                if (f28676a == null) {
                    f28676a = u2.i.a(Looper.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f28676a;
    }
}
