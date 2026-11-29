package vo;

import android.content.Context;
import com.withpersona.sdk2.inquiry.governmentid.network.AutoClassifyWorker;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class c3 implements wt.d<d2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<Context> f34537a;
    public final wt.i<l6.s> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<dp.f.a> f34538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt.i<j> f34539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wt.i<ip.j> f34540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final wt.i<ip.v> f34541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final wt.i<yo.t0> f34542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wt.i<AutoClassifyWorker.b> f34543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final wt.i<wo.o> f34544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final wt.i<yn.a> f34545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final wt.i<ir.b> f34546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final wt.i<dr.c> f34547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final wt.i<TrackingEventsLogger> f34548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final wt.i<gr.b> f34549n;

    public c3(wt.i<Context> iVar, wt.i<l6.s> iVar2, wt.i<dp.f.a> iVar3, wt.i<j> iVar4, wt.i<ip.j> iVar5, wt.i<ip.v> iVar6, wt.i<yo.t0> iVar7, wt.i<AutoClassifyWorker.b> iVar8, wt.i<wo.o> iVar9, wt.i<yn.a> iVar10, wt.i<ir.b> iVar11, wt.i<dr.c> iVar12, wt.i<TrackingEventsLogger> iVar13, wt.i<gr.b> iVar14) {
        this.f34537a = iVar;
        this.b = iVar2;
        this.f34538c = iVar3;
        this.f34539d = iVar4;
        this.f34540e = iVar5;
        this.f34541f = iVar6;
        this.f34542g = iVar7;
        this.f34543h = iVar8;
        this.f34544i = iVar9;
        this.f34545j = iVar10;
        this.f34546k = iVar11;
        this.f34547l = iVar12;
        this.f34548m = iVar13;
        this.f34549n = iVar14;
    }

    public static c3 a(wt.i<Context> iVar, wt.i<l6.s> iVar2, wt.i<dp.f.a> iVar3, wt.i<j> iVar4, wt.i<ip.j> iVar5, wt.i<ip.v> iVar6, wt.i<yo.t0> iVar7, wt.i<AutoClassifyWorker.b> iVar8, wt.i<wo.o> iVar9, wt.i<yn.a> iVar10, wt.i<ir.b> iVar11, wt.i<dr.c> iVar12, wt.i<TrackingEventsLogger> iVar13, wt.i<gr.b> iVar14) {
        return new c3(iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, iVar10, iVar11, iVar12, iVar13, iVar14);
    }

    public static d2 c(Context context, l6.s sVar, dp.f.a aVar, j jVar, ip.j jVar2, ip.v vVar, yo.t0 t0Var, AutoClassifyWorker.b bVar, wo.o oVar, yn.a aVar2, ir.b bVar2, dr.c cVar, TrackingEventsLogger trackingEventsLogger, gr.b bVar3) {
        return new d2(context, sVar, aVar, jVar, jVar2, vVar, t0Var, bVar, oVar, aVar2, bVar2, cVar, trackingEventsLogger, bVar3);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d2 get() {
        return c(this.f34537a.get(), this.b.get(), this.f34538c.get(), this.f34539d.get(), this.f34540e.get(), this.f34541f.get(), this.f34542g.get(), this.f34543h.get(), this.f34544i.get(), this.f34545j.get(), this.f34546k.get(), this.f34547l.get(), this.f34548m.get(), this.f34549n.get());
    }
}
