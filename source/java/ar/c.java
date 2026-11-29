package ar;

import wt.h;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class c implements wt.d<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3326a;

    public c(b bVar) {
        this.f3326a = bVar;
    }

    public static c a(b bVar) {
        return new c(bVar);
    }

    public static a b(b bVar) {
        return (a) h.e(bVar.getDataCollector());
    }

    @Override // yt.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a get() {
        return b(this.f3326a);
    }
}
