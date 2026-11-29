package ob;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class zb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gb f28073a;
    public final /* synthetic */ yc b;

    public zb(yc ycVar, gb gbVar) {
        this.f28073a = gbVar;
        Objects.requireNonNull(ycVar);
        this.b = ycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc ycVar = this.b;
        i5 i5VarN = ycVar.N();
        if (i5VarN == null) {
            ycVar.f27674a.a().o().a("Failed to send current screen to service");
            return;
        }
        try {
            gb gbVar = this.f28073a;
            if (gbVar == null) {
                i5VarN.d1(0L, null, null, ycVar.f27674a.d().getPackageName());
            } else {
                i5VarN.d1(gbVar.f27388c, gbVar.f27387a, gbVar.b, ycVar.f27674a.d().getPackageName());
            }
            ycVar.J();
        } catch (RemoteException e10) {
            this.b.f27674a.a().o().b("Failed to send current screen to the service", e10);
        }
    }
}
