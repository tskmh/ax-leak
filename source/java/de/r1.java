package de;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class r1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tb.k f12269a;

    public r1() {
        this.f12269a = null;
    }

    public final tb.k a() {
        return this.f12269a;
    }

    public final void b(Exception exc) {
        tb.k kVar = this.f12269a;
        if (kVar != null) {
            kVar.d(exc);
        }
    }

    public abstract void c();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            c();
        } catch (Exception e10) {
            b(e10);
        }
    }

    public r1(tb.k kVar) {
        this.f12269a = kVar;
    }
}
