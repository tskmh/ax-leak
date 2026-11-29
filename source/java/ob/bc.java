package ob;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class bc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f27155a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.x1 f27156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yc f27157d;

    public bc(yc ycVar, i0 i0Var, String str, com.google.android.gms.internal.measurement.x1 x1Var) {
        this.f27155a = i0Var;
        this.b = str;
        this.f27156c = x1Var;
        Objects.requireNonNull(ycVar);
        this.f27157d = ycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.x1 x1Var;
        ff ffVarC;
        byte[] bArrV1 = null;
        try {
            try {
                yc ycVar = this.f27157d;
                i5 i5VarN = ycVar.N();
                if (i5VarN == null) {
                    l7 l7Var = ycVar.f27674a;
                    l7Var.a().o().a("Discarding data. Failed to send event to service to bundle");
                    ffVarC = l7Var.C();
                    x1Var = this.f27156c;
                } else {
                    bArrV1 = i5VarN.V1(this.f27155a, this.b);
                    ycVar.J();
                    yc ycVar2 = this.f27157d;
                    x1Var = this.f27156c;
                    ffVarC = ycVar2.f27674a.C();
                }
            } catch (RemoteException e10) {
                this.f27157d.f27674a.a().o().b("Failed to send event to the service to bundle", e10);
            }
            ffVarC.d0(x1Var, bArrV1);
        } catch (Throwable th2) {
            yc ycVar3 = this.f27157d;
            ycVar3.f27674a.C().d0(this.f27156c, null);
            throw th2;
        }
    }
}
