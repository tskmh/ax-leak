package u7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import g7.i;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f33269a;
    public final T b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f33270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f33271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f33272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f33273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f33274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f33275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f33276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f33277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f33278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f33279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33280m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f33281n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f33282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f33283p;

    public a(i iVar, T t8, T t10, Interpolator interpolator, float f10, Float f11) {
        this.f33276i = -3987645.8f;
        this.f33277j = -3987645.8f;
        this.f33278k = 784923401;
        this.f33279l = 784923401;
        this.f33280m = Float.MIN_VALUE;
        this.f33281n = Float.MIN_VALUE;
        this.f33282o = null;
        this.f33283p = null;
        this.f33269a = iVar;
        this.b = t8;
        this.f33270c = t10;
        this.f33271d = interpolator;
        this.f33272e = null;
        this.f33273f = null;
        this.f33274g = f10;
        this.f33275h = f11;
    }

    public boolean a(float f10) {
        return f10 >= f() && f10 < c();
    }

    public a<T> b(T t8, T t10) {
        return new a<>(t8, t10);
    }

    public float c() {
        if (this.f33269a == null) {
            return 1.0f;
        }
        if (this.f33281n == Float.MIN_VALUE) {
            if (this.f33275h == null) {
                this.f33281n = 1.0f;
            } else {
                float f10 = f();
                this.f33281n = (float) (((double) f10) + (((double) (this.f33275h.floatValue() - this.f33274g)) / ((double) this.f33269a.e())));
            }
        }
        return this.f33281n;
    }

    public float d() {
        if (this.f33277j == -3987645.8f) {
            this.f33277j = ((Float) this.f33270c).floatValue();
        }
        return this.f33277j;
    }

    public int e() {
        if (this.f33279l == 784923401) {
            this.f33279l = ((Integer) this.f33270c).intValue();
        }
        return this.f33279l;
    }

    public float f() {
        i iVar = this.f33269a;
        if (iVar == null) {
            return 0.0f;
        }
        if (this.f33280m == Float.MIN_VALUE) {
            this.f33280m = (this.f33274g - iVar.p()) / this.f33269a.e();
        }
        return this.f33280m;
    }

    public float g() {
        if (this.f33276i == -3987645.8f) {
            this.f33276i = ((Float) this.b).floatValue();
        }
        return this.f33276i;
    }

    public int h() {
        if (this.f33278k == 784923401) {
            this.f33278k = ((Integer) this.b).intValue();
        }
        return this.f33278k;
    }

    public boolean i() {
        return this.f33271d == null && this.f33272e == null && this.f33273f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.b + ", endValue=" + this.f33270c + ", startFrame=" + this.f33274g + ", endFrame=" + this.f33275h + ", interpolator=" + this.f33271d + '}';
    }

    public a(i iVar, T t8, T t10, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.f33276i = -3987645.8f;
        this.f33277j = -3987645.8f;
        this.f33278k = 784923401;
        this.f33279l = 784923401;
        this.f33280m = Float.MIN_VALUE;
        this.f33281n = Float.MIN_VALUE;
        this.f33282o = null;
        this.f33283p = null;
        this.f33269a = iVar;
        this.b = t8;
        this.f33270c = t10;
        this.f33271d = null;
        this.f33272e = interpolator;
        this.f33273f = interpolator2;
        this.f33274g = f10;
        this.f33275h = f11;
    }

    public a(i iVar, T t8, T t10, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f33276i = -3987645.8f;
        this.f33277j = -3987645.8f;
        this.f33278k = 784923401;
        this.f33279l = 784923401;
        this.f33280m = Float.MIN_VALUE;
        this.f33281n = Float.MIN_VALUE;
        this.f33282o = null;
        this.f33283p = null;
        this.f33269a = iVar;
        this.b = t8;
        this.f33270c = t10;
        this.f33271d = interpolator;
        this.f33272e = interpolator2;
        this.f33273f = interpolator3;
        this.f33274g = f10;
        this.f33275h = f11;
    }

    public a(T t8) {
        this.f33276i = -3987645.8f;
        this.f33277j = -3987645.8f;
        this.f33278k = 784923401;
        this.f33279l = 784923401;
        this.f33280m = Float.MIN_VALUE;
        this.f33281n = Float.MIN_VALUE;
        this.f33282o = null;
        this.f33283p = null;
        this.f33269a = null;
        this.b = t8;
        this.f33270c = t8;
        this.f33271d = null;
        this.f33272e = null;
        this.f33273f = null;
        this.f33274g = Float.MIN_VALUE;
        this.f33275h = Float.valueOf(Float.MAX_VALUE);
    }

    public a(T t8, T t10) {
        this.f33276i = -3987645.8f;
        this.f33277j = -3987645.8f;
        this.f33278k = 784923401;
        this.f33279l = 784923401;
        this.f33280m = Float.MIN_VALUE;
        this.f33281n = Float.MIN_VALUE;
        this.f33282o = null;
        this.f33283p = null;
        this.f33269a = null;
        this.b = t8;
        this.f33270c = t10;
        this.f33271d = null;
        this.f33272e = null;
        this.f33273f = null;
        this.f33274g = Float.MIN_VALUE;
        this.f33275h = Float.valueOf(Float.MAX_VALUE);
    }
}
