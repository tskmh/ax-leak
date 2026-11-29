package ep;

import android.content.Context;
import com.withpersona.sdk2.inquiry.governmentid.network.AutoClassifyWorker;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import vo.d2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<Context> f13978a;
    public final wt.i<l6.s> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<dp.f.a> f13979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt.i<vo.j> f13980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wt.i<fp.v0> f13981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final wt.i<fp.j1> f13982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final wt.i<fp.m0> f13983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wt.i<AutoClassifyWorker.b> f13984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final wt.i<fp.i> f13985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final wt.i<yn.a> f13986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final wt.i<ir.b> f13987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final wt.i<dr.c> f13988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final wt.i<TrackingEventsLogger> f13989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final wt.i<gr.b> f13990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final wt.i<av.p0> f13991o;

    public g1(wt.i<Context> iVar, wt.i<l6.s> iVar2, wt.i<dp.f.a> iVar3, wt.i<vo.j> iVar4, wt.i<fp.v0> iVar5, wt.i<fp.j1> iVar6, wt.i<fp.m0> iVar7, wt.i<AutoClassifyWorker.b> iVar8, wt.i<fp.i> iVar9, wt.i<yn.a> iVar10, wt.i<ir.b> iVar11, wt.i<dr.c> iVar12, wt.i<TrackingEventsLogger> iVar13, wt.i<gr.b> iVar14, wt.i<av.p0> iVar15) {
        this.f13978a = iVar;
        this.b = iVar2;
        this.f13979c = iVar3;
        this.f13980d = iVar4;
        this.f13981e = iVar5;
        this.f13982f = iVar6;
        this.f13983g = iVar7;
        this.f13984h = iVar8;
        this.f13985i = iVar9;
        this.f13986j = iVar10;
        this.f13987k = iVar11;
        this.f13988l = iVar12;
        this.f13989m = iVar13;
        this.f13990n = iVar14;
        this.f13991o = iVar15;
    }

    public static g1 a(wt.i<Context> iVar, wt.i<l6.s> iVar2, wt.i<dp.f.a> iVar3, wt.i<vo.j> iVar4, wt.i<fp.v0> iVar5, wt.i<fp.j1> iVar6, wt.i<fp.m0> iVar7, wt.i<AutoClassifyWorker.b> iVar8, wt.i<fp.i> iVar9, wt.i<yn.a> iVar10, wt.i<ir.b> iVar11, wt.i<dr.c> iVar12, wt.i<TrackingEventsLogger> iVar13, wt.i<gr.b> iVar14, wt.i<av.p0> iVar15) {
        return new g1(iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, iVar10, iVar11, iVar12, iVar13, iVar14, iVar15);
    }

    public static f1 c(d2.a aVar, androidx.p000lifecycle.l0 l0Var, Context context, l6.s sVar, dp.f.a aVar2, vo.j jVar, fp.v0 v0Var, fp.j1 j1Var, fp.m0 m0Var, AutoClassifyWorker.b bVar, fp.i iVar, yn.a aVar3, ir.b bVar2, dr.c cVar, TrackingEventsLogger trackingEventsLogger, gr.b bVar3, av.p0 p0Var) {
        return new f1(aVar, l0Var, context, sVar, aVar2, jVar, v0Var, j1Var, m0Var, bVar, iVar, aVar3, bVar2, cVar, trackingEventsLogger, bVar3, p0Var);
    }

    public f1 b(d2.a aVar, androidx.p000lifecycle.l0 l0Var) {
        return c(aVar, l0Var, this.f13978a.get(), this.b.get(), this.f13979c.get(), this.f13980d.get(), this.f13981e.get(), this.f13982f.get(), this.f13983g.get(), this.f13984h.get(), this.f13985i.get(), this.f13986j.get(), this.f13987k.get(), this.f13988l.get(), this.f13989m.get(), this.f13990n.get(), this.f13991o.get());
    }
}
