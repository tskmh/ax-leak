package d3;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.o0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f11791r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f11793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f11794d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11798h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11803m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11804n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11805o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11806p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11807q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0211a f11792a = new C0211a();
    public final Interpolator b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f11795e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f11796f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f11799i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f11800j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f11801k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: d3.a$a, reason: collision with other inner class name */
    public static class C0211a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11808a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f11809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f11810d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f11816j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f11817k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f11811e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f11815i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f11812f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11813g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f11814h = 0;

        public void a() {
            if (this.f11812f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f11812f;
            this.f11812f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fG;
            this.f11813g = (int) (this.f11809c * f10);
            this.f11814h = (int) (f10 * this.f11810d);
        }

        public int b() {
            return this.f11813g;
        }

        public int c() {
            return this.f11814h;
        }

        public int d() {
            float f10 = this.f11809c;
            return (int) (f10 / Math.abs(f10));
        }

        public final float e(long j10) {
            long j11 = this.f11811e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f11815i;
            if (j12 < 0 || j10 < j12) {
                return a.e((j10 - j11) / this.f11808a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f11816j;
            return (1.0f - f10) + (f10 * a.e((j10 - j12) / this.f11817k, 0.0f, 1.0f));
        }

        public int f() {
            float f10 = this.f11810d;
            return (int) (f10 / Math.abs(f10));
        }

        public final float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public boolean h() {
            return this.f11815i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f11815i + ((long) this.f11817k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f11817k = a.f((int) (jCurrentAnimationTimeMillis - this.f11811e), 0, this.b);
            this.f11816j = e(jCurrentAnimationTimeMillis);
            this.f11815i = jCurrentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.b = i10;
        }

        public void k(int i10) {
            this.f11808a = i10;
        }

        public void l(float f10, float f11) {
            this.f11809c = f10;
            this.f11810d = f11;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f11811e = jCurrentAnimationTimeMillis;
            this.f11815i = -1L;
            this.f11812f = jCurrentAnimationTimeMillis;
            this.f11816j = 0.5f;
            this.f11813g = 0;
            this.f11814h = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f11805o) {
                if (aVar.f11803m) {
                    aVar.f11803m = false;
                    aVar.f11792a.m();
                }
                C0211a c0211a = a.this.f11792a;
                if (c0211a.h() || !a.this.u()) {
                    a.this.f11805o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f11804n) {
                    aVar2.f11804n = false;
                    aVar2.c();
                }
                c0211a.a();
                a.this.j(c0211a.b(), c0211a.c());
                o0.e0(a.this.f11793c, this);
            }
        }
    }

    public a(View view) {
        this.f11793c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f11791r);
        r(500);
        q(500);
    }

    public static float e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    public static int f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    public void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f11793c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final float d(int i10, float f10, float f11, float f12) {
        float fH = h(this.f11795e[i10], f11, this.f11796f[i10], f10);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f11799i[i10];
        float f14 = this.f11800j[i10];
        float f15 = this.f11801k[i10];
        float f16 = f13 * f12;
        return fH > 0.0f ? e(fH * f16, f14, f15) : -e((-fH) * f16, f14, f15);
    }

    public final float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f11797g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f11805o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    public final float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fE = e(f10 * f11, 0.0f, f12);
        float fG = g(f11 - f13, fE) - g(f13, fE);
        if (fG < 0.0f) {
            interpolation = -this.b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    public final void i() {
        if (this.f11803m) {
            this.f11805o = false;
        } else {
            this.f11792a.i();
        }
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f11798h = i10;
        return this;
    }

    public a l(int i10) {
        this.f11797g = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f11806p && !z10) {
            i();
        }
        this.f11806p = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f11796f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f11801k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f11806p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i();
                }
            }
            return !this.f11807q && this.f11805o;
        }
        this.f11804n = true;
        this.f11802l = false;
        this.f11792a.l(d(0, motionEvent.getX(), view.getWidth(), this.f11793c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f11793c.getHeight()));
        if (!this.f11805o && u()) {
            v();
        }
        if (this.f11807q) {
        }
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f11800j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f11792a.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f11792a.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f11795e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f11799i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public boolean u() {
        C0211a c0211a = this.f11792a;
        int iF = c0211a.f();
        int iD = c0211a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }

    public final void v() {
        int i10;
        if (this.f11794d == null) {
            this.f11794d = new b();
        }
        this.f11805o = true;
        this.f11803m = true;
        if (this.f11802l || (i10 = this.f11798h) <= 0) {
            this.f11794d.run();
        } else {
            o0.f0(this.f11793c, this.f11794d, i10);
        }
        this.f11802l = true;
    }
}
