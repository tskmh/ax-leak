package z;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38660a = new Object();
    public final a0.c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38661c;

    public t3(a0.c0 c0Var, int i10) {
        this.b = c0Var;
        this.f38661c = i10;
    }

    public int a() {
        int i10;
        synchronized (this.f38660a) {
            i10 = this.f38661c;
        }
        return i10;
    }

    public void b(int i10) {
        synchronized (this.f38660a) {
            this.f38661c = i10;
        }
    }
}
