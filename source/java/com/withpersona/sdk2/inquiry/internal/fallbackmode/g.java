package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import android.content.Context;
import hn.w;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<w> f10482a;
    public final wt.i<Context> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<i.a> f10483c;

    public g(wt.i<w> iVar, wt.i<Context> iVar2, wt.i<i.a> iVar3) {
        this.f10482a = iVar;
        this.b = iVar2;
        this.f10483c = iVar3;
    }

    public static g a(wt.i<w> iVar, wt.i<Context> iVar2, wt.i<i.a> iVar3) {
        return new g(iVar, iVar2, iVar3);
    }

    public static f c(w wVar, Context context, i.a aVar, int i10) {
        return new f(wVar, context, aVar, i10);
    }

    public f b(int i10) {
        return c(this.f10482a.get(), this.b.get(), this.f10483c.get(), i10);
    }
}
