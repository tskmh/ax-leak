package di;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bh.k0;
import bh.n0;
import bh.o0;
import bh.r0;
import bh.u0;
import bh.z1;
import com.roblox.client.components.RobloxToolbar;
import f4.v;
import mj.p;
import mj.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class j extends z1 {
    public boolean C0 = false;
    public boolean D0 = false;
    public boolean E0 = false;
    public TextView F0;
    public FrameLayout G0;
    public ImageView H0;
    public lk.d I0;
    public lk.d J0;
    public lk.d K0;
    public RobloxToolbar.c L0;

    public class a implements dj.h.d {
        public a() {
        }

        @Override // dj.h.d
        public void a(boolean z10, int i10) {
            j.this.o3();
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12495a;

        static {
            int[] iArr = new int[cm.a.values().length];
            f12495a = iArr;
            try {
                iArr[cm.a.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12495a[cm.a.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class c implements lk.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12496a;

        public c(Context context) {
            this.f12496a = context.getResources().getColor(k0.f4092k);
        }

        @Override // lk.d
        public int a(cm.a aVar) {
            if (b.f12495a[aVar.ordinal()] != 1) {
                return this.f12496a;
            }
            return -1;
        }
    }

    public static class d implements lk.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12497a;
        public final int b;

        public d(Context context) {
            this.f12497a = context.getResources().getColor(k0.f4091j);
            this.b = context.getResources().getColor(k0.f4089h);
        }

        @Override // lk.d
        public int a(cm.a aVar) {
            return b.f12495a[aVar.ordinal()] != 1 ? this.f12497a : this.b;
        }
    }

    public static class e implements lk.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12498a;
        public final int b;

        public e(Context context) {
            this.f12498a = context.getResources().getColor(k0.f4093l);
            this.b = context.getResources().getColor(k0.f4087f);
        }

        @Override // lk.d
        public int a(cm.a aVar) {
            return b.f12495a[aVar.ordinal()] != 1 ? this.f12498a : this.b;
        }
    }

    private void j3() {
        p().l1().a1();
    }

    private void m3() {
        dj.h.e().m(new a(), new mi.h());
    }

    private void n3(LayoutInflater layoutInflater) {
        FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(o0.F, this.f4405o0);
        frameLayout.setVisibility(0);
        ImageView imageView = (ImageView) frameLayout.findViewById(n0.f4152k);
        this.H0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: di.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f12493a.l3(view);
            }
        });
        this.F0 = (TextView) frameLayout.findViewById(n0.f4166r);
        this.G0 = (FrameLayout) frameLayout.findViewById(n0.f4168s);
    }

    private void p3(cm.a aVar) {
        if (!bi.h.a().I0()) {
            this.G0.setBackgroundColor(this.D0 ? this.J0.a(aVar) : this.I0.a(aVar));
            this.F0.setTextColor(this.K0.a(aVar));
            this.H0.setImageResource(this.L0.a(aVar));
            return;
        }
        FrameLayout frameLayout = this.G0;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(this.D0 ? this.J0.a(aVar) : this.I0.a(aVar));
        }
        TextView textView = this.F0;
        if (textView != null) {
            textView.setTextColor(this.K0.a(aVar));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            imageView.setImageResource(this.L0.a(aVar));
        }
    }

    @Override // bh.z1
    public String F2() {
        if (this.D0) {
            return "buildersClub";
        }
        return this.C0 ? "robux" : super.F2();
    }

    @Override // bh.z1, f4.q
    public View J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView;
        View viewJ0 = super.J0(layoutInflater, viewGroup, bundle);
        this.I0 = new e(v());
        this.J0 = new d(v());
        this.K0 = new c(v());
        this.L0 = new RobloxToolbar.c();
        if (bi.h.a().I0()) {
            Bundle bundleT = t();
            if (bundleT != null) {
                this.C0 = bundleT.getBoolean("showRobux", false);
                this.D0 = bundleT.getBoolean("showPremium", false);
                this.E0 = bundleT.getBoolean("hideNativeHeader", false);
            }
            if (!this.E0) {
                n3(layoutInflater);
            }
            if (this.C0) {
                o3();
                m3();
            } else if (this.D0 && (textView = this.F0) != null) {
                textView.setText(r0.f4299z);
            }
        } else {
            n3(layoutInflater);
            Bundle bundleT2 = t();
            if (bundleT2 != null) {
                if (bundleT2.getBoolean("showRobux", false)) {
                    this.C0 = true;
                    o3();
                    m3();
                } else if (bundleT2.getBoolean("showPremium", false)) {
                    this.D0 = true;
                    this.F0.setText(r0.f4299z);
                }
            }
        }
        p3(nk.c.c().g());
        return viewJ0;
    }

    @Override // bh.z1, f4.q
    public void M0() {
        if (!dj.h.e().f() && (this.D0 || this.C0)) {
            u0.d(F2(), "close");
        }
        super.M0();
    }

    @Override // bh.z1
    public eh.u0.b g3() {
        return eh.u0.b.ROBUX_PREMIUM_FRAGMENT;
    }

    public final /* synthetic */ void k3(v vVar) {
        if (vVar == null || vVar.isFinishing() || vVar.isDestroyed()) {
            return;
        }
        if (this.D0) {
            j3();
        } else {
            m3();
        }
    }

    public final /* synthetic */ void l3(View view) {
        j3();
    }

    public void o3() {
        if (!bi.h.a().I0()) {
            if (this.C0 && p0()) {
                this.F0.setText(f0(r0.f4289v1, q.a(nk.c.c().f())));
                return;
            }
            return;
        }
        if (this.C0 && p0() && this.F0 != null) {
            this.F0.setText(f0(r0.f4289v1, q.a(nk.c.c().f())));
        }
    }

    @Override // bh.z1
    public void x2(p pVar) {
        super.x2(pVar);
        final v vVarP = p();
        if (vVarP != null) {
            vVarP.runOnUiThread(new Runnable() { // from class: di.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f12492a.k3(vVarP);
                }
            });
        }
    }
}
