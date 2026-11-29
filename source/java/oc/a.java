package oc;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.NonNull;
import androidx.core.view.o0;
import bd.r;
import com.google.android.material.button.MaterialButton;
import fd.c;
import id.g;
import id.k;
import id.n;
import jc.b;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final boolean f28076u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f28077v = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f28078a;

    @NonNull
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f28085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f28086j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f28087k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f28088l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f28089m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f28093q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LayerDrawable f28095s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f28096t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28090n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f28091o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f28092p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f28094r = true;

    public a(MaterialButton materialButton, @NonNull k kVar) {
        this.f28078a = materialButton;
        this.b = kVar;
    }

    public void A(boolean z10) {
        this.f28090n = z10;
        J();
    }

    public void B(ColorStateList colorStateList) {
        if (this.f28087k != colorStateList) {
            this.f28087k = colorStateList;
            J();
        }
    }

    public void C(int i10) {
        if (this.f28084h != i10) {
            this.f28084h = i10;
            J();
        }
    }

    public void D(ColorStateList colorStateList) {
        if (this.f28086j != colorStateList) {
            this.f28086j = colorStateList;
            if (f() != null) {
                q2.a.o(f(), this.f28086j);
            }
        }
    }

    public void E(PorterDuff.Mode mode) {
        if (this.f28085i != mode) {
            this.f28085i = mode;
            if (f() == null || this.f28085i == null) {
                return;
            }
            q2.a.p(f(), this.f28085i);
        }
    }

    public void F(boolean z10) {
        this.f28094r = z10;
    }

    public final void G(int i10, int i11) {
        int iE = o0.E(this.f28078a);
        int paddingTop = this.f28078a.getPaddingTop();
        int iD = o0.D(this.f28078a);
        int paddingBottom = this.f28078a.getPaddingBottom();
        int i12 = this.f28081e;
        int i13 = this.f28082f;
        this.f28082f = i11;
        this.f28081e = i10;
        if (!this.f28091o) {
            H();
        }
        o0.B0(this.f28078a, iE, (paddingTop + i10) - i12, iD, (paddingBottom + i11) - i13);
    }

    public final void H() {
        this.f28078a.setInternalBackground(a());
        g gVarF = f();
        if (gVarF != null) {
            gVarF.Z(this.f28096t);
            gVarF.setState(this.f28078a.getDrawableState());
        }
    }

    public final void I(@NonNull k kVar) {
        if (f28077v && !this.f28091o) {
            int iE = o0.E(this.f28078a);
            int paddingTop = this.f28078a.getPaddingTop();
            int iD = o0.D(this.f28078a);
            int paddingBottom = this.f28078a.getPaddingBottom();
            H();
            o0.B0(this.f28078a, iE, paddingTop, iD, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    public final void J() {
        g gVarF = f();
        g gVarN = n();
        if (gVarF != null) {
            gVarF.h0(this.f28084h, this.f28087k);
            if (gVarN != null) {
                gVarN.g0(this.f28084h, this.f28090n ? vc.a.d(this.f28078a, b.f20333o) : 0);
            }
        }
    }

    @NonNull
    public final InsetDrawable K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f28079c, this.f28081e, this.f28080d, this.f28082f);
    }

    public final Drawable a() {
        g gVar = new g(this.b);
        gVar.Q(this.f28078a.getContext());
        q2.a.o(gVar, this.f28086j);
        PorterDuff.Mode mode = this.f28085i;
        if (mode != null) {
            q2.a.p(gVar, mode);
        }
        gVar.h0(this.f28084h, this.f28087k);
        g gVar2 = new g(this.b);
        gVar2.setTint(0);
        gVar2.g0(this.f28084h, this.f28090n ? vc.a.d(this.f28078a, b.f20333o) : 0);
        if (f28076u) {
            g gVar3 = new g(this.b);
            this.f28089m = gVar3;
            q2.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(gd.b.a(this.f28088l), K(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f28089m);
            this.f28095s = rippleDrawable;
            return rippleDrawable;
        }
        gd.a aVar = new gd.a(this.b);
        this.f28089m = aVar;
        q2.a.o(aVar, gd.b.a(this.f28088l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f28089m});
        this.f28095s = layerDrawable;
        return K(layerDrawable);
    }

    public int b() {
        return this.f28083g;
    }

    public int c() {
        return this.f28082f;
    }

    public int d() {
        return this.f28081e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f28095s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f28095s.getNumberOfLayers() > 2 ? (n) this.f28095s.getDrawable(2) : (n) this.f28095s.getDrawable(1);
    }

    public g f() {
        return g(false);
    }

    public final g g(boolean z10) {
        LayerDrawable layerDrawable = this.f28095s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f28076u ? (g) ((LayerDrawable) ((InsetDrawable) this.f28095s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (g) this.f28095s.getDrawable(!z10 ? 1 : 0);
    }

    public ColorStateList h() {
        return this.f28088l;
    }

    @NonNull
    public k i() {
        return this.b;
    }

    public ColorStateList j() {
        return this.f28087k;
    }

    public int k() {
        return this.f28084h;
    }

    public ColorStateList l() {
        return this.f28086j;
    }

    public PorterDuff.Mode m() {
        return this.f28085i;
    }

    public final g n() {
        return g(true);
    }

    public boolean o() {
        return this.f28091o;
    }

    public boolean p() {
        return this.f28093q;
    }

    public boolean q() {
        return this.f28094r;
    }

    public void r(@NonNull TypedArray typedArray) {
        this.f28079c = typedArray.getDimensionPixelOffset(jc.k.H2, 0);
        this.f28080d = typedArray.getDimensionPixelOffset(jc.k.I2, 0);
        this.f28081e = typedArray.getDimensionPixelOffset(jc.k.J2, 0);
        this.f28082f = typedArray.getDimensionPixelOffset(jc.k.K2, 0);
        if (typedArray.hasValue(jc.k.O2)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(jc.k.O2, -1);
            this.f28083g = dimensionPixelSize;
            z(this.b.w(dimensionPixelSize));
            this.f28092p = true;
        }
        this.f28084h = typedArray.getDimensionPixelSize(jc.k.Y2, 0);
        this.f28085i = r.i(typedArray.getInt(jc.k.N2, -1), PorterDuff.Mode.SRC_IN);
        this.f28086j = c.a(this.f28078a.getContext(), typedArray, jc.k.M2);
        this.f28087k = c.a(this.f28078a.getContext(), typedArray, jc.k.X2);
        this.f28088l = c.a(this.f28078a.getContext(), typedArray, jc.k.W2);
        this.f28093q = typedArray.getBoolean(jc.k.L2, false);
        this.f28096t = typedArray.getDimensionPixelSize(jc.k.P2, 0);
        this.f28094r = typedArray.getBoolean(jc.k.Z2, true);
        int iE = o0.E(this.f28078a);
        int paddingTop = this.f28078a.getPaddingTop();
        int iD = o0.D(this.f28078a);
        int paddingBottom = this.f28078a.getPaddingBottom();
        if (typedArray.hasValue(jc.k.G2)) {
            t();
        } else {
            H();
        }
        o0.B0(this.f28078a, iE + this.f28079c, paddingTop + this.f28081e, iD + this.f28080d, paddingBottom + this.f28082f);
    }

    public void s(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    public void t() {
        this.f28091o = true;
        this.f28078a.setSupportBackgroundTintList(this.f28086j);
        this.f28078a.setSupportBackgroundTintMode(this.f28085i);
    }

    public void u(boolean z10) {
        this.f28093q = z10;
    }

    public void v(int i10) {
        if (this.f28092p && this.f28083g == i10) {
            return;
        }
        this.f28083g = i10;
        this.f28092p = true;
        z(this.b.w(i10));
    }

    public void w(int i10) {
        G(this.f28081e, i10);
    }

    public void x(int i10) {
        G(i10, this.f28082f);
    }

    public void y(ColorStateList colorStateList) {
        if (this.f28088l != colorStateList) {
            this.f28088l = colorStateList;
            boolean z10 = f28076u;
            if (z10 && (this.f28078a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f28078a.getBackground()).setColor(gd.b.a(colorStateList));
            } else {
                if (z10 || !(this.f28078a.getBackground() instanceof gd.a)) {
                    return;
                }
                ((gd.a) this.f28078a.getBackground()).setTintList(gd.b.a(colorStateList));
            }
        }
    }

    public void z(@NonNull k kVar) {
        this.b = kVar;
        I(kVar);
    }
}
