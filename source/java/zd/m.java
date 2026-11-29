package zd;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class m extends j {
    public final /* synthetic */ tb.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f39259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f39260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar, tb.k kVar, tb.k kVar2, j jVar) {
        super(kVar);
        this.b = kVar2;
        this.f39259c = jVar;
        this.f39260d = tVar;
    }

    @Override // zd.j
    public final void a() {
        synchronized (this.f39260d.f39268f) {
            try {
                t.n(this.f39260d, this.b);
                if (this.f39260d.f39273k.getAndIncrement() > 0) {
                    this.f39260d.b.c("Already connected to the service.", new Object[0]);
                }
                t.p(this.f39260d, this.f39259c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
