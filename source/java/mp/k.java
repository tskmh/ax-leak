package mp;

import android.content.Context;
import androidx.p000lifecycle.l0;
import av.p0;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import lp.v;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<Context> f23508a;
    public final wt.i<ir.b> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<lp.c.a> f23509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt.i<TrackingEventsLogger> f23510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wt.i<p0> f23511e;

    public k(wt.i<Context> iVar, wt.i<ir.b> iVar2, wt.i<lp.c.a> iVar3, wt.i<TrackingEventsLogger> iVar4, wt.i<p0> iVar5) {
        this.f23508a = iVar;
        this.b = iVar2;
        this.f23509c = iVar3;
        this.f23510d = iVar4;
        this.f23511e = iVar5;
    }

    public static k a(wt.i<Context> iVar, wt.i<ir.b> iVar2, wt.i<lp.c.a> iVar3, wt.i<TrackingEventsLogger> iVar4, wt.i<p0> iVar5) {
        return new k(iVar, iVar2, iVar3, iVar4, iVar5);
    }

    public static j c(v.Input input, l0 l0Var, Context context, ir.b bVar, lp.c.a aVar, TrackingEventsLogger trackingEventsLogger, p0 p0Var) {
        return new j(input, l0Var, context, bVar, aVar, trackingEventsLogger, p0Var);
    }

    public j b(v.Input input, l0 l0Var) {
        return c(input, l0Var, this.f23508a.get(), this.b.get(), this.f23509c.get(), this.f23510d.get(), this.f23511e.get());
    }
}
