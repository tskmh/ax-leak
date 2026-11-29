package l1;

import android.util.Range;
import android.util.Size;
import f1.c2;
import g0.k0;
import g0.r1;
import m1.p1;
import n0.a2;
import n0.a4;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class o implements x2.h<p1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21895a;
    public final a4 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f21896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f21897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a2.c f21898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k0 f21899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Range<Integer> f21900g;

    public o(String str, a4 a4Var, c2 c2Var, Size size, a2.c cVar, k0 k0Var, Range<Integer> range) {
        this.f21895a = str;
        this.b = a4Var;
        this.f21896c = c2Var;
        this.f21897d = size;
        this.f21898e = cVar;
        this.f21899f = k0Var;
        this.f21900g = range;
    }

    @Override // x2.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p1 get() {
        CaptureEncodeRates captureEncodeRatesC = m.c(this.f21896c, this.f21900g);
        r1.a("VidEncVdPrflRslvr", "Resolved VIDEO frame rates: Capture frame rate = " + captureEncodeRatesC.getCaptureRate() + "fps. Encode frame rate = " + captureEncodeRatesC.getEncodeRate() + "fps.");
        Range<Integer> rangeC = this.f21896c.c();
        r1.a("VidEncVdPrflRslvr", "Using resolved VIDEO bitrate from EncoderProfiles");
        int iF = m.f(this.f21898e.c(), this.f21899f.a(), this.f21898e.b(), captureEncodeRatesC.getEncodeRate(), this.f21898e.f(), this.f21897d.getWidth(), this.f21898e.l(), this.f21897d.getHeight(), this.f21898e.h(), rangeC);
        int iJ = this.f21898e.j();
        return p1.d().i(this.f21895a).h(this.b).k(this.f21897d).b(iF).c(captureEncodeRatesC.getCaptureRate()).f(captureEncodeRatesC.getEncodeRate()).j(iJ).e(m.b(this.f21895a, iJ)).a();
    }
}
