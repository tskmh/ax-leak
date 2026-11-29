package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f27796a;
    public final /* synthetic */ n8 b;

    public r7(n8 n8Var, i iVar) {
        this.f27796a = iVar;
        Objects.requireNonNull(n8Var);
        this.b = n8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n8 n8Var = this.b;
        n8Var.z2().E();
        i iVar = this.f27796a;
        if (iVar.f27480h.zza() == null) {
            n8Var.z2().l0(iVar);
        } else {
            n8Var.z2().j0(iVar);
        }
    }
}
