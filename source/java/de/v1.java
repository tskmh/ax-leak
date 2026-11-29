package de;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class v1 extends r1 {
    public final /* synthetic */ g b;

    public v1(g gVar) {
        this.b = gVar;
    }

    @Override // de.r1
    public final void c() {
        synchronized (this.b.f12235f) {
            try {
                if (this.b.f12240k.get() > 0 && this.b.f12240k.decrementAndGet() > 0) {
                    this.b.b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                g gVar = this.b;
                if (gVar.f12242m != null) {
                    gVar.b.d("Unbind from service.", new Object[0]);
                    g gVar2 = this.b;
                    gVar2.f12231a.unbindService(gVar2.f12241l);
                    this.b.f12236g = false;
                    this.b.f12242m = null;
                    this.b.f12241l = null;
                }
                this.b.w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
