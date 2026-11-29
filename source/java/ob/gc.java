package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class gc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hf f27392a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f27393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yc f27394d;

    public gc(yc ycVar, boolean z10, hf hfVar, boolean z11, i iVar, i iVar2) {
        this.f27392a = hfVar;
        this.b = z11;
        this.f27393c = iVar;
        Objects.requireNonNull(ycVar);
        this.f27394d = ycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc ycVar = this.f27394d;
        i5 i5VarN = ycVar.N();
        if (i5VarN == null) {
            ycVar.f27674a.a().o().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        hf hfVar = this.f27392a;
        o9.s.l(hfVar);
        ycVar.b0(i5VarN, this.b ? null : this.f27393c, hfVar);
        ycVar.J();
    }
}
