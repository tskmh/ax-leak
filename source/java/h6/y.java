package h6;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class y implements i6.a {
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f18144c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<a> f18143a = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f18145d = new Object();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f18146a;
        public final Runnable b;

        public a(y yVar, Runnable runnable) {
            this.f18146a = yVar;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
                synchronized (this.f18146a.f18145d) {
                    this.f18146a.b();
                }
            } catch (Throwable th2) {
                synchronized (this.f18146a.f18145d) {
                    this.f18146a.b();
                    throw th2;
                }
            }
        }
    }

    public y(Executor executor) {
        this.b = executor;
    }

    public void b() {
        a aVarPoll = this.f18143a.poll();
        this.f18144c = aVarPoll;
        if (aVarPoll != null) {
            this.b.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f18145d) {
            try {
                this.f18143a.add(new a(this, runnable));
                if (this.f18144c == null) {
                    b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
