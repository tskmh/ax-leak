package nh;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import ok.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class b<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f25623a;
    public ScheduledExecutorService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScheduledFuture<?> f25624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25625d;

    public b(String str) {
        this.f25625d = str;
    }

    public abstract void a(T t8);

    public final ScheduledExecutorService b() {
        if (this.b == null) {
            this.b = Executors.newSingleThreadScheduledExecutor();
        }
        return this.b;
    }

    public final synchronized T c() {
        return this.f25623a;
    }

    public final void d(long j10) {
        this.f25624c = b().schedule(this, j10, TimeUnit.MILLISECONDS);
    }

    public void e(T t8, long j10) {
        ScheduledFuture<?> scheduledFuture = this.f25624c;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.f25624c.cancel(true);
        }
        if (j10 <= 0) {
            a(t8);
            return;
        }
        q.h(this.f25625d, "queue value: " + t8);
        this.f25623a = t8;
        d(j10);
    }

    @Override // java.lang.Runnable
    public void run() {
        a(c());
    }
}
