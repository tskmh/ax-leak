package ob;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class f9 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ va f27356a;

    public f9(va vaVar) {
        Objects.requireNonNull(vaVar);
        this.f27356a = vaVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f27356a.f27674a.b().t(runnable);
    }
}
