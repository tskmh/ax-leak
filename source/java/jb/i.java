package jb;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class i extends e {
    public final /* synthetic */ o b;

    public i(o oVar) {
        Objects.requireNonNull(oVar);
        this.b = oVar;
    }

    @Override // jb.e
    public final void b() {
        o oVar = this.b;
        synchronized (oVar.f20299f) {
            try {
                if (oVar.f20304k.get() > 0 && oVar.f20304k.decrementAndGet() > 0) {
                    oVar.b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (oVar.f20306m != null) {
                    oVar.b.c("Unbind from service.", new Object[0]);
                    oVar.f20295a.unbindService(oVar.f20305l);
                    oVar.f20300g = false;
                    oVar.f20306m = null;
                    oVar.f20305l = null;
                }
                oVar.w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
