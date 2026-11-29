package mq;

import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class r implements wt.d<p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<sn.t> f24093a;
    public final wt.i<sn.b1> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<un.i0> f24094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt.i<TrackingEventsLogger> f24095d;

    public r(wt.i<sn.t> iVar, wt.i<sn.b1> iVar2, wt.i<un.i0> iVar3, wt.i<TrackingEventsLogger> iVar4) {
        this.f24093a = iVar;
        this.b = iVar2;
        this.f24094c = iVar3;
        this.f24095d = iVar4;
    }

    public static r a(wt.i<sn.t> iVar, wt.i<sn.b1> iVar2, wt.i<un.i0> iVar3, wt.i<TrackingEventsLogger> iVar4) {
        return new r(iVar, iVar2, iVar3, iVar4);
    }

    public static p c(sn.t tVar, tt.a<sn.b1> aVar, un.i0 i0Var, TrackingEventsLogger trackingEventsLogger) {
        return new p(tVar, aVar, i0Var, trackingEventsLogger);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c(this.f24093a.get(), wt.c.b(this.b), this.f24094c.get(), this.f24095d.get());
    }
}
