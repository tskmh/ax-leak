package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import hn.w;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class e implements wt.d<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<FallbackModeService> f10477a;
    public final wt.i<w> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<i.a> f10478c;

    public e(wt.i<FallbackModeService> iVar, wt.i<w> iVar2, wt.i<i.a> iVar3) {
        this.f10477a = iVar;
        this.b = iVar2;
        this.f10478c = iVar3;
    }

    public static e a(wt.i<FallbackModeService> iVar, wt.i<w> iVar2, wt.i<i.a> iVar3) {
        return new e(iVar, iVar2, iVar3);
    }

    public static d c(FallbackModeService fallbackModeService, w wVar, i.a aVar) {
        return new d(fallbackModeService, wVar, aVar);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c(this.f10477a.get(), this.b.get(), this.f10478c.get());
    }
}
