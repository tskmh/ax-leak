package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class je implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ we f27533a;
    public final /* synthetic */ ve b;

    public je(ve veVar, we weVar) {
        this.f27533a = weVar;
        Objects.requireNonNull(veVar);
        this.b = veVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ve veVar = this.b;
        veVar.u0(this.f27533a);
        veVar.A0();
    }
}
