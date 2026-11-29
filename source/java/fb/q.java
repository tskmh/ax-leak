package fb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class q implements q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile k f15856f = new k(p.f15826a);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15858c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f15860e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f15859d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15857a = "com.google.android.gms.fido";

    public q(String str, String str2, Object obj, l lVar, boolean z10) {
        this.b = str2;
        this.f15858c = obj;
        this.f15860e = lVar;
    }

    @Override // fb.q0
    public final Object zza() {
        f.a();
        synchronized (this) {
            f.b();
            n nVar = o.f15813a;
            throw null;
        }
    }
}
