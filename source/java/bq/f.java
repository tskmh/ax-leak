package bq;

import wt.i;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<b> f4555a;

    public f(i<b> iVar) {
        this.f4555a = iVar;
    }

    public static f a(i<b> iVar) {
        return new f(iVar);
    }

    public static e c(b bVar, String str) {
        return new e(bVar, str);
    }

    public e b(String str) {
        return c(this.f4555a.get(), str);
    }
}
