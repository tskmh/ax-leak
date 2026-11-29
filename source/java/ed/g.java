package ed;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class g extends Drawable implements Animatable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Property<g, Float> f13392o = new c(Float.class, "growFraction");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13393a;
    public final ed.b b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f13395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f13396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<q5.b> f13400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q5.b f13401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f13402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f13403l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13405n;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f13404m = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ed.a f13394c = new ed.a();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            g.this.f();
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            g.super.setVisible(false, false);
            g.this.e();
        }
    }

    public class c extends Property<g, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(g gVar) {
            return Float.valueOf(gVar.h());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(g gVar, Float f10) {
            gVar.n(f10.floatValue());
        }
    }

    public g(@NonNull Context context, @NonNull ed.b bVar) {
        this.f13393a = context;
        this.b = bVar;
        setAlpha(255);
    }

    public final void d(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f13402k;
        this.f13402k = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f13402k = z10;
    }

    public final void e() {
        q5.b bVar = this.f13401j;
        if (bVar != null) {
            bVar.b(this);
        }
        List<q5.b> list = this.f13400i;
        if (list == null || this.f13402k) {
            return;
        }
        Iterator<q5.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    public final void f() {
        q5.b bVar = this.f13401j;
        if (bVar != null) {
            bVar.c(this);
        }
        List<q5.b> list = this.f13400i;
        if (list == null || this.f13402k) {
            return;
        }
        Iterator<q5.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().c(this);
        }
    }

    public final void g(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f13402k;
        this.f13402k = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f13402k = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f13405n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float h() {
        if (this.b.b() || this.b.a()) {
            return (this.f13398g || this.f13397f) ? this.f13399h : this.f13403l;
        }
        return 1.0f;
    }

    public boolean i() {
        return q(false, false, false);
    }

    public boolean isRunning() {
        return k() || j();
    }

    public boolean j() {
        ValueAnimator valueAnimator = this.f13396e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f13398g;
    }

    public boolean k() {
        ValueAnimator valueAnimator = this.f13395d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f13397f;
    }

    public final void l() {
        if (this.f13395d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f13392o, 0.0f, 1.0f);
            this.f13395d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f13395d.setInterpolator(kc.a.b);
            p(this.f13395d);
        }
        if (this.f13396e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f13392o, 1.0f, 0.0f);
            this.f13396e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f13396e.setInterpolator(kc.a.b);
            o(this.f13396e);
        }
    }

    public void m(@NonNull q5.b bVar) {
        if (this.f13400i == null) {
            this.f13400i = new ArrayList();
        }
        if (this.f13400i.contains(bVar)) {
            return;
        }
        this.f13400i.add(bVar);
    }

    public void n(float f10) {
        if (this.f13403l != f10) {
            this.f13403l = f10;
            invalidateSelf();
        }
    }

    public final void o(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f13396e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f13396e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    public final void p(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f13395d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f13395d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    public boolean q(boolean z10, boolean z11, boolean z12) {
        return r(z10, z11, z12 && this.f13394c.a(this.f13393a.getContentResolver()) > 0.0f);
    }

    public boolean r(boolean z10, boolean z11, boolean z12) {
        l();
        if (!isVisible() && !z10) {
            return false;
        }
        ValueAnimator valueAnimator = z10 ? this.f13395d : this.f13396e;
        ValueAnimator valueAnimator2 = z10 ? this.f13396e : this.f13395d;
        if (!z12) {
            if (valueAnimator2.isRunning()) {
                d(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                g(valueAnimator);
            }
            return super.setVisible(z10, false);
        }
        if (valueAnimator.isRunning()) {
            return false;
        }
        boolean z13 = !z10 || super.setVisible(z10, false);
        if (!(z10 ? this.b.b() : this.b.a())) {
            g(valueAnimator);
            return z13;
        }
        if (z11 || !valueAnimator.isPaused()) {
            valueAnimator.start();
            return z13;
        }
        valueAnimator.resume();
        return z13;
    }

    public boolean s(@NonNull q5.b bVar) {
        List<q5.b> list = this.f13400i;
        if (list == null || !list.contains(bVar)) {
            return false;
        }
        this.f13400i.remove(bVar);
        if (!this.f13400i.isEmpty()) {
            return true;
        }
        this.f13400i = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f13405n = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13404m.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return q(z10, z11, true);
    }

    public void start() {
        r(true, true, false);
    }

    public void stop() {
        r(false, true, false);
    }
}
