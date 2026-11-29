package md;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class f extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f23167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f23168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f23169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View.OnClickListener f23170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View.OnFocusChangeListener f23171k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f23172l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f23173m;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.b.a0(true);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.b.a0(false);
        }
    }

    public f(@NonNull com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.f23170j = new View.OnClickListener() { // from class: md.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.v(this.f23160a, view);
            }
        };
        this.f23171k = new View.OnFocusChangeListener() { // from class: md.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                f fVar = this.f23161a;
                fVar.A(fVar.E());
            }
        };
        this.f23165e = dd.h.f(aVar.getContext(), jc.b.L, 100);
        this.f23166f = dd.h.f(aVar.getContext(), jc.b.L, 150);
        this.f23167g = dd.h.g(aVar.getContext(), jc.b.Q, kc.a.f21358a);
        this.f23168h = dd.h.g(aVar.getContext(), jc.b.P, kc.a.f21360d);
    }

    public static /* synthetic */ void v(f fVar, View view) {
        EditText editText = fVar.f23169i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        fVar.r();
    }

    public static /* synthetic */ void x(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        fVar.f23203d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        fVar.f23203d.setScaleX(fFloatValue);
        fVar.f23203d.setScaleY(fFloatValue);
    }

    public final void A(boolean z10) {
        boolean z11 = this.b.F() == z10;
        if (z10 && !this.f23172l.isRunning()) {
            this.f23173m.cancel();
            this.f23172l.start();
            if (z11) {
                this.f23172l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f23172l.cancel();
        this.f23173m.start();
        if (z11) {
            this.f23173m.end();
        }
    }

    public final ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f23167g);
        valueAnimatorOfFloat.setDuration(this.f23165e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: md.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.x(this.f23162a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f23168h);
        valueAnimatorOfFloat.setDuration(this.f23166f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: md.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.y(this.f23164a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    public final void D() {
        ValueAnimator valueAnimatorC = C();
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f23172l = animatorSet;
        animatorSet.playTogether(valueAnimatorC, valueAnimatorB);
        this.f23172l.addListener(new a());
        ValueAnimator valueAnimatorB2 = B(1.0f, 0.0f);
        this.f23173m = valueAnimatorB2;
        valueAnimatorB2.addListener(new b());
    }

    public final boolean E() {
        EditText editText = this.f23169i;
        if (editText != null) {
            return (editText.hasFocus() || this.f23203d.hasFocus()) && this.f23169i.getText().length() > 0;
        }
        return false;
    }

    @Override // md.r
    public void a(@NonNull Editable editable) {
        if (this.b.w() != null) {
            return;
        }
        A(E());
    }

    @Override // md.r
    public int c() {
        return jc.i.f20455e;
    }

    @Override // md.r
    public int d() {
        return jc.e.f20401l;
    }

    @Override // md.r
    public View.OnFocusChangeListener e() {
        return this.f23171k;
    }

    @Override // md.r
    public View.OnClickListener f() {
        return this.f23170j;
    }

    @Override // md.r
    public View.OnFocusChangeListener g() {
        return this.f23171k;
    }

    @Override // md.r
    public void n(EditText editText) {
        this.f23169i = editText;
        this.f23201a.setEndIconVisible(E());
    }

    @Override // md.r
    public void q(boolean z10) {
        if (this.b.w() == null) {
            return;
        }
        A(z10);
    }

    @Override // md.r
    public void s() {
        D();
    }

    @Override // md.r
    public void u() {
        EditText editText = this.f23169i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: md.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23163a.A(true);
                }
            });
        }
    }
}
