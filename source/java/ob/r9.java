package ob;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f27797a;
    public final /* synthetic */ va b;

    public r9(va vaVar, long j10) {
        this.f27797a = j10;
        Objects.requireNonNull(vaVar);
        this.b = vaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        va vaVar = this.b;
        vaVar.h();
        vaVar.j();
        l7 l7Var = vaVar.f27674a;
        l7Var.a().v().a("Resetting analytics data (FE)");
        l7 l7Var2 = vaVar.f27674a;
        qd qdVarZ = l7Var2.z();
        qdVarZ.h();
        qdVarZ.f27780f.c();
        l7Var2.L().p();
        boolean z10 = !vaVar.f27674a.g();
        p6 p6VarX = l7Var.x();
        p6VarX.f27719f.b(this.f27797a);
        l7 l7Var3 = p6VarX.f27674a;
        if (!TextUtils.isEmpty(l7Var3.x().f27736w.a())) {
            p6VarX.f27736w.b(null);
        }
        p6VarX.f27730q.b(0L);
        p6VarX.f27731r.b(0L);
        if (!l7Var3.w().L()) {
            p6VarX.y(z10);
        }
        p6VarX.f27737x.b(null);
        p6VarX.f27738y.b(0L);
        p6VarX.f27739z.b(null);
        l7Var2.J().p();
        l7Var2.z().f27779e.a();
        vaVar.f27923s = z10;
        l7Var2.J().q(new AtomicReference());
    }
}
