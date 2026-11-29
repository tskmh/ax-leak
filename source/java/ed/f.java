package ed;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import ed.b;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class f<S extends b> extends g {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final z3.c<f<?>> f13386u = new a("indicatorLevel");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h<S> f13387p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final z3.f f13388q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final z3.e f13389r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final h.a f13390s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f13391t;

    public class a extends z3.c<f<?>> {
        public a(String str) {
            super(str);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(f<?> fVar) {
            return fVar.x() * 10000.0f;
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(f<?> fVar, float f10) {
            fVar.z(f10 / 10000.0f);
        }
    }

    public f(@NonNull Context context, @NonNull b bVar, @NonNull h<S> hVar) {
        super(context, bVar);
        this.f13391t = false;
        y(hVar);
        this.f13390s = new h.a();
        z3.f fVar = new z3.f();
        this.f13388q = fVar;
        fVar.d(1.0f);
        fVar.f(50.0f);
        z3.e eVar = new z3.e(this, f13386u);
        this.f13389r = eVar;
        eVar.w(fVar);
        n(1.0f);
    }

    @NonNull
    public static f<e> v(@NonNull Context context, @NonNull e eVar, @NonNull c cVar) {
        return new f<>(context, eVar, cVar);
    }

    public void A(float f10) {
        setLevel((int) (f10 * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f13387p.g(canvas, getBounds(), h(), k(), j());
            this.f13404m.setStyle(Paint.Style.FILL);
            this.f13404m.setAntiAlias(true);
            h.a aVar = this.f13390s;
            b bVar = this.b;
            aVar.f13410c = bVar.f13359c[0];
            int i10 = bVar.f13363g;
            if (i10 > 0) {
                this.f13387p.d(canvas, this.f13404m, x(), 1.0f, this.b.f13360d, getAlpha(), (int) ((i10 * s2.a.b(x(), 0.0f, 0.01f)) / 0.01f));
            } else {
                this.f13387p.d(canvas, this.f13404m, 0.0f, 1.0f, bVar.f13360d, getAlpha(), 0);
            }
            this.f13387p.c(canvas, this.f13404m, this.f13390s, getAlpha());
            this.f13387p.b(canvas, this.f13404m, this.b.f13359c[0], getAlpha());
            canvas.restore();
        }
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f13387p.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f13387p.f();
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // ed.g
    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    @Override // ed.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // ed.g
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f13389r.x();
        z(getLevel() / 10000.0f);
    }

    @Override // ed.g
    public /* bridge */ /* synthetic */ boolean k() {
        return super.k();
    }

    @Override // ed.g
    public /* bridge */ /* synthetic */ void m(@NonNull q5.b bVar) {
        super.m(bVar);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        if (this.f13391t) {
            this.f13389r.x();
            z(i10 / 10000.0f);
            return true;
        }
        this.f13389r.m(x() * 10000.0f);
        this.f13389r.s(i10);
        return true;
    }

    @Override // ed.g
    public /* bridge */ /* synthetic */ boolean q(boolean z10, boolean z11, boolean z12) {
        return super.q(z10, z11, z12);
    }

    @Override // ed.g
    public boolean r(boolean z10, boolean z11, boolean z12) {
        boolean zR = super.r(z10, z11, z12);
        float fA = this.f13394c.a(this.f13393a.getContentResolver());
        if (fA == 0.0f) {
            this.f13391t = true;
            return zR;
        }
        this.f13391t = false;
        this.f13388q.f(50.0f / fA);
        return zR;
    }

    @Override // ed.g
    public /* bridge */ /* synthetic */ boolean s(@NonNull q5.b bVar) {
        return super.s(bVar);
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i10) {
        super.setAlpha(i10);
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11);
    }

    @Override // ed.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // ed.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @NonNull
    public h<S> w() {
        return this.f13387p;
    }

    public final float x() {
        return this.f13390s.b;
    }

    public void y(@NonNull h<S> hVar) {
        this.f13387p = hVar;
    }

    public final void z(float f10) {
        this.f13390s.b = f10;
        invalidateSelf();
    }
}
