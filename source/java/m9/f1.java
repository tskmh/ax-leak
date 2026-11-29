package m9;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class f1 extends rb.d implements l9.h.a, l9.h.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l9.a.AbstractC0423a f23038h = qb.e.f29992c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23039a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l9.a.AbstractC0423a f23040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f23041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o9.f f23042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public qb.f f23043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e1 f23044g;

    public f1(Context context, Handler handler, @NonNull o9.f fVar) {
        l9.a.AbstractC0423a abstractC0423a = f23038h;
        this.f23039a = context;
        this.b = handler;
        this.f23042e = (o9.f) o9.s.m(fVar, "ClientSettings must not be null");
        this.f23041d = fVar.h();
        this.f23040c = abstractC0423a;
    }

    public static /* bridge */ /* synthetic */ void t2(f1 f1Var, rb.l lVar) {
        k9.b bVarA3 = lVar.A3();
        if (bVarA3.F3()) {
            o9.t0 t0Var = (o9.t0) o9.s.l(lVar.B3());
            k9.b bVarA4 = t0Var.A3();
            if (!bVarA4.F3()) {
                String strValueOf = String.valueOf(bVarA4);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                f1Var.f23044g.a(bVarA4);
                f1Var.f23043f.disconnect();
                return;
            }
            f1Var.f23044g.b(t0Var.B3(), f1Var.f23041d);
        } else {
            f1Var.f23044g.a(bVarA3);
        }
        f1Var.f23043f.disconnect();
    }

    @Override // rb.f
    public final void o0(rb.l lVar) {
        this.b.post(new d1(this, lVar));
    }

    @Override // m9.e
    public final void onConnected(Bundle bundle) {
        this.f23043f.a(this);
    }

    @Override // m9.n
    public final void onConnectionFailed(@NonNull k9.b bVar) {
        this.f23044g.a(bVar);
    }

    @Override // m9.e
    public final void onConnectionSuspended(int i10) {
        this.f23044g.d(i10);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [l9.a$f, qb.f] */
    public final void u2(e1 e1Var) {
        qb.f fVar = this.f23043f;
        if (fVar != null) {
            fVar.disconnect();
        }
        this.f23042e.m(Integer.valueOf(System.identityHashCode(this)));
        l9.a.AbstractC0423a abstractC0423a = this.f23040c;
        Context context = this.f23039a;
        Handler handler = this.b;
        o9.f fVar2 = this.f23042e;
        this.f23043f = abstractC0423a.a(context, handler.getLooper(), fVar2, fVar2.j(), this, this);
        this.f23044g = e1Var;
        Set set = this.f23041d;
        if (set == null || set.isEmpty()) {
            this.b.post(new c1(this));
        } else {
            this.f23043f.b();
        }
    }

    public final void v2() {
        qb.f fVar = this.f23043f;
        if (fVar != null) {
            fVar.disconnect();
        }
    }
}
