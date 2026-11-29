package zd;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class n extends j {
    public final /* synthetic */ t b;

    public n(t tVar) {
        this.b = tVar;
    }

    @Override // zd.j
    public final void a() {
        synchronized (this.b.f39268f) {
            try {
                if (this.b.f39273k.get() > 0 && this.b.f39273k.decrementAndGet() > 0) {
                    this.b.b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                t tVar = this.b;
                if (tVar.f39275m != null) {
                    tVar.b.c("Unbind from service.", new Object[0]);
                    t tVar2 = this.b;
                    tVar2.f39264a.unbindService(tVar2.f39274l);
                    this.b.f39269g = false;
                    this.b.f39275m = null;
                    this.b.f39274l = null;
                }
                this.b.w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
