package ob;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class dc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hf f27231a;
    public final /* synthetic */ yc b;

    public dc(yc ycVar, hf hfVar) {
        this.f27231a = hfVar;
        Objects.requireNonNull(ycVar);
        this.b = ycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc ycVar = this.b;
        i5 i5VarN = ycVar.N();
        if (i5VarN == null) {
            ycVar.f27674a.a().o().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            hf hfVar = this.f27231a;
            o9.s.l(hfVar);
            i5VarN.H0(hfVar);
            ycVar.J();
        } catch (RemoteException e10) {
            this.b.f27674a.a().o().b("Failed to send measurementEnabled to the service", e10);
        }
    }
}
