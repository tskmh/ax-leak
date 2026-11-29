package re;

import cf.j0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0.b f30732a;

    public q(j0.b bVar) {
        this.f30732a = bVar;
    }

    public static q b(p pVar) {
        return new q(pVar.n().a());
    }

    public synchronized p a() {
        return p.i(this.f30732a.build());
    }
}
