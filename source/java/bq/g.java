package bq;

import wt.i;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class g implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f4556a;

    public g(f fVar) {
        this.f4556a = fVar;
    }

    public static i<e.a> a(f fVar) {
        return wt.e.a(new g(fVar));
    }

    @Override // bq.e.a
    public e create(String str) {
        return this.f4556a.b(str);
    }
}
