package hs;

import android.content.Context;
import es.k4;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class f0 implements wt.d<e0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<Context> f18621a;
    public final wt.i<com.withpersona.sdk2.inquiry.ui.network.b.a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<gs.a.C0334a> f18622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt.i<nr.b.a> f18623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wt.i<k4.a> f18624e;

    public f0(wt.i<Context> iVar, wt.i<com.withpersona.sdk2.inquiry.ui.network.b.a> iVar2, wt.i<gs.a.C0334a> iVar3, wt.i<nr.b.a> iVar4, wt.i<k4.a> iVar5) {
        this.f18621a = iVar;
        this.b = iVar2;
        this.f18622c = iVar3;
        this.f18623d = iVar4;
        this.f18624e = iVar5;
    }

    public static f0 a(wt.i<Context> iVar, wt.i<com.withpersona.sdk2.inquiry.ui.network.b.a> iVar2, wt.i<gs.a.C0334a> iVar3, wt.i<nr.b.a> iVar4, wt.i<k4.a> iVar5) {
        return new f0(iVar, iVar2, iVar3, iVar4, iVar5);
    }

    public static e0 c(Context context, com.withpersona.sdk2.inquiry.ui.network.b.a aVar, gs.a.C0334a c0334a, nr.b.a aVar2, k4.a aVar3) {
        return new e0(context, aVar, c0334a, aVar2, aVar3);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c(this.f18621a.get(), this.b.get(), this.f18622c.get(), this.f18623d.get(), this.f18624e.get());
    }
}
