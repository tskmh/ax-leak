package ob;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class xb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hf f28004a;
    public final /* synthetic */ yc b;

    public xb(yc ycVar, hf hfVar) {
        this.f28004a = hfVar;
        Objects.requireNonNull(ycVar);
        this.b = ycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc ycVar = this.b;
        i5 i5VarN = ycVar.N();
        if (i5VarN == null) {
            ycVar.f27674a.a().r().a("Failed to send app backgrounded");
            return;
        }
        try {
            hf hfVar = this.f28004a;
            o9.s.l(hfVar);
            i5VarN.q(hfVar);
            ycVar.J();
        } catch (RemoteException e10) {
            this.b.f27674a.a().o().b("Failed to send app backgrounded to the service", e10);
        }
    }
}
