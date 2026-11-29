package q0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ScheduledExecutorService f29764a;

    public static ScheduledExecutorService a() {
        if (f29764a != null) {
            return f29764a;
        }
        synchronized (h.class) {
            try {
                if (f29764a == null) {
                    f29764a = new e(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f29764a;
    }
}
