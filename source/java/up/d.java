package up;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class d implements wt.d<com.withpersona.sdk2.inquiry.internal.network.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<Context> f33835a;
    public final wt.i<w> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<y> f33836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt.i<rp.i> f33837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wt.i<kq.c> f33838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final wt.i<mo.a> f33839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final wt.i<sp.a> f33840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wt.i<Boolean> f33841h;

    public d(wt.i<Context> iVar, wt.i<w> iVar2, wt.i<y> iVar3, wt.i<rp.i> iVar4, wt.i<kq.c> iVar5, wt.i<mo.a> iVar6, wt.i<sp.a> iVar7, wt.i<Boolean> iVar8) {
        this.f33835a = iVar;
        this.b = iVar2;
        this.f33836c = iVar3;
        this.f33837d = iVar4;
        this.f33838e = iVar5;
        this.f33839f = iVar6;
        this.f33840g = iVar7;
        this.f33841h = iVar8;
    }

    public static d a(wt.i<Context> iVar, wt.i<w> iVar2, wt.i<y> iVar3, wt.i<rp.i> iVar4, wt.i<kq.c> iVar5, wt.i<mo.a> iVar6, wt.i<sp.a> iVar7, wt.i<Boolean> iVar8) {
        return new d(iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8);
    }

    public static com.withpersona.sdk2.inquiry.internal.network.e c(Context context, w wVar, y yVar, rp.i iVar, kq.c cVar, mo.a aVar, sp.a aVar2, boolean z10) {
        return new com.withpersona.sdk2.inquiry.internal.network.e(context, wVar, yVar, iVar, cVar, aVar, aVar2, z10);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.withpersona.sdk2.inquiry.internal.network.e get() {
        return c(this.f33835a.get(), this.b.get(), this.f33836c.get(), this.f33837d.get(), this.f33838e.get(), this.f33839f.get(), this.f33840g.get(), this.f33841h.get().booleanValue());
    }
}
