package m9;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23045a;
    public final /* synthetic */ j0 b;

    public g0(j0 j0Var, int i10) {
        this.b = j0Var;
        this.f23045a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.i(this.f23045a);
    }
}
