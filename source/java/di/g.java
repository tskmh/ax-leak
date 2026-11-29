package di;

import android.content.Context;
import android.content.DialogInterface;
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
import com.roblox.client.components.RobloxToolbar;
import eh.u0;
import f4.v;
import mj.p;
import mj.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class g extends com.roblox.client.c {

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f12478g1 = false;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f12479h1 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public TextView f12480i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public FrameLayout f12481j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public ImageView f12482k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public lk.d f12483l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public lk.d f12484m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public lk.d f12485n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public RobloxToolbar.c f12486o1;

    public class a implements dj.h.d {
        public a() {
        }

        @Override // dj.h.d
        public void a(boolean z10, int i10) {
            g.this.P3();
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12488a;

        static {
            int[] iArr = new int[cm.a.values().length];
            f12488a = iArr;
            try {
                iArr[cm.a.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12488a[cm.a.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class c implements lk.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12489a;

        public c(Context context) {
            this.f12489a = context.getResources().getColor(k0.f4092k);
        }

        @Override // lk.d
        public int a(cm.a aVar) {
            if (b.f12488a[aVar.ordinal()] != 1) {
                return this.f12489a;
            }
            return -1;
        }
    }

    public static class d implements lk.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12490a;
        public final int b;

        public d(Context context) {
            this.f12490a = context.getResources().getColor(k0.f4091j);
            this.b = context.getResources().getColor(k0.f4089h);
        }

        @Override // lk.d
        public int a(cm.a aVar) {
            return b.f12488a[aVar.ordinal()] != 1 ? this.f12490a : this.b;
        }
    }

    public static class e implements lk.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12491a;
        public final int b;

        public e(Context context) {
            this.f12491a = context.getResources().getColor(k0.f4093l);
            this.b = context.getResources().getColor(k0.f4087f);
        }

        @Override // lk.d
        public int a(cm.a aVar) {
            return b.f12488a[aVar.ordinal()] != 1 ? this.f12491a : this.b;
        }
    }

    @Override // com.roblox.client.c
    public u0.b I3() {
        return u0.b.ROBUX_PREMIUM_DIALOG_FRAGMENT;
    }

    @Override // com.roblox.client.c, f4.q
    public View J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewJ0 = super.J0(layoutInflater, viewGroup, bundle);
        this.f12483l1 = new e(v());
        this.f12484m1 = new d(v());
        this.f12485n1 = new c(v());
        this.f12486o1 = new RobloxToolbar.c();
        O3(layoutInflater);
        Bundle bundleT = t();
        if (bundleT != null) {
            if (bundleT.getBoolean("showRobux", false)) {
                this.f12478g1 = true;
                P3();
                N3();
            } else if (bundleT.getBoolean("showPremium", false)) {
                this.f12479h1 = true;
                this.f12480i1.setText(r0.f4299z);
            }
        }
        Q3(nk.c.c().g());
        return viewJ0;
    }

    public final /* synthetic */ void L3(v vVar) {
        if (vVar == null || vVar.isFinishing() || vVar.isDestroyed()) {
            return;
        }
        if (this.f12479h1) {
            e2();
        } else {
            N3();
        }
    }

    public final /* synthetic */ void M3(View view) {
        e2();
    }

    public final void N3() {
        dj.h.e().m(new a(), new mi.h());
    }

    public final void O3(LayoutInflater layoutInflater) {
        FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(o0.F, this.Q0);
        frameLayout.setVisibility(0);
        ImageView imageView = (ImageView) frameLayout.findViewById(n0.f4152k);
        this.f12482k1 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: di.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f12476a.M3(view);
            }
        });
        this.f12480i1 = (TextView) frameLayout.findViewById(n0.f4166r);
        this.f12481j1 = (FrameLayout) frameLayout.findViewById(n0.f4168s);
    }

    public void P3() {
        if (this.f12478g1 && p0()) {
            this.f12480i1.setText(f0(r0.f4289v1, q.a(nk.c.c().f())));
        }
    }

    public final void Q3(cm.a aVar) {
        this.f12481j1.setBackgroundColor(this.f12479h1 ? this.f12484m1.a(aVar) : this.f12483l1.a(aVar));
        this.f12480i1.setTextColor(this.f12485n1.a(aVar));
        this.f12482k1.setImageResource(this.f12486o1.a(aVar));
    }

    @Override // com.roblox.client.c
    public void Y2(p pVar) {
        super.Y2(pVar);
        final v vVarP = p();
        if (vVarP != null) {
            vVarP.runOnUiThread(new Runnable() { // from class: di.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f12477a.L3(vVarP);
                }
            });
        }
    }

    @Override // com.roblox.client.c
    public String c3() {
        if (this.f12479h1) {
            return "buildersClub";
        }
        return this.f12478g1 ? "robux" : super.c3();
    }

    @Override // com.roblox.client.c, bh.y0, lk.e.b
    public void g0(cm.a aVar) {
        super.g0(aVar);
        Q3(aVar);
    }

    @Override // f4.o, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (dj.h.e().f()) {
            return;
        }
        if (this.f12479h1 || this.f12478g1) {
            bh.u0.d(c3(), "close");
        }
    }
}
