package ce;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f5025a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f5027d;

    public z0(a1 a1Var, e eVar, int i10, int i11) {
        this.f5027d = a1Var;
        this.f5025a = eVar;
        this.b = i10;
        this.f5026c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var = this.f5027d;
        e eVar = this.f5025a;
        a1Var.j(new g(eVar.h(), this.b, this.f5026c, eVar.a(), eVar.j(), eVar.l(), eVar.k(), eVar.g(), eVar.m()));
    }
}
