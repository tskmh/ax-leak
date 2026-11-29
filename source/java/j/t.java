package j;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.core.view.o0;
import androidx.core.view.y0;
import androidx.core.view.z0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import q.g0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class t extends j.a implements ActionBarOverlayLayout.d {
    public static final Interpolator E = new AccelerateInterpolator();
    public static final Interpolator F = new DecelerateInterpolator();
    public boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f19978a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Activity f19979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarOverlayLayout f19980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ActionBarContainer f19981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g0 f19982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActionBarContextView f19983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f19984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.appcompat.widget.c f19985i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f19989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o.b f19990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o.b.a f19991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19992p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f19994r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f19997u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f19998v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f19999w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public o.h f20001y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f20002z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<Object> f19986j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19987k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<j.a.b> f19993q = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f19995s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f19996t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f20000x = true;
    public final z0 B = new a();
    public final z0 C = new b();
    public final b1 D = new c();

    public class a extends a1 {
        public a() {
        }

        @Override // androidx.core.view.z0
        public void b(View view) {
            View view2;
            t tVar = t.this;
            if (tVar.f19996t && (view2 = tVar.f19984h) != null) {
                view2.setTranslationY(0.0f);
                t.this.f19981e.setTranslationY(0.0f);
            }
            t.this.f19981e.setVisibility(8);
            t.this.f19981e.setTransitioning(false);
            t tVar2 = t.this;
            tVar2.f20001y = null;
            tVar2.x();
            ActionBarOverlayLayout actionBarOverlayLayout = t.this.f19980d;
            if (actionBarOverlayLayout != null) {
                o0.j0(actionBarOverlayLayout);
            }
        }
    }

    public class b extends a1 {
        public b() {
        }

        @Override // androidx.core.view.z0
        public void b(View view) {
            t tVar = t.this;
            tVar.f20001y = null;
            tVar.f19981e.requestLayout();
        }
    }

    public class c implements b1 {
        public c() {
        }

        @Override // androidx.core.view.b1
        public void a(View view) {
            ((View) t.this.f19981e.getParent()).invalidate();
        }
    }

    public class d extends o.b implements androidx.appcompat.view.menu.e.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f20006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.appcompat.view.menu.e f20007d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o.b.a f20008e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public WeakReference<View> f20009f;

        public d(Context context, o.b.a aVar) {
            this.f20006c = context;
            this.f20008e = aVar;
            androidx.appcompat.view.menu.e eVarT = new androidx.appcompat.view.menu.e(context).T(1);
            this.f20007d = eVarT;
            eVarT.S(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
            o.b.a aVar = this.f20008e;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar) {
            if (this.f20008e == null) {
                return;
            }
            k();
            t.this.f19983g.l();
        }

        @Override // o.b
        public void c() {
            t tVar = t.this;
            if (tVar.f19989m != this) {
                return;
            }
            if (t.w(tVar.f19997u, tVar.f19998v, false)) {
                this.f20008e.b(this);
            } else {
                t tVar2 = t.this;
                tVar2.f19990n = this;
                tVar2.f19991o = this.f20008e;
            }
            this.f20008e = null;
            t.this.v(false);
            t.this.f19983g.g();
            t tVar3 = t.this;
            tVar3.f19980d.setHideOnContentScrollEnabled(tVar3.A);
            t.this.f19989m = null;
        }

        @Override // o.b
        public View d() {
            WeakReference<View> weakReference = this.f20009f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // o.b
        public Menu e() {
            return this.f20007d;
        }

        @Override // o.b
        public MenuInflater f() {
            return new o.g(this.f20006c);
        }

        @Override // o.b
        public CharSequence g() {
            return t.this.f19983g.getSubtitle();
        }

        @Override // o.b
        public CharSequence i() {
            return t.this.f19983g.getTitle();
        }

        @Override // o.b
        public void k() {
            if (t.this.f19989m != this) {
                return;
            }
            this.f20007d.e0();
            try {
                this.f20008e.d(this, this.f20007d);
            } finally {
                this.f20007d.d0();
            }
        }

        @Override // o.b
        public boolean l() {
            return t.this.f19983g.j();
        }

        @Override // o.b
        public void m(View view) {
            t.this.f19983g.setCustomView(view);
            this.f20009f = new WeakReference<>(view);
        }

        @Override // o.b
        public void n(int i10) {
            o(t.this.f19978a.getResources().getString(i10));
        }

        @Override // o.b
        public void o(CharSequence charSequence) {
            t.this.f19983g.setSubtitle(charSequence);
        }

        @Override // o.b
        public void q(int i10) {
            r(t.this.f19978a.getResources().getString(i10));
        }

        @Override // o.b
        public void r(CharSequence charSequence) {
            t.this.f19983g.setTitle(charSequence);
        }

        @Override // o.b
        public void s(boolean z10) {
            super.s(z10);
            t.this.f19983g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f20007d.e0();
            try {
                return this.f20008e.a(this, this.f20007d);
            } finally {
                this.f20007d.d0();
            }
        }
    }

    public t(Activity activity, boolean z10) {
        this.f19979c = activity;
        View decorView = activity.getWindow().getDecorView();
        D(decorView);
        if (z10) {
            return;
        }
        this.f19984h = decorView.findViewById(R.id.content);
    }

    public static boolean w(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g0 A(View view) {
        if (view instanceof g0) {
            return (g0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    public int B() {
        return this.f19982f.j();
    }

    public final void C() {
        if (this.f19999w) {
            this.f19999w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f19980d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            M(false);
        }
    }

    public final void D(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(i.f.f18845q);
        this.f19980d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f19982f = A(view.findViewById(i.f.f18830a));
        this.f19983g = (ActionBarContextView) view.findViewById(i.f.f18834f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(i.f.f18831c);
        this.f19981e = actionBarContainer;
        g0 g0Var = this.f19982f;
        if (g0Var == null || this.f19983g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f19978a = g0Var.getContext();
        boolean z10 = (this.f19982f.s() & 4) != 0;
        if (z10) {
            this.f19988l = true;
        }
        o.a aVarB = o.a.b(this.f19978a);
        J(aVarB.a() || z10);
        H(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f19978a.obtainStyledAttributes(null, i.j.f18894a, i.a.f18763c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.f18943k, false)) {
            I(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.f18933i, 0);
        if (dimensionPixelSize != 0) {
            G(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void E(boolean z10) {
        F(z10 ? 4 : 0, 4);
    }

    public void F(int i10, int i11) {
        int iS = this.f19982f.s();
        if ((i11 & 4) != 0) {
            this.f19988l = true;
        }
        this.f19982f.i((i10 & i11) | ((~i11) & iS));
    }

    public void G(float f10) {
        o0.u0(this.f19981e, f10);
    }

    public final void H(boolean z10) {
        this.f19994r = z10;
        if (z10) {
            this.f19981e.setTabContainer(null);
            this.f19982f.p(this.f19985i);
        } else {
            this.f19982f.p(null);
            this.f19981e.setTabContainer(this.f19985i);
        }
        boolean z11 = B() == 2;
        androidx.appcompat.widget.c cVar = this.f19985i;
        if (cVar != null) {
            if (z11) {
                cVar.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f19980d;
                if (actionBarOverlayLayout != null) {
                    o0.j0(actionBarOverlayLayout);
                }
            } else {
                cVar.setVisibility(8);
            }
        }
        this.f19982f.n(!this.f19994r && z11);
        this.f19980d.setHasNonEmbeddedTabs(!this.f19994r && z11);
    }

    public void I(boolean z10) {
        if (z10 && !this.f19980d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z10;
        this.f19980d.setHideOnContentScrollEnabled(z10);
    }

    public void J(boolean z10) {
        this.f19982f.l(z10);
    }

    public final boolean K() {
        return this.f19981e.isLaidOut();
    }

    public final void L() {
        if (this.f19999w) {
            return;
        }
        this.f19999w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f19980d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        M(false);
    }

    public final void M(boolean z10) {
        if (w(this.f19997u, this.f19998v, this.f19999w)) {
            if (this.f20000x) {
                return;
            }
            this.f20000x = true;
            z(z10);
            return;
        }
        if (this.f20000x) {
            this.f20000x = false;
            y(z10);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f19998v) {
            this.f19998v = false;
            M(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z10) {
        this.f19996t = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f19998v) {
            return;
        }
        this.f19998v = true;
        M(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        o.h hVar = this.f20001y;
        if (hVar != null) {
            hVar.a();
            this.f20001y = null;
        }
    }

    @Override // j.a
    public boolean g() {
        g0 g0Var = this.f19982f;
        if (g0Var == null || !g0Var.h()) {
            return false;
        }
        this.f19982f.collapseActionView();
        return true;
    }

    @Override // j.a
    public void h(boolean z10) {
        if (z10 == this.f19992p) {
            return;
        }
        this.f19992p = z10;
        int size = this.f19993q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f19993q.get(i10).onMenuVisibilityChanged(z10);
        }
    }

    @Override // j.a
    public int i() {
        return this.f19982f.s();
    }

    @Override // j.a
    public Context j() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.f19978a.getTheme().resolveAttribute(i.a.f18767g, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.b = new ContextThemeWrapper(this.f19978a, i10);
            } else {
                this.b = this.f19978a;
            }
        }
        return this.b;
    }

    @Override // j.a
    public void k() {
        if (this.f19997u) {
            return;
        }
        this.f19997u = true;
        M(false);
    }

    @Override // j.a
    public void m(Configuration configuration) {
        H(o.a.b(this.f19978a).g());
    }

    @Override // j.a
    public boolean o(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f19989m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i10) {
        this.f19995s = i10;
    }

    @Override // j.a
    public void r(boolean z10) {
        if (this.f19988l) {
            return;
        }
        E(z10);
    }

    @Override // j.a
    public void s(boolean z10) {
        o.h hVar;
        this.f20002z = z10;
        if (z10 || (hVar = this.f20001y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // j.a
    public void t(CharSequence charSequence) {
        this.f19982f.setWindowTitle(charSequence);
    }

    @Override // j.a
    public o.b u(o.b.a aVar) {
        d dVar = this.f19989m;
        if (dVar != null) {
            dVar.c();
        }
        this.f19980d.setHideOnContentScrollEnabled(false);
        this.f19983g.k();
        d dVar2 = new d(this.f19983g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f19989m = dVar2;
        dVar2.k();
        this.f19983g.h(dVar2);
        v(true);
        return dVar2;
    }

    public void v(boolean z10) {
        y0 y0VarK;
        y0 y0VarF;
        if (z10) {
            L();
        } else {
            C();
        }
        if (!K()) {
            if (z10) {
                this.f19982f.r(4);
                this.f19983g.setVisibility(0);
                return;
            } else {
                this.f19982f.r(0);
                this.f19983g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            y0VarF = this.f19982f.k(4, 100L);
            y0VarK = this.f19983g.f(0, 200L);
        } else {
            y0VarK = this.f19982f.k(0, 200L);
            y0VarF = this.f19983g.f(8, 100L);
        }
        o.h hVar = new o.h();
        hVar.d(y0VarF, y0VarK);
        hVar.h();
    }

    public void x() {
        o.b.a aVar = this.f19991o;
        if (aVar != null) {
            aVar.b(this.f19990n);
            this.f19990n = null;
            this.f19991o = null;
        }
    }

    public void y(boolean z10) {
        View view;
        o.h hVar = this.f20001y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f19995s != 0 || (!this.f20002z && !z10)) {
            this.B.b(null);
            return;
        }
        this.f19981e.setAlpha(1.0f);
        this.f19981e.setTransitioning(true);
        o.h hVar2 = new o.h();
        float f10 = -this.f19981e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f19981e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        y0 y0VarL = o0.e(this.f19981e).l(f10);
        y0VarL.j(this.D);
        hVar2.c(y0VarL);
        if (this.f19996t && (view = this.f19984h) != null) {
            hVar2.c(o0.e(view).l(f10));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f20001y = hVar2;
        hVar2.h();
    }

    public void z(boolean z10) {
        View view;
        View view2;
        o.h hVar = this.f20001y;
        if (hVar != null) {
            hVar.a();
        }
        this.f19981e.setVisibility(0);
        if (this.f19995s == 0 && (this.f20002z || z10)) {
            this.f19981e.setTranslationY(0.0f);
            float f10 = -this.f19981e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f19981e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f19981e.setTranslationY(f10);
            o.h hVar2 = new o.h();
            y0 y0VarL = o0.e(this.f19981e).l(0.0f);
            y0VarL.j(this.D);
            hVar2.c(y0VarL);
            if (this.f19996t && (view2 = this.f19984h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(o0.e(this.f19984h).l(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f20001y = hVar2;
            hVar2.h();
        } else {
            this.f19981e.setAlpha(1.0f);
            this.f19981e.setTranslationY(0.0f);
            if (this.f19996t && (view = this.f19984h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f19980d;
        if (actionBarOverlayLayout != null) {
            o0.j0(actionBarOverlayLayout);
        }
    }

    public t(Dialog dialog) {
        D(dialog.getWindow().getDecorView());
    }
}
