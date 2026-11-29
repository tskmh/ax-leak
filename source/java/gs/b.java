package gs;

import wt.i;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class b implements wt.d<a.C0334a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<c> f17954a;

    public b(i<c> iVar) {
        this.f17954a = iVar;
    }

    public static b a(i<c> iVar) {
        return new b(iVar);
    }

    public static a.C0334a c(c cVar) {
        return new a.C0334a(cVar);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a.C0334a get() {
        return c(this.f17954a.get());
    }
}
