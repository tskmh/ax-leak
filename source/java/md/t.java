package md;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.o0;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;
import q.c0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class t {
    public ColorStateList A;
    public Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23204a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f23206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f23207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f23208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f23209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f23210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f23211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f23212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f23213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Animator f23214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f23215m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f23216n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f23217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f23218p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f23219q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f23220r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f23221s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f23222t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f23223u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f23224v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f23225w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f23226x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f23227y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f23228z;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23229a;
        public final /* synthetic */ TextView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f23230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f23231d;

        public a(int i10, TextView textView, int i11, TextView textView2) {
            this.f23229a = i10;
            this.b = textView;
            this.f23230c = i11;
            this.f23231d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            t.this.f23216n = this.f23229a;
            t.this.f23214l = null;
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f23230c == 1 && t.this.f23220r != null) {
                    t.this.f23220r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f23231d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f23231d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f23231d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f23231d.setAlpha(0.0f);
            }
        }
    }

    public class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = t.this.f23210h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public t(@NonNull TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f23209g = context;
        this.f23210h = textInputLayout;
        this.f23215m = context.getResources().getDimensionPixelSize(jc.d.f20365g);
        this.f23204a = dd.h.f(context, jc.b.M, 217);
        this.b = dd.h.f(context, jc.b.I, 167);
        this.f23205c = dd.h.f(context, jc.b.M, 167);
        this.f23206d = dd.h.g(context, jc.b.O, kc.a.f21360d);
        int i10 = jc.b.O;
        TimeInterpolator timeInterpolator = kc.a.f21358a;
        this.f23207e = dd.h.g(context, i10, timeInterpolator);
        this.f23208f = dd.h.g(context, jc.b.Q, timeInterpolator);
    }

    public boolean A() {
        return this.f23219q;
    }

    public boolean B() {
        return this.f23226x;
    }

    public void C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f23211i == null) {
            return;
        }
        if (!z(i10) || (frameLayout = this.f23213k) == null) {
            this.f23211i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f23212j - 1;
        this.f23212j = i11;
        O(this.f23211i, i11);
    }

    public final void D(int i10, int i11) {
        TextView textViewM;
        TextView textViewM2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM2 = m(i11)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM = m(i10)) != null) {
            textViewM.setVisibility(4);
            if (i10 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f23216n = i11;
    }

    public void E(int i10) {
        this.f23222t = i10;
        TextView textView = this.f23220r;
        if (textView != null) {
            o0.o0(textView, i10);
        }
    }

    public void F(CharSequence charSequence) {
        this.f23221s = charSequence;
        TextView textView = this.f23220r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void G(boolean z10) {
        if (this.f23219q == z10) {
            return;
        }
        h();
        if (z10) {
            c0 c0Var = new c0(this.f23209g);
            this.f23220r = c0Var;
            c0Var.setId(jc.f.Q);
            this.f23220r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f23220r.setTypeface(typeface);
            }
            H(this.f23223u);
            I(this.f23224v);
            F(this.f23221s);
            E(this.f23222t);
            this.f23220r.setVisibility(4);
            e(this.f23220r, 0);
        } else {
            w();
            C(this.f23220r, 0);
            this.f23220r = null;
            this.f23210h.p0();
            this.f23210h.A0();
        }
        this.f23219q = z10;
    }

    public void H(int i10) {
        this.f23223u = i10;
        TextView textView = this.f23220r;
        if (textView != null) {
            this.f23210h.c0(textView, i10);
        }
    }

    public void I(ColorStateList colorStateList) {
        this.f23224v = colorStateList;
        TextView textView = this.f23220r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void J(int i10) {
        this.f23228z = i10;
        TextView textView = this.f23227y;
        if (textView != null) {
            d3.i.s(textView, i10);
        }
    }

    public void K(boolean z10) {
        if (this.f23226x == z10) {
            return;
        }
        h();
        if (z10) {
            c0 c0Var = new c0(this.f23209g);
            this.f23227y = c0Var;
            c0Var.setId(jc.f.R);
            this.f23227y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f23227y.setTypeface(typeface);
            }
            this.f23227y.setVisibility(4);
            o0.o0(this.f23227y, 1);
            J(this.f23228z);
            L(this.A);
            e(this.f23227y, 1);
            this.f23227y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f23227y, 1);
            this.f23227y = null;
            this.f23210h.p0();
            this.f23210h.A0();
        }
        this.f23226x = z10;
    }

    public void L(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f23227y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public final void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    public void N(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            M(this.f23220r, typeface);
            M(this.f23227y, typeface);
        }
    }

    public final void O(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    public final boolean P(TextView textView, @NonNull CharSequence charSequence) {
        if (o0.R(this.f23210h) && this.f23210h.isEnabled()) {
            return (this.f23217o == this.f23216n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public void Q(CharSequence charSequence) {
        h();
        this.f23218p = charSequence;
        this.f23220r.setText(charSequence);
        int i10 = this.f23216n;
        if (i10 != 1) {
            this.f23217o = 1;
        }
        S(i10, this.f23217o, P(this.f23220r, charSequence));
    }

    public void R(CharSequence charSequence) {
        h();
        this.f23225w = charSequence;
        this.f23227y.setText(charSequence);
        int i10 = this.f23216n;
        if (i10 != 2) {
            this.f23217o = 2;
        }
        S(i10, this.f23217o, P(this.f23227y, charSequence));
    }

    public final void S(int i10, int i11, boolean z10) {
        t tVar;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f23214l = animatorSet;
            ArrayList arrayList = new ArrayList();
            tVar = this;
            tVar.i(arrayList, this.f23226x, this.f23227y, 2, i10, i11);
            tVar.i(arrayList, tVar.f23219q, tVar.f23220r, 1, i10, i11);
            kc.b.a(animatorSet, arrayList);
            animatorSet.addListener(tVar.new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            tVar = this;
            D(i10, i11);
        }
        tVar.f23210h.p0();
        tVar.f23210h.u0(z10);
        tVar.f23210h.A0();
    }

    public void e(TextView textView, int i10) {
        if (this.f23211i == null && this.f23213k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f23209g);
            this.f23211i = linearLayout;
            linearLayout.setOrientation(0);
            this.f23210h.addView(this.f23211i, -1, -2);
            this.f23213k = new FrameLayout(this.f23209g);
            this.f23211i.addView(this.f23213k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f23210h.getEditText() != null) {
                f();
            }
        }
        if (z(i10)) {
            this.f23213k.setVisibility(0);
            this.f23213k.addView(textView);
        } else {
            this.f23211i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f23211i.setVisibility(0);
        this.f23212j++;
    }

    public void f() {
        if (g()) {
            EditText editText = this.f23210h.getEditText();
            boolean zG = fd.c.g(this.f23209g);
            o0.B0(this.f23211i, v(zG, jc.d.I, o0.E(editText)), v(zG, jc.d.J, this.f23209g.getResources().getDimensionPixelSize(jc.d.H)), v(zG, jc.d.I, o0.D(editText)), 0);
        }
    }

    public final boolean g() {
        return (this.f23211i == null || this.f23210h.getEditText() == null) ? false : true;
    }

    public void h() {
        Animator animator = this.f23214l;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void i(@NonNull List<Animator> list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorJ = j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorJ.setStartDelay(this.f23205c);
            }
            list.add(objectAnimatorJ);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorK = k(textView);
            objectAnimatorK.setStartDelay(this.f23205c);
            list.add(objectAnimatorK);
        }
    }

    public final ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.b : this.f23205c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f23207e : this.f23208f);
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f23215m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f23204a);
        objectAnimatorOfFloat.setInterpolator(this.f23206d);
        return objectAnimatorOfFloat;
    }

    public boolean l() {
        return y(this.f23217o);
    }

    public final TextView m(int i10) {
        if (i10 == 1) {
            return this.f23220r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f23227y;
    }

    public int n() {
        return this.f23222t;
    }

    public CharSequence o() {
        return this.f23221s;
    }

    public CharSequence p() {
        return this.f23218p;
    }

    public int q() {
        TextView textView = this.f23220r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public ColorStateList r() {
        TextView textView = this.f23220r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    public CharSequence s() {
        return this.f23225w;
    }

    public View t() {
        return this.f23227y;
    }

    public int u() {
        TextView textView = this.f23227y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public final int v(boolean z10, int i10, int i11) {
        return z10 ? this.f23209g.getResources().getDimensionPixelSize(i10) : i11;
    }

    public void w() {
        this.f23218p = null;
        h();
        if (this.f23216n == 1) {
            if (!this.f23226x || TextUtils.isEmpty(this.f23225w)) {
                this.f23217o = 0;
            } else {
                this.f23217o = 2;
            }
        }
        S(this.f23216n, this.f23217o, P(this.f23220r, BuildConfig.FLAVOR));
    }

    public void x() {
        h();
        int i10 = this.f23216n;
        if (i10 == 2) {
            this.f23217o = 0;
        }
        S(i10, this.f23217o, P(this.f23227y, BuildConfig.FLAVOR));
    }

    public final boolean y(int i10) {
        return (i10 != 1 || this.f23220r == null || TextUtils.isEmpty(this.f23218p)) ? false : true;
    }

    public boolean z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
