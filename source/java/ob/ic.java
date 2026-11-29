package ob;

import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ic implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27508a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hf f27509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.x1 f27510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yc f27511e;

    public ic(yc ycVar, String str, String str2, hf hfVar, com.google.android.gms.internal.measurement.x1 x1Var) {
        this.f27508a = str;
        this.b = str2;
        this.f27509c = hfVar;
        this.f27510d = x1Var;
        Objects.requireNonNull(ycVar);
        this.f27511e = ycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.x1 x1Var;
        ff ffVarC;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                yc ycVar = this.f27511e;
                i5 i5VarN = ycVar.N();
                if (i5VarN == null) {
                    l7 l7Var = ycVar.f27674a;
                    l7Var.a().o().c("Failed to get conditional properties; not connected to service", this.f27508a, this.b);
                    ffVarC = l7Var.C();
                    x1Var = this.f27510d;
                } else {
                    hf hfVar = this.f27509c;
                    o9.s.l(hfVar);
                    arrayList = ff.h0(i5VarN.l1(this.f27508a, this.b, hfVar));
                    ycVar.J();
                    yc ycVar2 = this.f27511e;
                    x1Var = this.f27510d;
                    ffVarC = ycVar2.f27674a.C();
                }
            } catch (RemoteException e10) {
                this.f27511e.f27674a.a().o().d("Failed to get conditional properties; remote exception", this.f27508a, this.b, e10);
            }
            ffVarC.g0(x1Var, arrayList);
        } catch (Throwable th2) {
            yc ycVar3 = this.f27511e;
            ycVar3.f27674a.C().g0(this.f27510d, arrayList);
            throw th2;
        }
    }
}
