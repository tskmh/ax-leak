package qc;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.core.view.o0;
import com.google.android.material.card.MaterialCardView;
import com.google.mlkit.common.MlKitException;
import dd.h;
import fd.c;
import id.d;
import id.e;
import id.g;
import id.k;
import jc.f;
import jc.j;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b {
    public static final Drawable A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final double f29999z = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final MaterialCardView f30000a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final g f30001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final g f30002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f30007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f30008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f30009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f30010l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f30011m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f30012n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f30013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayerDrawable f30014p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f30015q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g f30016r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f30018t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ValueAnimator f30019u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TimeInterpolator f30020v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f30021w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f30022x;

    @NonNull
    public final Rect b = new Rect();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f30017s = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f30023y = 0.0f;

    public class a extends InsetDrawable {
        public a(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        A = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public b(@NonNull MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.f30000a = materialCardView;
        g gVar = new g(materialCardView.getContext(), attributeSet, i10, i11);
        this.f30001c = gVar;
        gVar.Q(materialCardView.getContext());
        gVar.f0(-12303292);
        k.b bVarV = gVar.E().v();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, jc.k.f20583j0, i10, j.f20474a);
        if (typedArrayObtainStyledAttributes.hasValue(jc.k.f20592k0)) {
            bVarV.o(typedArrayObtainStyledAttributes.getDimension(jc.k.f20592k0, 0.0f));
        }
        this.f30002d = new g();
        Y(bVarV.m());
        this.f30020v = h.g(materialCardView.getContext(), jc.b.Q, kc.a.f21358a);
        this.f30021w = h.f(materialCardView.getContext(), jc.b.K, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.f30022x = h.f(materialCardView.getContext(), jc.b.J, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
        bVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.f30008j.setAlpha((int) (255.0f * fFloatValue));
        bVar.f30023y = fFloatValue;
    }

    public ColorStateList A() {
        return this.f30012n;
    }

    public int B() {
        return this.f30006h;
    }

    @NonNull
    public Rect C() {
        return this.b;
    }

    @NonNull
    public final Drawable D(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f30000a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(f());
            iCeil = (int) Math.ceil(e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    public boolean E() {
        return this.f30017s;
    }

    public boolean F() {
        return this.f30018t;
    }

    public final boolean G() {
        return (this.f30005g & 80) == 80;
    }

    public final boolean H() {
        return (this.f30005g & GravityCompat.END) == 8388613;
    }

    public void I(@NonNull TypedArray typedArray) {
        ColorStateList colorStateListA = c.a(this.f30000a.getContext(), typedArray, jc.k.J3);
        this.f30012n = colorStateListA;
        if (colorStateListA == null) {
            this.f30012n = ColorStateList.valueOf(-1);
        }
        this.f30006h = typedArray.getDimensionPixelSize(jc.k.K3, 0);
        boolean z10 = typedArray.getBoolean(jc.k.B3, false);
        this.f30018t = z10;
        this.f30000a.setLongClickable(z10);
        this.f30010l = c.a(this.f30000a.getContext(), typedArray, jc.k.H3);
        Q(c.d(this.f30000a.getContext(), typedArray, jc.k.D3));
        T(typedArray.getDimensionPixelSize(jc.k.G3, 0));
        S(typedArray.getDimensionPixelSize(jc.k.F3, 0));
        this.f30005g = typedArray.getInteger(jc.k.E3, 8388661);
        ColorStateList colorStateListA2 = c.a(this.f30000a.getContext(), typedArray, jc.k.I3);
        this.f30009k = colorStateListA2;
        if (colorStateListA2 == null) {
            this.f30009k = ColorStateList.valueOf(vc.a.d(this.f30000a, jc.b.f20324h));
        }
        M(c.a(this.f30000a.getContext(), typedArray, jc.k.C3));
        k0();
        h0();
        l0();
        this.f30000a.setBackgroundInternal(D(this.f30001c));
        Drawable drawableT = e0() ? t() : this.f30002d;
        this.f30007i = drawableT;
        this.f30000a.setForeground(D(drawableT));
    }

    public void J(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f30014p != null) {
            if (this.f30000a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(f() * 2.0f);
                iCeil2 = (int) Math.ceil(e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = H() ? ((i10 - this.f30003e) - this.f30004f) - iCeil2 : this.f30003e;
            int i15 = G() ? this.f30003e : ((i11 - this.f30003e) - this.f30004f) - iCeil;
            int i16 = H() ? this.f30003e : ((i10 - this.f30003e) - this.f30004f) - iCeil2;
            int i17 = G() ? ((i11 - this.f30003e) - this.f30004f) - iCeil : this.f30003e;
            if (o0.z(this.f30000a) == 1) {
                i13 = i16;
                i12 = i14;
            } else {
                i12 = i16;
                i13 = i14;
            }
            this.f30014p.setLayerInset(2, i13, i17, i12, i15);
        }
    }

    public void K(boolean z10) {
        this.f30017s = z10;
    }

    public void L(ColorStateList colorStateList) {
        this.f30001c.a0(colorStateList);
    }

    public void M(ColorStateList colorStateList) {
        g gVar = this.f30002d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.a0(colorStateList);
    }

    public void N(boolean z10) {
        this.f30018t = z10;
    }

    public void O(boolean z10) {
        P(z10, false);
    }

    public void P(boolean z10, boolean z11) {
        Drawable drawable = this.f30008j;
        if (drawable != null) {
            if (z11) {
                b(z10);
            } else {
                drawable.setAlpha(z10 ? 255 : 0);
                this.f30023y = z10 ? 1.0f : 0.0f;
            }
        }
    }

    public void Q(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = q2.a.r(drawable).mutate();
            this.f30008j = drawableMutate;
            q2.a.o(drawableMutate, this.f30010l);
            O(this.f30000a.isChecked());
        } else {
            this.f30008j = A;
        }
        LayerDrawable layerDrawable = this.f30014p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(f.D, this.f30008j);
        }
    }

    public void R(int i10) {
        this.f30005g = i10;
        J(this.f30000a.getMeasuredWidth(), this.f30000a.getMeasuredHeight());
    }

    public void S(int i10) {
        this.f30003e = i10;
    }

    public void T(int i10) {
        this.f30004f = i10;
    }

    public void U(ColorStateList colorStateList) {
        this.f30010l = colorStateList;
        Drawable drawable = this.f30008j;
        if (drawable != null) {
            q2.a.o(drawable, colorStateList);
        }
    }

    public void V(float f10) {
        Y(this.f30011m.w(f10));
        this.f30007i.invalidateSelf();
        if (d0() || c0()) {
            g0();
        }
        if (d0()) {
            j0();
        }
    }

    public void W(float f10) {
        this.f30001c.b0(f10);
        g gVar = this.f30002d;
        if (gVar != null) {
            gVar.b0(f10);
        }
        g gVar2 = this.f30016r;
        if (gVar2 != null) {
            gVar2.b0(f10);
        }
    }

    public void X(ColorStateList colorStateList) {
        this.f30009k = colorStateList;
        k0();
    }

    public void Y(@NonNull k kVar) {
        this.f30011m = kVar;
        this.f30001c.setShapeAppearanceModel(kVar);
        g gVar = this.f30001c;
        gVar.e0(!gVar.T());
        g gVar2 = this.f30002d;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(kVar);
        }
        g gVar3 = this.f30016r;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(kVar);
        }
        g gVar4 = this.f30015q;
        if (gVar4 != null) {
            gVar4.setShapeAppearanceModel(kVar);
        }
    }

    public void Z(ColorStateList colorStateList) {
        if (this.f30012n == colorStateList) {
            return;
        }
        this.f30012n = colorStateList;
        l0();
    }

    public void a0(int i10) {
        if (i10 == this.f30006h) {
            return;
        }
        this.f30006h = i10;
        l0();
    }

    public void b(boolean z10) {
        float f10 = z10 ? 1.0f : 0.0f;
        float f11 = z10 ? 1.0f - this.f30023y : this.f30023y;
        ValueAnimator valueAnimator = this.f30019u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f30019u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f30023y, f10);
        this.f30019u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qc.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b.a(this.f29998a, valueAnimator2);
            }
        });
        this.f30019u.setInterpolator(this.f30020v);
        this.f30019u.setDuration((long) ((z10 ? this.f30021w : this.f30022x) * f11));
        this.f30019u.start();
    }

    public void b0(int i10, int i11, int i12, int i13) {
        this.b.set(i10, i11, i12, i13);
        g0();
    }

    public final float c() {
        return Math.max(Math.max(d(this.f30011m.q(), this.f30001c.J()), d(this.f30011m.s(), this.f30001c.K())), Math.max(d(this.f30011m.k(), this.f30001c.t()), d(this.f30011m.i(), this.f30001c.s())));
    }

    public final boolean c0() {
        return this.f30000a.getPreventCornerOverlap() && !g();
    }

    public final float d(d dVar, float f10) {
        if (dVar instanceof id.j) {
            return (float) ((1.0d - f29999z) * ((double) f10));
        }
        if (dVar instanceof e) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    public final boolean d0() {
        return this.f30000a.getPreventCornerOverlap() && g() && this.f30000a.getUseCompatPadding();
    }

    public final float e() {
        return this.f30000a.getMaxCardElevation() + (d0() ? c() : 0.0f);
    }

    public final boolean e0() {
        if (this.f30000a.isClickable()) {
            return true;
        }
        View view = this.f30000a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final float f() {
        return (this.f30000a.getMaxCardElevation() * 1.5f) + (d0() ? c() : 0.0f);
    }

    public void f0() {
        Drawable drawable = this.f30007i;
        Drawable drawableT = e0() ? t() : this.f30002d;
        this.f30007i = drawableT;
        if (drawable != drawableT) {
            i0(drawableT);
        }
    }

    public final boolean g() {
        return this.f30001c.T();
    }

    public void g0() {
        int iC = (int) (((c0() || d0()) ? c() : 0.0f) - v());
        MaterialCardView materialCardView = this.f30000a;
        Rect rect = this.b;
        materialCardView.i(rect.left + iC, rect.top + iC, rect.right + iC, rect.bottom + iC);
    }

    @NonNull
    public final Drawable h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        g gVarJ = j();
        this.f30015q = gVarJ;
        gVarJ.a0(this.f30009k);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.f30015q);
        return stateListDrawable;
    }

    public void h0() {
        this.f30001c.Z(this.f30000a.getCardElevation());
    }

    @NonNull
    public final Drawable i() {
        if (!gd.b.f17717a) {
            return h();
        }
        this.f30016r = j();
        return new RippleDrawable(this.f30009k, null, this.f30016r);
    }

    public final void i0(Drawable drawable) {
        if (this.f30000a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f30000a.getForeground()).setDrawable(drawable);
        } else {
            this.f30000a.setForeground(D(drawable));
        }
    }

    @NonNull
    public final g j() {
        return new g(this.f30011m);
    }

    public void j0() {
        if (!E()) {
            this.f30000a.setBackgroundInternal(D(this.f30001c));
        }
        this.f30000a.setForeground(D(this.f30007i));
    }

    public void k() {
        Drawable drawable = this.f30013o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f30013o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f30013o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    public final void k0() {
        Drawable drawable;
        if (gd.b.f17717a && (drawable = this.f30013o) != null) {
            ((RippleDrawable) drawable).setColor(this.f30009k);
            return;
        }
        g gVar = this.f30015q;
        if (gVar != null) {
            gVar.a0(this.f30009k);
        }
    }

    @NonNull
    public g l() {
        return this.f30001c;
    }

    public void l0() {
        this.f30002d.h0(this.f30006h, this.f30012n);
    }

    public ColorStateList m() {
        return this.f30001c.x();
    }

    public ColorStateList n() {
        return this.f30002d.x();
    }

    public Drawable o() {
        return this.f30008j;
    }

    public int p() {
        return this.f30005g;
    }

    public int q() {
        return this.f30003e;
    }

    public int r() {
        return this.f30004f;
    }

    public ColorStateList s() {
        return this.f30010l;
    }

    @NonNull
    public final Drawable t() {
        if (this.f30013o == null) {
            this.f30013o = i();
        }
        if (this.f30014p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f30013o, this.f30002d, this.f30008j});
            this.f30014p = layerDrawable;
            layerDrawable.setId(2, f.D);
        }
        return this.f30014p;
    }

    public float u() {
        return this.f30001c.J();
    }

    public final float v() {
        if (this.f30000a.getPreventCornerOverlap() && this.f30000a.getUseCompatPadding()) {
            return (float) ((1.0d - f29999z) * ((double) this.f30000a.getCardViewRadius()));
        }
        return 0.0f;
    }

    public float w() {
        return this.f30001c.y();
    }

    public ColorStateList x() {
        return this.f30009k;
    }

    public k y() {
        return this.f30011m;
    }

    public int z() {
        ColorStateList colorStateList = this.f30012n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
