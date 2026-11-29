package o9;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f27018a = new Object();
    public static int b = 9;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static s1 f27019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HandlerThread f27020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f27021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f27022f;

    @NonNull
    public static j a(@NonNull Context context) {
        synchronized (f27018a) {
            try {
                if (f27019c == null) {
                    f27019c = new s1(context.getApplicationContext(), f27022f ? b().getLooper() : context.getMainLooper(), f27021e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f27019c;
    }

    @NonNull
    public static HandlerThread b() {
        synchronized (f27018a) {
            try {
                HandlerThread handlerThread = f27020d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", b);
                f27020d = handlerThread2;
                handlerThread2.start();
                return f27020d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract k9.b c(p1 p1Var, ServiceConnection serviceConnection, String str, Executor executor);

    public final void d(@NonNull String str, @NonNull String str2, int i10, @NonNull ServiceConnection serviceConnection, @NonNull String str3, boolean z10) {
        e(new p1(str, str2, 4225, z10), serviceConnection, str3);
    }

    public abstract void e(p1 p1Var, ServiceConnection serviceConnection, String str);
}
