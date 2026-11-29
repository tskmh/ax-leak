package com.withpersona.sdk2.inquiry.internal;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class g implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final np.k f10489a;

    public g(np.k kVar) {
        this.f10489a = kVar;
    }

    public static wt.i<f.a> a(np.k kVar) {
        return wt.e.a(new g(kVar));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.f.a
    public f create(String str) {
        return this.f10489a.b(str);
    }
}
