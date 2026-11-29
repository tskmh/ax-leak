package m9;

import android.app.Activity;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a0 extends t1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w1.b f23003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f23004g;

    public a0(j jVar, f fVar, k9.e eVar) {
        super(jVar, eVar);
        this.f23003f = new w1.b();
        this.f23004g = fVar;
        this.f23049a.f("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, f fVar, b bVar) {
        j jVarC = i.c(activity);
        a0 a0Var = (a0) jVarC.d("ConnectionlessLifecycleHelper", a0.class);
        if (a0Var == null) {
            a0Var = new a0(jVarC, fVar, k9.e.o());
        }
        o9.s.m(bVar, "ApiKey cannot be null");
        a0Var.f23003f.add(bVar);
        fVar.b(a0Var);
    }

    @Override // m9.i
    public final void h() {
        super.h();
        v();
    }

    @Override // m9.t1, m9.i
    public final void j() {
        super.j();
        v();
    }

    @Override // m9.t1, m9.i
    public final void k() {
        super.k();
        this.f23004g.c(this);
    }

    @Override // m9.t1
    public final void m(k9.b bVar, int i10) {
        this.f23004g.H(bVar, i10);
    }

    @Override // m9.t1
    public final void n() {
        this.f23004g.I();
    }

    public final w1.b t() {
        return this.f23003f;
    }

    public final void v() {
        if (this.f23003f.isEmpty()) {
            return;
        }
        this.f23004g.b(this);
    }
}
