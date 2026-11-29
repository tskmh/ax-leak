package ce;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class y0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f5021a;
    public final /* synthetic */ Intent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f5022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f5023d;

    public y0(a1 a1Var, e eVar, Intent intent, Context context) {
        this.f5023d = a1Var;
        this.f5021a = eVar;
        this.b = intent;
        this.f5022c = context;
    }

    @Override // ce.i0
    public final void a(int i10) {
        a1 a1Var = this.f5023d;
        a1Var.f4957g.post(new z0(a1Var, this.f5021a, 6, i10));
    }

    @Override // ce.i0
    public final void zza() {
        a1 a1Var = this.f5023d;
        a1Var.f4957g.post(new z0(a1Var, this.f5021a, 5, 0));
    }

    @Override // ce.i0
    public final void zzc() {
        if (this.b.getBooleanExtra("triggered_from_app_after_verification", false)) {
            this.f5023d.f12261a.b("Splits copied and verified more than once.", new Object[0]);
        } else {
            this.b.putExtra("triggered_from_app_after_verification", true);
            this.f5022c.sendBroadcast(this.b);
        }
    }
}
