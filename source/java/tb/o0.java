package tb;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class o0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f32338a;
    public final /* synthetic */ Callable b;

    public o0(n0 n0Var, Callable callable) {
        this.f32338a = n0Var;
        this.b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f32338a.q(this.b.call());
        } catch (Exception e10) {
            this.f32338a.p(e10);
        } catch (Throwable th2) {
            this.f32338a.p(new RuntimeException(th2));
        }
    }
}
