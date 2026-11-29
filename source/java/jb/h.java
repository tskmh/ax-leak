package jb;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class h extends e {
    public final /* synthetic */ tb.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f20290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f20291d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, tb.k kVar, tb.k kVar2, e eVar) {
        super(kVar);
        this.b = kVar2;
        this.f20290c = eVar;
        Objects.requireNonNull(oVar);
        this.f20291d = oVar;
    }

    @Override // jb.e
    public final void b() {
        o oVar = this.f20291d;
        synchronized (oVar.f20299f) {
            try {
                o.o(oVar, this.b);
                if (oVar.f20304k.getAndIncrement() > 0) {
                    oVar.b.c("Already connected to the service.", new Object[0]);
                }
                o.q(oVar, this.f20290c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
