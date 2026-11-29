package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class y7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hf f28027a;
    public final /* synthetic */ n8 b;

    public y7(n8 n8Var, hf hfVar) {
        this.f28027a = hfVar;
        Objects.requireNonNull(n8Var);
        this.b = n8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n8 n8Var = this.b;
        n8Var.z2().E();
        ve veVarZ2 = n8Var.z2();
        veVarZ2.b().h();
        veVarZ2.O0();
        hf hfVar = this.f28027a;
        o9.s.f(hfVar.f27457f);
        veVarZ2.P0(hfVar);
        veVarZ2.Q0(hfVar);
    }
}
