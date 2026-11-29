package mw;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f24882a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f24883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24884d;

    public f(c cVar, Looper looper, int i10) {
        super(looper);
        this.f24883c = cVar;
        this.b = i10;
        this.f24882a = new i();
    }

    public void a(n nVar, Object obj) {
        h hVarA = h.a(nVar, obj);
        synchronized (this) {
            try {
                this.f24882a.a(hVarA);
                if (!this.f24884d) {
                    this.f24884d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new e("Could not send handler message");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                h hVarB = this.f24882a.b();
                if (hVarB == null) {
                    synchronized (this) {
                        hVarB = this.f24882a.b();
                        if (hVarB == null) {
                            this.f24884d = false;
                            return;
                        }
                    }
                }
                this.f24883c.g(hVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.b);
            if (!sendMessage(obtainMessage())) {
                throw new e("Could not send handler message");
            }
            this.f24884d = true;
        } catch (Throwable th2) {
            this.f24884d = false;
            throw th2;
        }
    }
}
