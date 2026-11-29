package fj;

import android.os.Bundle;
import androidx.p000lifecycle.InterfaceC0798r;
import bh.b1;
import bh.n0;
import bh.u0;
import bh.y0;
import di.j;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b extends a {
    public String b;

    public b(y0 y0Var, String str) {
        super(y0Var.p());
        this.b = str;
    }

    public void c(InterfaceC0798r interfaceC0798r) {
        if (a()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("showPremium", true);
            if (this.f16154a.findViewById(n0.f4150j) == null) {
                dj.g.b().q("robux_buildsclub_no_container_for_purchase");
            }
            if (this.f16154a.findViewById(n0.f4150j) != null) {
                j jVar = new j();
                if (interfaceC0798r != null) {
                    jVar.a().a(interfaceC0798r);
                }
                jVar.O1(bundle);
                jVar.T2(b1.o());
                this.f16154a.l1().r().f("robuxPurchase").b(n0.f4150j, jVar, "dialog").g();
            } else {
                bundle.putInt("dialogHeight", b());
                di.g gVar = new di.g();
                if (interfaceC0798r != null) {
                    gVar.a().a(interfaceC0798r);
                }
                gVar.O1(bundle);
                gVar.q3(b1.o());
                gVar.r2(1, gVar.j2());
                gVar.t2(this.f16154a.l1(), "dialog");
            }
            u0.e("nativeMain", "buildersClub", this.b);
        }
    }
}
