package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class q9 extends z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ va f27773e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(va vaVar, q8 q8Var) {
        super(q8Var);
        Objects.requireNonNull(vaVar);
        this.f27773e = vaVar;
    }

    @Override // ob.z
    public final void a() {
        va vaVar = this.f27773e;
        if (vaVar.f27674a.n()) {
            vaVar.c0().b(2000L);
        }
    }
}
