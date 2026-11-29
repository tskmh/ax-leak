package mw;

import android.util.Log;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f24844a = new i();
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f24845c;

    public b(c cVar) {
        this.b = cVar;
    }

    public void a(n nVar, Object obj) {
        h hVarA = h.a(nVar, obj);
        synchronized (this) {
            try {
                this.f24844a.a(hVarA);
                if (!this.f24845c) {
                    this.f24845c = true;
                    this.b.e().execute(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    h hVarC = this.f24844a.c(1000);
                    if (hVarC == null) {
                        synchronized (this) {
                            hVarC = this.f24844a.b();
                            if (hVarC == null) {
                                this.f24845c = false;
                                this.f24845c = false;
                                return;
                            }
                        }
                    }
                    this.b.g(hVarC);
                } catch (InterruptedException e10) {
                    Log.w("Event", Thread.currentThread().getName() + " was interruppted", e10);
                    this.f24845c = false;
                    return;
                }
            } catch (Throwable th2) {
                this.f24845c = false;
                throw th2;
            }
        }
    }
}
