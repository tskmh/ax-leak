package po;

import wt.i;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class b implements wt.d<a.C0565a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<c> f29280a;

    public b(i<c> iVar) {
        this.f29280a = iVar;
    }

    public static b a(i<c> iVar) {
        return new b(iVar);
    }

    public static a.C0565a c(c cVar) {
        return new a.C0565a(cVar);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a.C0565a get() {
        return c(this.f29280a.get());
    }
}
