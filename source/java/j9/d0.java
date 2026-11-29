package j9;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static d0 f20250e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20251a;
    public final ScheduledExecutorService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f20252c = new x(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20253d = 1;

    public d0(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.f20251a = context.getApplicationContext();
    }

    public static synchronized d0 b(Context context) {
        try {
            if (f20250e == null) {
                db.e.a();
                f20250e = new d0(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new w9.b("MessengerIpcClient"))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20250e;
    }

    public final Task c(int i10, Bundle bundle) {
        return g(new z(f(), i10, bundle));
    }

    public final Task d(int i10, Bundle bundle) {
        return g(new c0(f(), i10, bundle));
    }

    public final synchronized int f() {
        int i10;
        i10 = this.f20253d;
        this.f20253d = i10 + 1;
        return i10;
    }

    public final synchronized Task g(a0 a0Var) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(a0Var.toString()));
            }
            if (!this.f20252c.g(a0Var)) {
                x xVar = new x(this, null);
                this.f20252c = xVar;
                xVar.g(a0Var);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a0Var.b.a();
    }
}
