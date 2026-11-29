package ge;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class y0 extends u0 {
    public final /* synthetic */ f b;

    public y0(f fVar) {
        this.b = fVar;
    }

    @Override // ge.u0
    public final void b() {
        synchronized (this.b.f17737f) {
            try {
                if (this.b.f17743l.get() > 0 && this.b.f17743l.decrementAndGet() > 0) {
                    this.b.b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                f fVar = this.b;
                if (fVar.f17745n != null) {
                    fVar.b.c("Unbind from service.", new Object[0]);
                    f fVar2 = this.b;
                    fVar2.f17733a.unbindService(fVar2.f17744m);
                    this.b.f17738g = false;
                    this.b.f17745n = null;
                    this.b.f17744m = null;
                }
                this.b.x();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
