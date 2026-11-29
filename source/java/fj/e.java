package fj;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.p000lifecycle.InterfaceC0798r;
import bh.b1;
import bh.l0;
import bh.m0;
import bh.n0;
import bh.p0;
import bh.s0;
import bh.u0;
import bh.y0;
import com.github.luben.zstd.BuildConfig;
import di.j;
import f4.k0;
import f4.v;
import ok.q;
import ok.t;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class e extends fj.a {
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public lk.c f16165c;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.f();
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16167a;

        static {
            int[] iArr = new int[cm.a.values().length];
            f16167a = iArr;
            try {
                iArr[cm.a.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16167a[cm.a.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16167a[cm.a.CLASSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e(y0 y0Var, String str) {
        super(y0Var.p());
        this.b = str;
        this.f16165c = new lk.f();
    }

    public final int c(cm.a aVar) {
        return b.f16167a[aVar.ordinal()] != 1 ? s0.f4306c : s0.b;
    }

    public final int d(cm.a aVar) {
        return m0.f4129y;
    }

    public MenuItem e(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(p0.b, menu);
        MenuItem menuItemFindItem = menu.findItem(n0.b);
        View actionView = menuItemFindItem.getActionView();
        actionView.setOnClickListener(new a());
        ((ImageView) actionView.findViewById(n0.H)).setImageResource(d(this.f16165c.getTheme()));
        return menuItemFindItem;
    }

    public void f() {
        g(null);
    }

    public void g(InterfaceC0798r interfaceC0798r) {
        String strF0;
        int iB;
        if (a()) {
            v vVar = this.f16154a;
            if (vVar == null || vVar.isFinishing() || this.f16154a.l1().U0()) {
                dj.g.b().q("robux_menuoption_attempt_after_state_save");
                return;
            }
            if (t.k() && bi.h.a().i()) {
                iB = this.f16154a.getResources().getDimensionPixelSize(l0.f4103f);
                strF0 = BuildConfig.FLAVOR;
            } else if (bi.h.a().I0()) {
                strF0 = h.a();
                iB = b();
            } else {
                strF0 = b1.F0();
                iB = b();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("showRobux", true);
            if (bi.h.a().I0()) {
                bundle.putBoolean("hideNativeHeader", true);
            }
            if (this.f16154a.findViewById(n0.f4150j) == null) {
                dj.g.b().q("robux_menuoption_no_container_for_purchase");
            }
            k0 k0VarL1 = this.f16154a.l1();
            if (this.f16154a.findViewById(n0.f4150j) != null) {
                j jVar = new j();
                jVar.O1(bundle);
                jVar.T2(strF0);
                if (interfaceC0798r != null) {
                    jVar.a().a(interfaceC0798r);
                }
                if (k0VarL1.U0()) {
                    dj.g.b().q("robux_menuoption_committed_after_state_save");
                    q.e("RobuxMenuOption", "State has already been saved. Attempting to show premium fragment, allowing state loss.");
                }
                k0VarL1.r().f("robuxPurchase").b(n0.f4150j, jVar, "dialog").h();
            } else {
                bundle.putInt("dialogHeight", iB);
                di.g gVar = new di.g();
                gVar.O1(bundle);
                gVar.q3(strF0);
                gVar.r2(1, c(this.f16165c.getTheme()));
                if (interfaceC0798r != null) {
                    gVar.a().a(interfaceC0798r);
                }
                if (k0VarL1.U0()) {
                    dj.g.b().q("robux_menuoption_not_shown_after_state_save");
                    q.e("RobuxMenuOption", "State has already been saved. Do not show premium dialog fragment.");
                } else {
                    gVar.t2(k0VarL1, "dialog");
                }
            }
            u0.e("nativeMain", "robux", this.b);
        }
    }
}
