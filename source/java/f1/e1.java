package f1;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e1 implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f14944a;
    public final r0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f14946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p0.d f14948f;

    public e1(r0 r0Var, long j10, u uVar, boolean z10, boolean z11) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f14944a = atomicBoolean;
        p0.d dVarB = p0.d.b();
        this.f14948f = dVarB;
        this.b = r0Var;
        this.f14945c = j10;
        this.f14946d = uVar;
        this.f14947e = z10;
        if (z11) {
            atomicBoolean.set(true);
        } else {
            dVarB.c("stop");
        }
    }

    public static e1 a(w wVar, long j10) {
        x2.g.h(wVar, "The given PendingRecording cannot be null.");
        return new e1(wVar.getRecorder(), j10, wVar.getOutputOptions(), wVar.getIsPersistent(), true);
    }

    public static e1 b(w wVar, long j10) {
        x2.g.h(wVar, "The given PendingRecording cannot be null.");
        return new e1(wVar.getRecorder(), j10, wVar.getOutputOptions(), wVar.getIsPersistent(), false);
    }

    public u c() {
        return this.f14946d;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        f(0, null);
    }

    public long d() {
        return this.f14945c;
    }

    public void e() {
        close();
    }

    public final void f(int i10, Throwable th2) throws Throwable {
        this.f14948f.a();
        if (this.f14944a.getAndSet(true)) {
            return;
        }
        this.b.x0(this, i10, th2);
    }

    public void finalize() throws Throwable {
        try {
            this.f14948f.d();
            f(10, new RuntimeException("Recording stopped due to being garbage collected."));
        } finally {
            super.finalize();
        }
    }
}
