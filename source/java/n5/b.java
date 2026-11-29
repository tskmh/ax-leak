package n5;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import x2.g;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Interpolator f25380g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Interpolator f25381h = new h4.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f25382i = {ViewCompat.MEASURED_STATE_MASK};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f25383a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Resources f25384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Animator f25385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f25386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25387f;

    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f25388a;

        public a(c cVar) {
            this.f25388a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f25388a);
            b.this.b(fFloatValue, this.f25388a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: n5.b$b, reason: collision with other inner class name */
    public class C0495b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f25389a;

        public C0495b(c cVar) {
            this.f25389a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f25389a, true);
            this.f25389a.A();
            this.f25389a.l();
            b bVar = b.this;
            if (!bVar.f25387f) {
                bVar.f25386e += 1.0f;
                return;
            }
            bVar.f25387f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f25389a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f25386e = 0.0f;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f25390a = new RectF();
        public final Paint b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Paint f25391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Paint f25392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f25393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f25394f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f25395g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f25396h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f25397i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f25398j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f25399k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f25400l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f25401m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f25402n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Path f25403o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f25404p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f25405q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f25406r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f25407s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f25408t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f25409u;

        public c() {
            Paint paint = new Paint();
            this.b = paint;
            Paint paint2 = new Paint();
            this.f25391c = paint2;
            Paint paint3 = new Paint();
            this.f25392d = paint3;
            this.f25393e = 0.0f;
            this.f25394f = 0.0f;
            this.f25395g = 0.0f;
            this.f25396h = 5.0f;
            this.f25404p = 1.0f;
            this.f25408t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public void A() {
            this.f25399k = this.f25393e;
            this.f25400l = this.f25394f;
            this.f25401m = this.f25395g;
        }

        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f25390a;
            float f10 = this.f25405q;
            float fMin = (this.f25396h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f25406r * this.f25404p) / 2.0f, this.f25396h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f25393e;
            float f12 = this.f25395g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f25394f + f12) * 360.0f) - f13;
            this.b.setColor(this.f25409u);
            this.b.setAlpha(this.f25408t);
            float f15 = this.f25396h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f25392d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.b);
            b(canvas, f13, f14, rectF);
        }

        public void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f25402n) {
                Path path = this.f25403o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f25403o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f25406r * this.f25404p) / 2.0f;
                this.f25403o.moveTo(0.0f, 0.0f);
                this.f25403o.lineTo(this.f25406r * this.f25404p, 0.0f);
                Path path3 = this.f25403o;
                float f13 = this.f25406r;
                float f14 = this.f25404p;
                path3.lineTo((f13 * f14) / 2.0f, this.f25407s * f14);
                this.f25403o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f25396h / 2.0f));
                this.f25403o.close();
                this.f25391c.setColor(this.f25409u);
                this.f25391c.setAlpha(this.f25408t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f25403o, this.f25391c);
                canvas.restore();
            }
        }

        public int c() {
            return this.f25408t;
        }

        public float d() {
            return this.f25394f;
        }

        public int e() {
            return this.f25397i[f()];
        }

        public int f() {
            return (this.f25398j + 1) % this.f25397i.length;
        }

        public float g() {
            return this.f25393e;
        }

        public int h() {
            return this.f25397i[this.f25398j];
        }

        public float i() {
            return this.f25400l;
        }

        public float j() {
            return this.f25401m;
        }

        public float k() {
            return this.f25399k;
        }

        public void l() {
            t(f());
        }

        public void m() {
            this.f25399k = 0.0f;
            this.f25400l = 0.0f;
            this.f25401m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        public void n(int i10) {
            this.f25408t = i10;
        }

        public void o(float f10, float f11) {
            this.f25406r = (int) f10;
            this.f25407s = (int) f11;
        }

        public void p(float f10) {
            if (f10 != this.f25404p) {
                this.f25404p = f10;
            }
        }

        public void q(float f10) {
            this.f25405q = f10;
        }

        public void r(int i10) {
            this.f25409u = i10;
        }

        public void s(ColorFilter colorFilter) {
            this.b.setColorFilter(colorFilter);
        }

        public void t(int i10) {
            this.f25398j = i10;
            this.f25409u = this.f25397i[i10];
        }

        public void u(int[] iArr) {
            this.f25397i = iArr;
            t(0);
        }

        public void v(float f10) {
            this.f25394f = f10;
        }

        public void w(float f10) {
            this.f25395g = f10;
        }

        public void x(boolean z10) {
            if (this.f25402n != z10) {
                this.f25402n = z10;
            }
        }

        public void y(float f10) {
            this.f25393e = f10;
        }

        public void z(float f10) {
            this.f25396h = f10;
            this.b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f25384c = ((Context) g.g(context)).getResources();
        c cVar = new c();
        this.f25383a = cVar;
        cVar.u(f25382i);
        k(2.5f);
        m();
    }

    public final void a(float f10, c cVar) {
        n(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f10));
    }

    public void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f25387f) {
            a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fJ = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (f25381h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - f25381h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f11 = fJ + (0.20999998f * f10);
            float f12 = (f10 + this.f25386e) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f11);
            h(f12);
        }
    }

    public final int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) ((((i11 >> 24) & 255) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & 255) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & 255) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & 255) - i15))));
    }

    public void d(boolean z10) {
        this.f25383a.x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f25383a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f25383a.p(f10);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f25383a.u(iArr);
        this.f25383a.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f25383a.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f25383a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final void h(float f10) {
        this.b = f10;
    }

    public final void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f25383a;
        float f14 = this.f25384c.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f25385d.isRunning();
    }

    public void j(float f10, float f11) {
        this.f25383a.y(f10);
        this.f25383a.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f25383a.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        if (i10 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    public final void m() {
        c cVar = this.f25383a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f25380g);
        valueAnimatorOfFloat.addListener(new C0495b(cVar));
        this.f25385d = valueAnimatorOfFloat;
    }

    public void n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.r(c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f25383a.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f25383a.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f25385d.cancel();
        this.f25383a.A();
        if (this.f25383a.d() != this.f25383a.g()) {
            this.f25387f = true;
            this.f25385d.setDuration(666L);
            this.f25385d.start();
        } else {
            this.f25383a.t(0);
            this.f25383a.m();
            this.f25385d.setDuration(1332L);
            this.f25385d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f25385d.cancel();
        h(0.0f);
        this.f25383a.x(false);
        this.f25383a.t(0);
        this.f25383a.m();
        invalidateSelf();
    }
}
