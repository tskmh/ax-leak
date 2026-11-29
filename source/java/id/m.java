package id;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f19499a;

    @Deprecated
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f19500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f19501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f19502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f19503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<f> f19504g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<g> f19505h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19506i;

    public class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f19507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Matrix f19508d;

        public a(List list, Matrix matrix) {
            this.f19507c = list;
            this.f19508d = matrix;
        }

        @Override // id.m.g
        public void a(Matrix matrix, hd.a aVar, int i10, Canvas canvas) {
            Iterator it = this.f19507c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f19508d, aVar, i10, canvas);
            }
        }
    }

    public static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f19510c;

        public b(d dVar) {
            this.f19510c = dVar;
        }

        @Override // id.m.g
        public void a(Matrix matrix, @NonNull hd.a aVar, int i10, @NonNull Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f19510c.k(), this.f19510c.o(), this.f19510c.l(), this.f19510c.j()), i10, this.f19510c.m(), this.f19510c.n());
        }
    }

    public static class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e f19511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f19512d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f19513e;

        public c(e eVar, float f10, float f11) {
            this.f19511c = eVar;
            this.f19512d = f10;
            this.f19513e = f11;
        }

        @Override // id.m.g
        public void a(Matrix matrix, @NonNull hd.a aVar, int i10, @NonNull Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f19511c.f19520c - this.f19513e, this.f19511c.b - this.f19512d), 0.0f);
            this.f19522a.set(matrix);
            this.f19522a.preTranslate(this.f19512d, this.f19513e);
            this.f19522a.preRotate(c());
            aVar.b(canvas, this.f19522a, rectF, i10);
        }

        public float c() {
            return (float) Math.toDegrees(Math.atan((this.f19511c.f19520c - this.f19513e) / (this.f19511c.b - this.f19512d)));
        }
    }

    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f19514h = new RectF();

        @Deprecated
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f19515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f19516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f19517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f19518f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f19519g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        @Override // id.m.f
        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f19521a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f19514h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }

        public final float j() {
            return this.f19517e;
        }

        public final float k() {
            return this.b;
        }

        public final float l() {
            return this.f19516d;
        }

        public final float m() {
            return this.f19518f;
        }

        public final float n() {
            return this.f19519g;
        }

        public final float o() {
            return this.f19515c;
        }

        public final void p(float f10) {
            this.f19517e = f10;
        }

        public final void q(float f10) {
            this.b = f10;
        }

        public final void r(float f10) {
            this.f19516d = f10;
        }

        public final void s(float f10) {
            this.f19518f = f10;
        }

        public final void t(float f10) {
            this.f19519g = f10;
        }

        public final void u(float f10) {
            this.f19515c = f10;
        }
    }

    public static class e extends f {
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f19520c;

        @Override // id.m.f
        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f19521a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.b, this.f19520c);
            path.transform(matrix);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f19521a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class g {
        public static final Matrix b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f19522a = new Matrix();

        public abstract void a(Matrix matrix, hd.a aVar, int i10, Canvas canvas);

        public final void b(hd.a aVar, int i10, Canvas canvas) {
            a(b, aVar, i10, canvas);
        }
    }

    public m() {
        n(0.0f, 0.0f);
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f19504g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public final void b(float f10) {
        if (g() == f10) {
            return;
        }
        float fG = ((f10 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f19505h.add(new b(dVar));
        p(f10);
    }

    public final void c(g gVar, float f10, float f11) {
        b(f10);
        this.f19505h.add(gVar);
        p(f11);
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f19504g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f19504g.get(i10).a(matrix, path);
        }
    }

    public boolean e() {
        return this.f19506i;
    }

    @NonNull
    public g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f19505h), new Matrix(matrix));
    }

    public final float g() {
        return this.f19502e;
    }

    public final float h() {
        return this.f19503f;
    }

    public float i() {
        return this.f19500c;
    }

    public float j() {
        return this.f19501d;
    }

    public float k() {
        return this.f19499a;
    }

    public float l() {
        return this.b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.b = f10;
        eVar.f19520c = f11;
        this.f19504g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f19504g.clear();
        this.f19505h.clear();
        this.f19506i = false;
    }

    public final void p(float f10) {
        this.f19502e = f10;
    }

    public final void q(float f10) {
        this.f19503f = f10;
    }

    public final void r(float f10) {
        this.f19500c = f10;
    }

    public final void s(float f10) {
        this.f19501d = f10;
    }

    public final void t(float f10) {
        this.f19499a = f10;
    }

    public final void u(float f10) {
        this.b = f10;
    }
}
