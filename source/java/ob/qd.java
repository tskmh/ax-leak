package ob;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class qd extends g5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f27777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pd f27779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final od f27780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ld f27781g;

    public qd(l7 l7Var) {
        super(l7Var);
        this.f27778d = true;
        this.f27779e = new pd(this);
        this.f27780f = new od(this);
        this.f27781g = new ld(this);
    }

    @Override // ob.g5
    public final boolean m() {
        return false;
    }

    public final void o(boolean z10) {
        h();
        this.f27778d = z10;
    }

    public final boolean p() {
        h();
        return this.f27778d;
    }

    public final /* synthetic */ void r(long j10) {
        h();
        q();
        l7 l7Var = this.f27674a;
        l7Var.a().w().b("Activity resumed, time", Long.valueOf(j10));
        if (l7Var.w().H(null, e5.V0)) {
            if (l7Var.w().N() || this.f27778d) {
                this.f27780f.a(j10);
            }
        } else if (l7Var.w().N() || l7Var.x().f27733t.a()) {
            this.f27780f.a(j10);
        }
        this.f27781g.a();
        pd pdVar = this.f27779e;
        qd qdVar = pdVar.f27752a;
        qdVar.h();
        if (qdVar.f27674a.g()) {
            pdVar.b(qdVar.f27674a.e().a(), false);
        }
    }

    public final /* synthetic */ void s(long j10) {
        h();
        q();
        l7 l7Var = this.f27674a;
        l7Var.a().w().b("Activity paused, time", Long.valueOf(j10));
        this.f27781g.b(j10);
        if (l7Var.w().N()) {
            this.f27780f.b(j10);
        }
    }

    public final /* synthetic */ Handler t() {
        return this.f27777c;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void q() {
        h();
        if (this.f27777c == null) {
            this.f27777c = new com.google.android.gms.internal.measurement.q1(Looper.getMainLooper());
        }
    }
}
