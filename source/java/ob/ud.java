package ob;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ud {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v9.e f27889a;
    public long b;

    public ud(v9.e eVar) {
        o9.s.l(eVar);
        this.f27889a = eVar;
    }

    public final void a() {
        this.b = this.f27889a.b();
    }

    public final void b() {
        this.b = 0L;
    }

    public final boolean c(long j10) {
        return this.b == 0 || this.f27889a.b() - this.b >= 3600000;
    }
}
