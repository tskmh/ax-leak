package s0;

import android.graphics.Matrix;
import g0.i1;
import n0.e0;
import n0.z3;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f31152a;

    public c(e0 e0Var) {
        this.f31152a = e0Var;
    }

    @Override // g0.i1
    public void a(p0.i.b bVar) {
        this.f31152a.a(bVar);
    }

    @Override // g0.i1
    public int b() {
        return this.f31152a.b().b();
    }

    @Override // g0.i1
    public z3 c() {
        return this.f31152a.c();
    }

    @Override // g0.i1
    public int d() {
        return 0;
    }

    @Override // g0.i1
    public Matrix e() {
        return new Matrix();
    }

    public e0 f() {
        return this.f31152a;
    }

    @Override // g0.i1
    public long getTimestamp() {
        return this.f31152a.getTimestamp();
    }
}
