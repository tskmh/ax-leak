package mw;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f24843a = new i();
    public final c b;

    public a(c cVar) {
        this.b = cVar;
    }

    public void a(n nVar, Object obj) {
        this.f24843a.a(h.a(nVar, obj));
        this.b.e().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVarB = this.f24843a.b();
        if (hVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.b.g(hVarB);
    }
}
