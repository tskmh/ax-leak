package ed;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class d extends i<ObjectAnimator> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f13368k = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f13369l = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f13370m = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Property<d, Float> f13371n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Property<d, Float> f13372o = new C0259d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObjectAnimator f13373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f13374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h4.b f13375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ed.b f13376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f13379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q5.b f13380j;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            d dVar = d.this;
            dVar.f13377g = (dVar.f13377g + 4) % d.this.f13376f.f13359c.length;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            d.this.a();
            d dVar = d.this;
            q5.b bVar = dVar.f13380j;
            if (bVar != null) {
                bVar.b(dVar.f13412a);
            }
        }
    }

    public class c extends Property<d, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(d dVar) {
            return Float.valueOf(dVar.o());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(d dVar, Float f10) {
            dVar.t(f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: ed.d$d, reason: collision with other inner class name */
    public class C0259d extends Property<d, Float> {
        public C0259d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(d dVar) {
            return Float.valueOf(dVar.p());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(d dVar, Float f10) {
            dVar.u(f10.floatValue());
        }
    }

    public d(@NonNull e eVar) {
        super(1);
        this.f13377g = 0;
        this.f13380j = null;
        this.f13376f = eVar;
        this.f13375e = new h4.b();
    }

    @Override // ed.i
    public void a() {
        ObjectAnimator objectAnimator = this.f13373c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // ed.i
    public void c() {
        s();
    }

    @Override // ed.i
    public void d(@NonNull q5.b bVar) {
        this.f13380j = bVar;
    }

    @Override // ed.i
    public void f() {
        ObjectAnimator objectAnimator = this.f13374d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f13412a.isVisible()) {
            this.f13374d.start();
        } else {
            a();
        }
    }

    @Override // ed.i
    public void g() {
        q();
        s();
        this.f13373c.start();
    }

    @Override // ed.i
    public void h() {
        this.f13380j = null;
    }

    public final float o() {
        return this.f13378h;
    }

    public final float p() {
        return this.f13379i;
    }

    public final void q() {
        if (this.f13373c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f13371n, 0.0f, 1.0f);
            this.f13373c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.f13373c.setInterpolator(null);
            this.f13373c.setRepeatCount(-1);
            this.f13373c.addListener(new a());
        }
        if (this.f13374d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f13372o, 0.0f, 1.0f);
            this.f13374d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f13374d.setInterpolator(this.f13375e);
            this.f13374d.addListener(new b());
        }
    }

    public final void r(int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            float fB = b(i10, f13370m[i11], 333);
            if (fB >= 0.0f && fB <= 1.0f) {
                int i12 = i11 + this.f13377g;
                int[] iArr = this.f13376f.f13359c;
                int length = i12 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int i13 = iArr[length];
                int i14 = iArr[length2];
                this.b.get(0).f13410c = kc.c.b().evaluate(this.f13375e.getInterpolation(fB), Integer.valueOf(i13), Integer.valueOf(i14)).intValue();
                return;
            }
        }
    }

    public void s() {
        this.f13377g = 0;
        this.b.get(0).f13410c = this.f13376f.f13359c[0];
        this.f13379i = 0.0f;
    }

    public void t(float f10) {
        this.f13378h = f10;
        int i10 = (int) (f10 * 5400.0f);
        v(i10);
        r(i10);
        this.f13412a.invalidateSelf();
    }

    public final void u(float f10) {
        this.f13379i = f10;
    }

    public final void v(int i10) {
        h.a aVar = this.b.get(0);
        float f10 = this.f13378h;
        aVar.f13409a = (f10 * 1520.0f) - 20.0f;
        aVar.b = f10 * 1520.0f;
        for (int i11 = 0; i11 < 4; i11++) {
            aVar.b += this.f13375e.getInterpolation(b(i10, f13368k[i11], 667)) * 250.0f;
            aVar.f13409a += this.f13375e.getInterpolation(b(i10, f13369l[i11], 667)) * 250.0f;
        }
        float f11 = aVar.f13409a;
        float f12 = aVar.b;
        aVar.f13409a = (f11 + ((f12 - f11) * this.f13379i)) / 360.0f;
        aVar.b = f12 / 360.0f;
    }
}
