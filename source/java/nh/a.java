package nh;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ok.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class a<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AtomicBoolean f25618a = new AtomicBoolean(false);
    public AtomicInteger b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f25619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledExecutorService f25620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ScheduledFuture<?> f25621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25622f;

    public a(String str) {
        this.f25622f = str;
    }

    public abstract void a(T t8);

    public final ScheduledExecutorService b() {
        if (this.f25620d == null) {
            this.f25620d = Executors.newSingleThreadScheduledExecutor();
        }
        return this.f25620d;
    }

    public final synchronized T c() {
        return this.f25619c;
    }

    public final void d(long j10) {
        this.f25621e = b().schedule(this, j10, TimeUnit.MILLISECONDS);
    }

    public synchronized void e(T t8) {
        try {
            if (!this.f25618a.get() && (g() <= 0 || this.b.incrementAndGet() < g())) {
                long jF = f();
                if (jF <= 0) {
                    a(t8);
                    return;
                }
                q.h(this.f25622f, "queue value: " + t8);
                this.f25619c = t8;
                if (this.f25621e == null) {
                    d(jF);
                }
                return;
            }
            ScheduledFuture<?> scheduledFuture = this.f25621e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.f25619c = t8;
            q.h(this.f25622f, "set immediately: " + t8);
            a(t8);
            this.f25618a.set(true);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract long f();

    public abstract int g();

    @Override // java.lang.Runnable
    public synchronized void run() {
        a(c());
        this.f25618a.set(true);
    }
}
