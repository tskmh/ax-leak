package q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f29478a;
    public z0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f29479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z0 f29480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z0 f29481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z0 f29482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z0 f29483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public z0 f29484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final d0 f29485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29486j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29487k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f29488l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f29489m;

    public class a extends n2.h.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f29490a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f29491c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f29490a = i10;
            this.b = i11;
            this.f29491c = weakReference;
        }

        @Override // n2.h.f
        public void f(int i10) {
        }

        @Override // n2.h.f
        public void g(@NonNull Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f29490a) != -1) {
                typeface = e.a(typeface, i10, (this.b & 2) != 0);
            }
            b0.this.n(this.f29491c, typeface);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f29493a;
        public final /* synthetic */ Typeface b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f29494c;

        public b(TextView textView, Typeface typeface, int i10) {
            this.f29493a = textView;
            this.b = typeface;
            this.f29494c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f29493a.setTypeface(this.b, this.f29494c);
        }
    }

    public static class c {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    public static class d {
        public static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        public static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        public static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    public static class e {
        public static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    public b0(@NonNull TextView textView) {
        this.f29478a = textView;
        this.f29485i = new d0(textView);
    }

    public static z0 d(Context context, k kVar, int i10) {
        ColorStateList colorStateListF = kVar.f(context, i10);
        if (colorStateListF == null) {
            return null;
        }
        z0 z0Var = new z0();
        z0Var.f29747d = true;
        z0Var.f29745a = colorStateListF;
        return z0Var;
    }

    public void A(int i10, float f10) {
        if (h1.f29560c || l()) {
            return;
        }
        B(i10, f10);
    }

    public final void B(int i10, float f10) {
        this.f29485i.t(i10, f10);
    }

    public final void C(Context context, b1 b1Var) {
        String strO;
        this.f29486j = b1Var.k(i.j.X2, this.f29486j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iK = b1Var.k(i.j.f18898a3, -1);
            this.f29487k = iK;
            if (iK != -1) {
                this.f29486j &= 2;
            }
        }
        if (!b1Var.s(i.j.Z2) && !b1Var.s(i.j.f18902b3)) {
            if (b1Var.s(i.j.W2)) {
                this.f29489m = false;
                int iK2 = b1Var.k(i.j.W2, 1);
                if (iK2 == 1) {
                    this.f29488l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f29488l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f29488l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f29488l = null;
        int i11 = b1Var.s(i.j.f18902b3) ? i.j.f18902b3 : i.j.Z2;
        int i12 = this.f29487k;
        int i13 = this.f29486j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = b1Var.j(i11, this.f29486j, new a(i12, i13, new WeakReference(this.f29478a)));
                if (typefaceJ != null) {
                    if (i10 < 28 || this.f29487k == -1) {
                        this.f29488l = typefaceJ;
                    } else {
                        this.f29488l = e.a(Typeface.create(typefaceJ, 0), this.f29487k, (this.f29486j & 2) != 0);
                    }
                }
                this.f29489m = this.f29488l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f29488l != null || (strO = b1Var.o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f29487k == -1) {
            this.f29488l = Typeface.create(strO, this.f29486j);
        } else {
            this.f29488l = e.a(Typeface.create(strO, 0), this.f29487k, (this.f29486j & 2) != 0);
        }
    }

    public final void a(Drawable drawable, z0 z0Var) {
        if (drawable == null || z0Var == null) {
            return;
        }
        k.i(drawable, z0Var, this.f29478a.getDrawableState());
    }

    public void b() {
        if (this.b != null || this.f29479c != null || this.f29480d != null || this.f29481e != null) {
            Drawable[] compoundDrawables = this.f29478a.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.f29479c);
            a(compoundDrawables[2], this.f29480d);
            a(compoundDrawables[3], this.f29481e);
        }
        if (this.f29482f == null && this.f29483g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f29478a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f29482f);
        a(compoundDrawablesRelative[2], this.f29483g);
    }

    public void c() {
        this.f29485i.a();
    }

    public int e() {
        return this.f29485i.f();
    }

    public int f() {
        return this.f29485i.g();
    }

    public int g() {
        return this.f29485i.h();
    }

    public int[] h() {
        return this.f29485i.i();
    }

    public int i() {
        return this.f29485i.j();
    }

    public ColorStateList j() {
        z0 z0Var = this.f29484h;
        if (z0Var != null) {
            return z0Var.f29745a;
        }
        return null;
    }

    public PorterDuff.Mode k() {
        z0 z0Var = this.f29484h;
        if (z0Var != null) {
            return z0Var.b;
        }
        return null;
    }

    public boolean l() {
        return this.f29485i.n();
    }

    @SuppressLint({"NewApi"})
    public void m(AttributeSet attributeSet, int i10) {
        boolean zA;
        boolean z10;
        String strO;
        String strO2;
        int iB;
        float f10;
        Context context = this.f29478a.getContext();
        k kVarB = k.b();
        b1 b1VarV = b1.v(context, attributeSet, i.j.f18895a0, i10, 0);
        TextView textView = this.f29478a;
        androidx.core.view.o0.k0(textView, textView.getContext(), i.j.f18895a0, attributeSet, b1VarV.r(), i10, 0);
        int iN = b1VarV.n(i.j.f18899b0, -1);
        if (b1VarV.s(i.j.f18914e0)) {
            this.b = d(context, kVarB, b1VarV.n(i.j.f18914e0, 0));
        }
        if (b1VarV.s(i.j.f18904c0)) {
            this.f29479c = d(context, kVarB, b1VarV.n(i.j.f18904c0, 0));
        }
        if (b1VarV.s(i.j.f18919f0)) {
            this.f29480d = d(context, kVarB, b1VarV.n(i.j.f18919f0, 0));
        }
        if (b1VarV.s(i.j.f18909d0)) {
            this.f29481e = d(context, kVarB, b1VarV.n(i.j.f18909d0, 0));
        }
        if (b1VarV.s(i.j.f18924g0)) {
            this.f29482f = d(context, kVarB, b1VarV.n(i.j.f18924g0, 0));
        }
        if (b1VarV.s(i.j.f18929h0)) {
            this.f29483g = d(context, kVarB, b1VarV.n(i.j.f18929h0, 0));
        }
        b1VarV.x();
        boolean z11 = this.f29478a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z12 = true;
        if (iN != -1) {
            b1 b1VarT = b1.t(context, iN, i.j.U2);
            if (z11 || !b1VarT.s(i.j.f18912d3)) {
                zA = false;
                z10 = false;
            } else {
                zA = b1VarT.a(i.j.f18912d3, false);
                z10 = true;
            }
            C(context, b1VarT);
            strO = b1VarT.s(i.j.f18917e3) ? b1VarT.o(i.j.f18917e3) : null;
            strO2 = b1VarT.s(i.j.f18907c3) ? b1VarT.o(i.j.f18907c3) : null;
            b1VarT.x();
        } else {
            zA = false;
            z10 = false;
            strO = null;
            strO2 = null;
        }
        b1 b1VarV2 = b1.v(context, attributeSet, i.j.U2, i10, 0);
        if (z11 || !b1VarV2.s(i.j.f18912d3)) {
            z12 = z10;
        } else {
            zA = b1VarV2.a(i.j.f18912d3, false);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (b1VarV2.s(i.j.f18917e3)) {
            strO = b1VarV2.o(i.j.f18917e3);
        }
        if (b1VarV2.s(i.j.f18907c3)) {
            strO2 = b1VarV2.o(i.j.f18907c3);
        }
        if (i11 >= 28 && b1VarV2.s(i.j.V2) && b1VarV2.f(i.j.V2, -1) == 0) {
            this.f29478a.setTextSize(0, 0.0f);
        }
        C(context, b1VarV2);
        b1VarV2.x();
        if (!z11 && z12) {
            s(zA);
        }
        Typeface typeface = this.f29488l;
        if (typeface != null) {
            if (this.f29487k == -1) {
                this.f29478a.setTypeface(typeface, this.f29486j);
            } else {
                this.f29478a.setTypeface(typeface);
            }
        }
        if (strO2 != null) {
            d.d(this.f29478a, strO2);
        }
        if (strO != null) {
            c.b(this.f29478a, c.a(strO));
        }
        this.f29485i.o(attributeSet, i10);
        if (h1.f29560c && this.f29485i.j() != 0) {
            int[] iArrI = this.f29485i.i();
            if (iArrI.length > 0) {
                if (d.a(this.f29478a) != -1.0f) {
                    d.b(this.f29478a, this.f29485i.g(), this.f29485i.f(), this.f29485i.h(), 0);
                } else {
                    d.c(this.f29478a, iArrI, 0);
                }
            }
        }
        b1 b1VarU = b1.u(context, attributeSet, i.j.f18934i0);
        int iN2 = b1VarU.n(i.j.f18974q0, -1);
        Drawable drawableC = iN2 != -1 ? kVarB.c(context, iN2) : null;
        int iN3 = b1VarU.n(i.j.f18999v0, -1);
        Drawable drawableC2 = iN3 != -1 ? kVarB.c(context, iN3) : null;
        int iN4 = b1VarU.n(i.j.f18979r0, -1);
        Drawable drawableC3 = iN4 != -1 ? kVarB.c(context, iN4) : null;
        int iN5 = b1VarU.n(i.j.f18964o0, -1);
        Drawable drawableC4 = iN5 != -1 ? kVarB.c(context, iN5) : null;
        int iN6 = b1VarU.n(i.j.f18984s0, -1);
        Drawable drawableC5 = iN6 != -1 ? kVarB.c(context, iN6) : null;
        int iN7 = b1VarU.n(i.j.f18969p0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? kVarB.c(context, iN7) : null);
        if (b1VarU.s(i.j.f18989t0)) {
            d3.i.k(this.f29478a, b1VarU.c(i.j.f18989t0));
        }
        if (b1VarU.s(i.j.f18994u0)) {
            d3.i.l(this.f29478a, l0.e(b1VarU.k(i.j.f18994u0, -1), null));
        }
        int iF = b1VarU.f(i.j.f19009x0, -1);
        int iF2 = b1VarU.f(i.j.f19014y0, -1);
        if (b1VarU.s(i.j.f19019z0)) {
            TypedValue typedValueW = b1VarU.w(i.j.f19019z0);
            if (typedValueW == null || typedValueW.type != 5) {
                f10 = b1VarU.f(i.j.f19019z0, -1);
                iB = -1;
            } else {
                iB = x2.i.b(typedValueW.data);
                f10 = TypedValue.complexToFloat(typedValueW.data);
            }
        } else {
            iB = -1;
            f10 = -1.0f;
        }
        b1VarU.x();
        if (iF != -1) {
            d3.i.n(this.f29478a, iF);
        }
        if (iF2 != -1) {
            d3.i.o(this.f29478a, iF2);
        }
        if (f10 != -1.0f) {
            if (iB == -1) {
                d3.i.p(this.f29478a, (int) f10);
            } else {
                d3.i.q(this.f29478a, iB, f10);
            }
        }
    }

    public void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f29489m) {
            this.f29488l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f29486j));
                } else {
                    textView.setTypeface(typeface, this.f29486j);
                }
            }
        }
    }

    public void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (h1.f29560c) {
            return;
        }
        c();
    }

    public void p() {
        b();
    }

    public void q(Context context, int i10) {
        String strO;
        b1 b1VarT = b1.t(context, i10, i.j.U2);
        if (b1VarT.s(i.j.f18912d3)) {
            s(b1VarT.a(i.j.f18912d3, false));
        }
        if (b1VarT.s(i.j.V2) && b1VarT.f(i.j.V2, -1) == 0) {
            this.f29478a.setTextSize(0, 0.0f);
        }
        C(context, b1VarT);
        if (b1VarT.s(i.j.f18907c3) && (strO = b1VarT.o(i.j.f18907c3)) != null) {
            d.d(this.f29478a, strO);
        }
        b1VarT.x();
        Typeface typeface = this.f29488l;
        if (typeface != null) {
            this.f29478a.setTypeface(typeface, this.f29486j);
        }
    }

    public void r(@NonNull TextView textView, InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        a3.a.e(editorInfo, textView.getText());
    }

    public void s(boolean z10) {
        this.f29478a.setAllCaps(z10);
    }

    public void t(int i10, int i11, int i12, int i13) {
        this.f29485i.p(i10, i11, i12, i13);
    }

    public void u(@NonNull int[] iArr, int i10) {
        this.f29485i.q(iArr, i10);
    }

    public void v(int i10) {
        this.f29485i.r(i10);
    }

    public void w(ColorStateList colorStateList) {
        if (this.f29484h == null) {
            this.f29484h = new z0();
        }
        z0 z0Var = this.f29484h;
        z0Var.f29745a = colorStateList;
        z0Var.f29747d = colorStateList != null;
        z();
    }

    public void x(PorterDuff.Mode mode) {
        if (this.f29484h == null) {
            this.f29484h = new z0();
        }
        z0 z0Var = this.f29484h;
        z0Var.b = mode;
        z0Var.f29746c = mode != null;
        z();
    }

    public final void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f29478a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f29478a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f29478a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f29478a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f29478a.getCompoundDrawables();
        TextView textView2 = this.f29478a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public final void z() {
        z0 z0Var = this.f29484h;
        this.b = z0Var;
        this.f29479c = z0Var;
        this.f29480d = z0Var;
        this.f29481e = z0Var;
        this.f29482f = z0Var;
        this.f29483g = z0Var;
    }
}
