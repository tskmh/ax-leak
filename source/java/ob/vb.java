package ob;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class vb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hf f27928a;
    public final /* synthetic */ com.google.android.gms.internal.measurement.x1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ yc f27929c;

    public vb(yc ycVar, hf hfVar, com.google.android.gms.internal.measurement.x1 x1Var) {
        this.f27928a = hfVar;
        this.b = x1Var;
        Objects.requireNonNull(ycVar);
        this.f27929c = ycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.x1 x1Var;
        ff ffVarC;
        String strY0 = null;
        try {
            try {
                yc ycVar = this.f27929c;
                l7 l7Var = ycVar.f27674a;
                if (l7Var.x().w().o(u8.ANALYTICS_STORAGE)) {
                    i5 i5VarN = ycVar.N();
                    if (i5VarN != null) {
                        hf hfVar = this.f27928a;
                        o9.s.l(hfVar);
                        strY0 = i5VarN.Y0(hfVar);
                        if (strY0 != null) {
                            ycVar.f27674a.B().E(strY0);
                            l7Var.x().f27721h.b(strY0);
                        }
                        ycVar.J();
                        yc ycVar2 = this.f27929c;
                        x1Var = this.b;
                        ffVarC = ycVar2.f27674a.C();
                        ffVarC.a0(x1Var, strY0);
                    }
                    l7Var.a().o().a("Failed to get app instance id");
                } else {
                    l7Var.a().t().a("Analytics storage consent denied; will not get app instance id");
                    ycVar.f27674a.B().E(null);
                    l7Var.x().f27721h.b(null);
                }
                ffVarC = l7Var.C();
                x1Var = this.b;
            } catch (RemoteException e10) {
                this.f27929c.f27674a.a().o().b("Failed to get app instance id", e10);
            }
            ffVarC.a0(x1Var, strY0);
        } catch (Throwable th2) {
            yc ycVar3 = this.f27929c;
            ycVar3.f27674a.C().a0(this.b, null);
            throw th2;
        }
    }
}
