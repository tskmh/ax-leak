package nh;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import bh.t0;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f25630a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f25631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f25632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f25633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25638j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25639k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25640l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25641m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25642n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f25643o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f25644p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f25645q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f25646r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f25647s = 60;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f25648t = 10;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f25649u = 12105912;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f25650v = 3500;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f25651w = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f25652x = 50.0f;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            f.this.f25632d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            f.this.f25630a.invalidate();
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            f.this.f25636h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            f.this.f25636h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            f.this.f25630a.invalidate();
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            f.this.f25642n = false;
            f.this.h();
        }
    }

    public f(View view, AttributeSet attributeSet) {
        this.f25630a = null;
        if (view != null) {
            this.f25630a = view;
            if (attributeSet == null) {
                this.f25632d = 50.0f;
                this.f25633e = 50.0f;
                this.f25637i = 3500;
                this.f25638j = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
                this.f25634f = 60;
                this.f25635g = 10;
                this.f25639k = 12105912;
                this.f25641m = 12105912;
                return;
            }
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, t0.B0);
            float f10 = typedArrayObtainStyledAttributes.getFloat(t0.I0, 50.0f);
            this.f25632d = f10;
            this.f25633e = f10;
            this.f25637i = typedArrayObtainStyledAttributes.getInt(t0.E0, 3500);
            this.f25638j = typedArrayObtainStyledAttributes.getInt(t0.F0, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            this.f25634f = typedArrayObtainStyledAttributes.getInt(t0.G0, 60);
            this.f25635g = typedArrayObtainStyledAttributes.getInt(t0.C0, 10);
            this.f25639k = typedArrayObtainStyledAttributes.getColor(t0.H0, 12105912);
            this.f25641m = typedArrayObtainStyledAttributes.getColor(t0.D0, 12105912);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean f() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3 = this.f25643o;
        return valueAnimator3 != null && valueAnimator3.isRunning() && (valueAnimator = this.f25644p) != null && valueAnimator.isRunning() && (valueAnimator2 = this.f25645q) != null && valueAnimator2.isRunning();
    }

    public final float g(int i10, int i11) {
        int i12;
        int i13;
        Rect rect = this.f25646r;
        if (rect != null) {
            int i14 = rect.left;
            int i15 = i10 - i14;
            int i16 = rect.right;
            i12 = i15 > i16 - i10 ? i10 - i14 : i16 - i10;
            int i17 = rect.top;
            int i18 = i11 - i17;
            int i19 = rect.bottom;
            i13 = i18 > i19 - i11 ? i11 - i17 : i19 - i11;
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (i13 > i12) {
            i12 = i13;
        }
        return i12 + 300.0f;
    }

    public final void h() {
        ValueAnimator valueAnimator = this.f25643o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f25643o.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.f25644p;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f25644p.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f25645q;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.f25645q.removeAllListeners();
        }
    }

    public void i(Canvas canvas) {
        if (this.f25642n) {
            Paint paint = new Paint(1);
            paint.setColor(this.f25640l);
            paint.setAlpha(this.f25636h);
            canvas.drawCircle(this.b, this.f25631c, this.f25632d, paint);
        }
    }

    public final void j() {
        if (f()) {
            h();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f25636h, 0);
        this.f25644p = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new c());
        this.f25644p.addListener(new d());
        this.f25644p.setDuration(this.f25638j);
        this.f25644p.setInterpolator(new DecelerateInterpolator());
        this.f25644p.start();
    }

    public final boolean k(int i10, int i11) {
        int[] iArr = new int[2];
        this.f25630a.getLocationInWindow(iArr);
        int i12 = iArr[0];
        int i13 = iArr[1];
        return i10 >= i12 && i10 <= i12 + this.f25630a.getWidth() && i11 >= i13 && i11 <= i13 + this.f25630a.getHeight();
    }

    public void l(MotionEvent motionEvent) {
        if (this.f25646r == null) {
            Rect rect = new Rect();
            this.f25646r = rect;
            this.f25630a.getDrawingRect(rect);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f25642n = true;
            this.b = motionEvent.getX();
            this.f25631c = motionEvent.getY();
            m();
            return;
        }
        if (action == 1) {
            j();
            return;
        }
        if (action != 2) {
            if (action != 3) {
                return;
            }
            j();
        } else {
            if (k((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                return;
            }
            j();
        }
    }

    public final void m() {
        if (f()) {
            h();
        }
        float f10 = this.f25633e;
        this.f25632d = f10;
        this.f25636h = this.f25634f;
        this.f25640l = this.f25639k;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, g((int) this.b, (int) this.f25631c));
        this.f25643o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new a());
        this.f25643o.setDuration(this.f25637i);
        this.f25643o.setInterpolator(new h4.c());
        this.f25643o.start();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f25636h, this.f25635g);
        this.f25644p = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new b());
        this.f25644p.setDuration(this.f25637i);
        this.f25644p.setInterpolator(new h4.a());
        this.f25644p.start();
    }
}
