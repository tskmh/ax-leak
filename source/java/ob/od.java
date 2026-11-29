package ob;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class od {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f27691a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f27692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd f27693d;

    public od(qd qdVar) {
        Objects.requireNonNull(qdVar);
        this.f27693d = qdVar;
        this.f27692c = new md(this, qdVar.f27674a);
        long jB = qdVar.f27674a.e().b();
        this.f27691a = jB;
        this.b = jB;
    }

    public final void a(long j10) {
        this.f27693d.h();
        this.f27692c.d();
        this.f27691a = j10;
        this.b = j10;
    }

    public final void b(long j10) {
        this.f27692c.d();
    }

    public final void c() {
        this.f27692c.d();
        long jB = this.f27693d.f27674a.e().b();
        this.f27691a = jB;
        this.b = jB;
    }

    public final boolean d(boolean z10, boolean z11, long j10) {
        qd qdVar = this.f27693d;
        qdVar.h();
        qdVar.j();
        if (qdVar.f27674a.g()) {
            l7 l7Var = qdVar.f27674a;
            l7Var.x().f27730q.b(l7Var.e().a());
        }
        long j11 = j10 - this.f27691a;
        if (!z10 && j11 < 1000) {
            qdVar.f27674a.a().w().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j11));
            return false;
        }
        if (!z11) {
            j11 = j10 - this.b;
            this.b = j10;
        }
        l7 l7Var2 = qdVar.f27674a;
        l7Var2.a().w().b("Recording user engagement, ms", Long.valueOf(j11));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        boolean z12 = !l7Var2.w().N();
        l7 l7Var3 = qdVar.f27674a;
        ff.k0(l7Var3.I().q(z12), bundle, true);
        if (!z11) {
            l7Var3.B().t("auto", "_e", bundle);
        }
        this.f27691a = j10;
        z zVar = this.f27692c;
        zVar.d();
        zVar.b(((Long) e5.f27303r0.b(null)).longValue());
        return true;
    }
}
