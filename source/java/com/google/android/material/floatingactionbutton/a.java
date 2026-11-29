package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.core.view.o0;
import id.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a {
    public static final TimeInterpolator D = kc.a.f21359c;
    public static final int E = jc.b.F;
    public static final int F = jc.b.P;
    public static final int G = jc.b.G;
    public static final int H = jc.b.N;
    public static final int[] I = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] K = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] L = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] M = {R.attr.state_enabled};
    public static final int[] N = new int[0];
    public ViewTreeObserver.OnPreDrawListener C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.k f7889a;
    public id.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f7890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ad.a f7891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f7892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7893f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final bd.j f7899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Animator f7900m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public kc.h f7901n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public kc.h f7902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f7903p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7905r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f7907t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f7908u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList<j> f7909v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FloatingActionButton f7910w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final hd.b f7911x;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7894g = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7904q = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7906s = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f7912y = new Rect();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f7913z = new RectF();
    public final RectF A = new RectF();
    public final Matrix B = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a, reason: collision with other inner class name */
    public class C0128a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7914a;
        public final /* synthetic */ boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ k f7915c;

        public C0128a(boolean z10, k kVar) {
            this.b = z10;
            this.f7915c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7914a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f7906s = 0;
            a.this.f7900m = null;
            if (this.f7914a) {
                return;
            }
            FloatingActionButton floatingActionButton = a.this.f7910w;
            boolean z10 = this.b;
            floatingActionButton.b(z10 ? 8 : 4, z10);
            k kVar = this.f7915c;
            if (kVar != null) {
                kVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f7910w.b(0, this.b);
            a.this.f7906s = 1;
            a.this.f7900m = animator;
            this.f7914a = false;
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f7917a;
        public final /* synthetic */ k b;

        public b(boolean z10, k kVar) {
            this.f7917a = z10;
            this.b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f7906s = 0;
            a.this.f7900m = null;
            k kVar = this.b;
            if (kVar != null) {
                kVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f7910w.b(0, this.f7917a);
            a.this.f7906s = 2;
            a.this.f7900m = animator;
        }
    }

    public class c extends kc.g {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            a.this.f7904q = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f7920a;
        public final /* synthetic */ float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f7921c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f7922d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f7923e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f7924f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ float f7925g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Matrix f7926h;

        public d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f7920a = f10;
            this.b = f11;
            this.f7921c = f12;
            this.f7922d = f13;
            this.f7923e = f14;
            this.f7924f = f15;
            this.f7925g = f16;
            this.f7926h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.f7910w.setAlpha(kc.a.b(this.f7920a, this.b, 0.0f, 0.2f, fFloatValue));
            a.this.f7910w.setScaleX(kc.a.a(this.f7921c, this.f7922d, fFloatValue));
            a.this.f7910w.setScaleY(kc.a.a(this.f7923e, this.f7922d, fFloatValue));
            a.this.f7904q = kc.a.a(this.f7924f, this.f7925g, fFloatValue);
            a.this.h(kc.a.a(this.f7924f, this.f7925g, fFloatValue), this.f7926h);
            a.this.f7910w.setImageMatrix(this.f7926h);
        }
    }

    public class e implements TypeEvaluator<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FloatEvaluator f7928a = new FloatEvaluator();

        public e() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f10, Float f11, Float f12) {
            float fFloatValue = this.f7928a.evaluate(f10, (Number) f11, (Number) f12).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    public class f implements ViewTreeObserver.OnPreDrawListener {
        public f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a.this.H();
            return true;
        }
    }

    public class g extends m {
        public g() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        public float a() {
            return 0.0f;
        }
    }

    public class h extends m {
        public h() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        public float a() {
            a aVar = a.this;
            return aVar.f7895h + aVar.f7896i;
        }
    }

    public class i extends m {
        public i() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        public float a() {
            a aVar = a.this;
            return aVar.f7895h + aVar.f7897j;
        }
    }

    public interface j {
        void a();

        void b();
    }

    public interface k {
        void a();

        void b();
    }

    public class l extends m {
        public l() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        public float a() {
            return a.this.f7895h;
        }
    }

    public abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7934a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f7935c;

        public m() {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.g0((int) this.f7935c);
            this.f7934a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            if (!this.f7934a) {
                id.g gVar = a.this.b;
                this.b = gVar == null ? 0.0f : gVar.w();
                this.f7935c = a();
                this.f7934a = true;
            }
            a aVar = a.this;
            float f10 = this.b;
            aVar.g0((int) (f10 + ((this.f7935c - f10) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ m(a aVar, C0128a c0128a) {
            this();
        }
    }

    public a(FloatingActionButton floatingActionButton, hd.b bVar) {
        this.f7910w = floatingActionButton;
        this.f7911x = bVar;
        bd.j jVar = new bd.j();
        this.f7899l = jVar;
        jVar.a(I, k(new i()));
        jVar.a(J, k(new h()));
        jVar.a(K, k(new h()));
        jVar.a(L, k(new h()));
        jVar.a(M, k(new l()));
        jVar.a(N, k(new g()));
        this.f7903p = floatingActionButton.getRotation();
    }

    public void A() {
        throw null;
    }

    public void B() {
        id.g gVar = this.b;
        if (gVar != null) {
            id.h.f(this.f7910w, gVar);
        }
        if (K()) {
            this.f7910w.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }

    public void C() {
        throw null;
    }

    public void D() {
        ViewTreeObserver viewTreeObserver = this.f7910w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.C = null;
        }
    }

    public void E(int[] iArr) {
        throw null;
    }

    public void F(float f10, float f11, float f12) {
        throw null;
    }

    public void G(@NonNull Rect rect) {
        x2.g.h(this.f7892e, "Didn't initialize content background");
        if (!Z()) {
            this.f7911x.b(this.f7892e);
        } else {
            this.f7911x.b(new InsetDrawable(this.f7892e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    public void H() {
        float rotation = this.f7910w.getRotation();
        if (this.f7903p != rotation) {
            this.f7903p = rotation;
            d0();
        }
    }

    public void I() {
        ArrayList<j> arrayList = this.f7909v;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                j jVar = arrayList.get(i10);
                i10++;
                jVar.b();
            }
        }
    }

    public void J() {
        ArrayList<j> arrayList = this.f7909v;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                j jVar = arrayList.get(i10);
                i10++;
                jVar.a();
            }
        }
    }

    public boolean K() {
        throw null;
    }

    public void L(ColorStateList colorStateList) {
        id.g gVar = this.b;
        if (gVar != null) {
            gVar.setTintList(colorStateList);
        }
        ad.a aVar = this.f7891d;
        if (aVar != null) {
            aVar.c(colorStateList);
        }
    }

    public void M(PorterDuff.Mode mode) {
        id.g gVar = this.b;
        if (gVar != null) {
            gVar.setTintMode(mode);
        }
    }

    public final void N(float f10) {
        if (this.f7895h != f10) {
            this.f7895h = f10;
            F(f10, this.f7896i, this.f7897j);
        }
    }

    public void O(boolean z10) {
        this.f7893f = z10;
    }

    public final void P(kc.h hVar) {
        this.f7902o = hVar;
    }

    public final void Q(float f10) {
        if (this.f7896i != f10) {
            this.f7896i = f10;
            F(this.f7895h, f10, this.f7897j);
        }
    }

    public final void R(float f10) {
        this.f7904q = f10;
        Matrix matrix = this.B;
        h(f10, matrix);
        this.f7910w.setImageMatrix(matrix);
    }

    public final void S(int i10) {
        if (this.f7905r != i10) {
            this.f7905r = i10;
            e0();
        }
    }

    public void T(int i10) {
        this.f7898k = i10;
    }

    public final void U(float f10) {
        if (this.f7897j != f10) {
            this.f7897j = f10;
            F(this.f7895h, this.f7896i, f10);
        }
    }

    public void V(ColorStateList colorStateList) {
        Drawable drawable = this.f7890c;
        if (drawable != null) {
            q2.a.o(drawable, gd.b.a(colorStateList));
        }
    }

    public void W(boolean z10) {
        this.f7894g = z10;
        f0();
    }

    public final void X(@NonNull id.k kVar) {
        this.f7889a = kVar;
        id.g gVar = this.b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.f7890c;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(kVar);
        }
        ad.a aVar = this.f7891d;
        if (aVar != null) {
            aVar.f(kVar);
        }
    }

    public final void Y(kc.h hVar) {
        this.f7901n = hVar;
    }

    public boolean Z() {
        throw null;
    }

    public final boolean a0() {
        return o0.R(this.f7910w) && !this.f7910w.isInEditMode();
    }

    public final boolean b0() {
        return !this.f7893f || this.f7910w.getSizeDimension() >= this.f7898k;
    }

    public void c0(k kVar, boolean z10) {
        a aVar;
        AnimatorSet animatorSetJ;
        if (z()) {
            return;
        }
        Animator animator = this.f7900m;
        if (animator != null) {
            animator.cancel();
        }
        int i10 = 0;
        boolean z11 = this.f7901n == null;
        if (!a0()) {
            this.f7910w.b(0, z10);
            this.f7910w.setAlpha(1.0f);
            this.f7910w.setScaleY(1.0f);
            this.f7910w.setScaleX(1.0f);
            R(1.0f);
            if (kVar != null) {
                kVar.a();
                return;
            }
            return;
        }
        if (this.f7910w.getVisibility() != 0) {
            this.f7910w.setAlpha(0.0f);
            this.f7910w.setScaleY(z11 ? 0.4f : 0.0f);
            this.f7910w.setScaleX(z11 ? 0.4f : 0.0f);
            R(z11 ? 0.4f : 0.0f);
        }
        kc.h hVar = this.f7901n;
        if (hVar != null) {
            animatorSetJ = i(hVar, 1.0f, 1.0f, 1.0f);
            aVar = this;
        } else {
            aVar = this;
            animatorSetJ = aVar.j(1.0f, 1.0f, 1.0f, E, F);
        }
        animatorSetJ.addListener(new b(z10, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = aVar.f7907t;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i10 < size) {
                Animator.AnimatorListener animatorListener = arrayList.get(i10);
                i10++;
                animatorSetJ.addListener(animatorListener);
            }
        }
        animatorSetJ.start();
    }

    public void d0() {
        throw null;
    }

    public void e(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f7908u == null) {
            this.f7908u = new ArrayList<>();
        }
        this.f7908u.add(animatorListener);
    }

    public final void e0() {
        R(this.f7904q);
    }

    public void f(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f7907t == null) {
            this.f7907t = new ArrayList<>();
        }
        this.f7907t.add(animatorListener);
    }

    public final void f0() {
        Rect rect = this.f7912y;
        r(rect);
        G(rect);
        this.f7911x.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void g(@NonNull j jVar) {
        if (this.f7909v == null) {
            this.f7909v = new ArrayList<>();
        }
        this.f7909v.add(jVar);
    }

    public void g0(float f10) {
        id.g gVar = this.b;
        if (gVar != null) {
            gVar.Z(f10);
        }
    }

    public final void h(float f10, @NonNull Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f7910w.getDrawable();
        if (drawable == null || this.f7905r == 0) {
            return;
        }
        RectF rectF = this.f7913z;
        RectF rectF2 = this.A;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.f7905r;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f7905r;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    public final void h0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    @NonNull
    public final AnimatorSet i(@NonNull kc.h hVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f7910w, (Property<FloatingActionButton, Float>) View.ALPHA, f10);
        hVar.e("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f7910w, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        hVar.e("scale").a(objectAnimatorOfFloat2);
        h0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f7910w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        hVar.e("scale").a(objectAnimatorOfFloat3);
        h0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        h(f12, this.B);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f7910w, new kc.f(), new c(), new Matrix(this.B));
        hVar.e("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        kc.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet j(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.f7910w.getAlpha(), f10, this.f7910w.getScaleX(), f11, this.f7910w.getScaleY(), this.f7904q, f12, new Matrix(this.B)));
        arrayList.add(valueAnimatorOfFloat);
        kc.b.a(animatorSet, arrayList);
        animatorSet.setDuration(dd.h.f(this.f7910w.getContext(), i10, this.f7910w.getContext().getResources().getInteger(jc.g.b)));
        animatorSet.setInterpolator(dd.h.g(this.f7910w.getContext(), i11, kc.a.b));
        return animatorSet;
    }

    @NonNull
    public final ValueAnimator k(@NonNull m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final Drawable l() {
        return this.f7892e;
    }

    public float m() {
        throw null;
    }

    public boolean n() {
        return this.f7893f;
    }

    public final kc.h o() {
        return this.f7902o;
    }

    public float p() {
        return this.f7896i;
    }

    @NonNull
    public final ViewTreeObserver.OnPreDrawListener q() {
        if (this.C == null) {
            this.C = new f();
        }
        return this.C;
    }

    public void r(@NonNull Rect rect) {
        int iV = v();
        float fM = this.f7894g ? m() + this.f7897j : 0.0f;
        int iMax = Math.max(iV, (int) Math.ceil(fM));
        int iMax2 = Math.max(iV, (int) Math.ceil(fM * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public float s() {
        return this.f7897j;
    }

    public final id.k t() {
        return this.f7889a;
    }

    public final kc.h u() {
        return this.f7901n;
    }

    public int v() {
        if (this.f7893f) {
            return Math.max((this.f7898k - this.f7910w.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    public void w(k kVar, boolean z10) {
        a aVar;
        AnimatorSet animatorSetJ;
        if (y()) {
            return;
        }
        Animator animator = this.f7900m;
        if (animator != null) {
            animator.cancel();
        }
        if (!a0()) {
            this.f7910w.b(z10 ? 8 : 4, z10);
            if (kVar != null) {
                kVar.b();
                return;
            }
            return;
        }
        kc.h hVar = this.f7902o;
        if (hVar != null) {
            animatorSetJ = i(hVar, 0.0f, 0.0f, 0.0f);
            aVar = this;
        } else {
            aVar = this;
            animatorSetJ = aVar.j(0.0f, 0.4f, 0.4f, G, H);
        }
        animatorSetJ.addListener(new C0128a(z10, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = aVar.f7908u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Animator.AnimatorListener animatorListener = arrayList.get(i10);
                i10++;
                animatorSetJ.addListener(animatorListener);
            }
        }
        animatorSetJ.start();
    }

    public void x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        throw null;
    }

    public boolean y() {
        if (this.f7910w.getVisibility() == 0) {
            return this.f7906s == 1;
        }
        return this.f7906s != 2;
    }

    public boolean z() {
        if (this.f7910w.getVisibility() != 0) {
            return this.f7906s == 2;
        }
        return this.f7906s != 1;
    }
}
