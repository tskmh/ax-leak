package t7;

import android.view.Choreographer;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class h extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g7.i f32196l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f32188d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32189e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f32190f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32191g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32192h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32193i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32194j = -2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32195k = 2.1474836E9f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32197m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f32198n = false;

    public void B() {
        if (isRunning()) {
            D(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void C() {
        D(true);
    }

    public void D(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f32197m = false;
        }
    }

    public void F() {
        this.f32197m = true;
        B();
        this.f32190f = 0L;
        if (x() && r() == u()) {
            J(t());
        } else if (!x() && r() == t()) {
            J(u());
        }
        f();
    }

    public void G() {
        R(-v());
    }

    public void H(g7.i iVar) {
        boolean z10 = this.f32196l == null;
        this.f32196l = iVar;
        if (z10) {
            O(Math.max(this.f32194j, iVar.p()), Math.min(this.f32195k, iVar.f()));
        } else {
            O((int) iVar.p(), (int) iVar.f());
        }
        float f10 = this.f32192h;
        this.f32192h = 0.0f;
        this.f32191g = 0.0f;
        J((int) f10);
        k();
    }

    public void J(float f10) {
        if (this.f32191g == f10) {
            return;
        }
        float fB = j.b(f10, u(), t());
        this.f32191g = fB;
        if (this.f32198n) {
            fB = (float) Math.floor(fB);
        }
        this.f32192h = fB;
        this.f32190f = 0L;
        k();
    }

    public void M(float f10) {
        O(this.f32194j, f10);
    }

    public void O(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        g7.i iVar = this.f32196l;
        float fP = iVar == null ? -3.4028235E38f : iVar.p();
        g7.i iVar2 = this.f32196l;
        float f12 = iVar2 == null ? Float.MAX_VALUE : iVar2.f();
        float fB = j.b(f10, fP, f12);
        float fB2 = j.b(f11, fP, f12);
        if (fB == this.f32194j && fB2 == this.f32195k) {
            return;
        }
        this.f32194j = fB;
        this.f32195k = fB2;
        J((int) j.b(this.f32192h, fB, fB2));
    }

    public void P(int i10) {
        O(i10, (int) this.f32195k);
    }

    public void R(float f10) {
        this.f32188d = f10;
    }

    public void S(boolean z10) {
        this.f32198n = z10;
    }

    public final void U() {
        if (this.f32196l == null) {
            return;
        }
        float f10 = this.f32192h;
        if (f10 < this.f32194j || f10 > this.f32195k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f32194j), Float.valueOf(this.f32195k), Float.valueOf(this.f32192h)));
        }
    }

    @Override // t7.a
    public void a() {
        super.a();
        b(x());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        C();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        B();
        if (this.f32196l == null || !isRunning()) {
            return;
        }
        if (g7.e.h()) {
            g7.e.b("LottieValueAnimator#doFrame");
        }
        long j11 = this.f32190f;
        float fS = (j11 != 0 ? j10 - j11 : 0L) / s();
        float f10 = this.f32191g;
        if (x()) {
            fS = -fS;
        }
        float f11 = f10 + fS;
        boolean zD = j.d(f11, u(), t());
        float f12 = this.f32191g;
        float fB = j.b(f11, u(), t());
        this.f32191g = fB;
        if (this.f32198n) {
            fB = (float) Math.floor(fB);
        }
        this.f32192h = fB;
        this.f32190f = j10;
        if (zD) {
            l(f12);
        } else if (getRepeatCount() == -1 || this.f32193i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f32189e = !this.f32189e;
                G();
            } else {
                float fT = x() ? t() : u();
                this.f32191g = fT;
                this.f32192h = fT;
            }
            this.f32190f = j10;
            l(f12);
            e();
            this.f32193i++;
        } else {
            float fU = this.f32188d < 0.0f ? u() : t();
            this.f32191g = fU;
            this.f32192h = fU;
            C();
            l(f12);
            b(x());
        }
        U();
        if (g7.e.h()) {
            g7.e.c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fU;
        float fT;
        float fU2;
        if (this.f32196l == null) {
            return 0.0f;
        }
        if (x()) {
            fU = t() - this.f32192h;
            fT = t();
            fU2 = u();
        } else {
            fU = this.f32192h - u();
            fT = t();
            fU2 = u();
        }
        return fU / (fT - fU2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(q());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        g7.i iVar = this.f32196l;
        if (iVar == null) {
            return 0L;
        }
        return (long) iVar.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f32197m;
    }

    public final void l(float f10) {
        if (this.f32198n && this.f32191g == f10) {
            return;
        }
        k();
    }

    public void o() {
        this.f32196l = null;
        this.f32194j = -2.1474836E9f;
        this.f32195k = 2.1474836E9f;
    }

    public void p() {
        C();
        b(x());
    }

    public float q() {
        g7.i iVar = this.f32196l;
        if (iVar == null) {
            return 0.0f;
        }
        return (this.f32192h - iVar.p()) / (this.f32196l.f() - this.f32196l.p());
    }

    public float r() {
        return this.f32192h;
    }

    public final float s() {
        g7.i iVar = this.f32196l;
        if (iVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / iVar.i()) / Math.abs(this.f32188d);
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f32189e) {
            return;
        }
        this.f32189e = false;
        G();
    }

    public float t() {
        g7.i iVar = this.f32196l;
        if (iVar == null) {
            return 0.0f;
        }
        float f10 = this.f32195k;
        return f10 == 2.1474836E9f ? iVar.f() : f10;
    }

    public float u() {
        g7.i iVar = this.f32196l;
        if (iVar == null) {
            return 0.0f;
        }
        float f10 = this.f32194j;
        return f10 == -2.1474836E9f ? iVar.p() : f10;
    }

    public float v() {
        return this.f32188d;
    }

    public final boolean x() {
        return v() < 0.0f;
    }

    public void y() {
        C();
        c();
    }

    public void z() {
        this.f32197m = true;
        i(x());
        J((int) (x() ? t() : u()));
        this.f32190f = 0L;
        this.f32193i = 0;
        B();
    }
}
