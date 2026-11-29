package xq;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class e0 implements wt.d<fr.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f37023a;
    public final wt.i<fr.c> b;

    public e0(c0 c0Var, wt.i<fr.c> iVar) {
        this.f37023a = c0Var;
        this.b = iVar;
    }

    public static e0 a(c0 c0Var, wt.i<fr.c> iVar) {
        return new e0(c0Var, iVar);
    }

    public static fr.a c(c0 c0Var, fr.c cVar) {
        return (fr.a) wt.h.e(c0Var.b(cVar));
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fr.a get() {
        return c(this.f37023a, this.b.get());
    }
}
