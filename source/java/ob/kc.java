package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class kc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i5 f27553a;
    public final /* synthetic */ sc b;

    public kc(sc scVar, i5 i5Var) {
        this.f27553a = i5Var;
        Objects.requireNonNull(scVar);
        this.b = scVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sc scVar = this.b;
        synchronized (scVar) {
            try {
                scVar.d(false);
                yc ycVar = scVar.f27835c;
                if (!ycVar.W()) {
                    ycVar.f27674a.a().w().a("Connected to service");
                    ycVar.z(this.f27553a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
