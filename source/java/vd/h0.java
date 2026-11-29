package vd;

import android.os.RemoteException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class h0 extends m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.d f34313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f34314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f34315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb.k f34316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n0 f34317g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(n0 n0Var, tb.k kVar, int i10, c.d dVar, long j10, long j11, tb.k kVar2) {
        super(n0Var, kVar);
        this.f34313c = dVar;
        this.f34314d = j10;
        this.f34315e = j11;
        this.f34316f = kVar2;
        this.f34317g = n0Var;
    }

    @Override // ge.u0
    public final void b() {
        if (n0.j(this.f34317g)) {
            super.a(new b(-2, null));
            return;
        }
        if (n0.i(this.f34317g, 0)) {
            super.a(new b(-14, null));
            return;
        }
        try {
            n0 n0Var = this.f34317g;
            ((ge.l0) n0Var.f34348f.e()).p0(n0.a(n0Var, this.f34313c, this.f34314d, this.f34315e, 0), new k0(this.f34317g, this.f34316f, this.f34314d));
        } catch (RemoteException e10) {
            this.f34317g.f34344a.b(e10, "requestExpressIntegrityToken(%s, %s, %s)", this.f34313c.b(), this.f34313c.c(), Long.valueOf(this.f34314d));
            this.f34316f.d(new b(-100, e10));
        }
    }
}
