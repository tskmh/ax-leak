package id;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m[] f19483a = new m[4];
    public final Matrix[] b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f19484c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f19485d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f19486e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f19487f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f19488g = new m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f19489h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f19490i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f19491j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f19492k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19493l = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f19494a = new l();
    }

    public interface b {
        void a(m mVar, Matrix matrix, int i10);

        void b(m mVar, Matrix matrix, int i10);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final k f19495a;

        @NonNull
        public final Path b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final RectF f19496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f19497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f19498e;

        public c(@NonNull k kVar, float f10, RectF rectF, b bVar, Path path) {
            this.f19497d = bVar;
            this.f19495a = kVar;
            this.f19498e = f10;
            this.f19496c = rectF;
            this.b = path;
        }
    }

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f19483a[i10] = new m();
            this.b[i10] = new Matrix();
            this.f19484c[i10] = new Matrix();
        }
    }

    @NonNull
    public static l k() {
        return a.f19494a;
    }

    public final float a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    public final void b(@NonNull c cVar, int i10) {
        this.f19489h[0] = this.f19483a[i10].k();
        this.f19489h[1] = this.f19483a[i10].l();
        this.b[i10].mapPoints(this.f19489h);
        if (i10 == 0) {
            Path path = cVar.b;
            float[] fArr = this.f19489h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.b;
            float[] fArr2 = this.f19489h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f19483a[i10].d(this.b[i10], cVar.b);
        b bVar = cVar.f19497d;
        if (bVar != null) {
            bVar.b(this.f19483a[i10], this.b[i10], i10);
        }
    }

    public final void c(@NonNull c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f19489h[0] = this.f19483a[i10].i();
        this.f19489h[1] = this.f19483a[i10].j();
        this.b[i10].mapPoints(this.f19489h);
        this.f19490i[0] = this.f19483a[i11].k();
        this.f19490i[1] = this.f19483a[i11].l();
        this.b[i11].mapPoints(this.f19490i);
        float[] fArr = this.f19489h;
        float f10 = fArr[0];
        float[] fArr2 = this.f19490i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fI = i(cVar.f19496c, i10);
        this.f19488g.n(0.0f, 0.0f);
        f fVarJ = j(i10, cVar.f19495a);
        fVarJ.b(fMax, fI, cVar.f19498e, this.f19488g);
        this.f19491j.reset();
        this.f19488g.d(this.f19484c[i10], this.f19491j);
        if (this.f19493l && (fVarJ.a() || l(this.f19491j, i10) || l(this.f19491j, i11))) {
            Path path = this.f19491j;
            path.op(path, this.f19487f, Path.Op.DIFFERENCE);
            this.f19489h[0] = this.f19488g.k();
            this.f19489h[1] = this.f19488g.l();
            this.f19484c[i10].mapPoints(this.f19489h);
            Path path2 = this.f19486e;
            float[] fArr3 = this.f19489h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f19488g.d(this.f19484c[i10], this.f19486e);
        } else {
            this.f19488g.d(this.f19484c[i10], cVar.b);
        }
        b bVar = cVar.f19497d;
        if (bVar != null) {
            bVar.a(this.f19488g, this.f19484c[i10], i10);
        }
    }

    public void d(k kVar, float f10, RectF rectF, @NonNull Path path) {
        e(kVar, f10, rectF, null, path);
    }

    public void e(k kVar, float f10, RectF rectF, b bVar, @NonNull Path path) {
        path.rewind();
        this.f19486e.rewind();
        this.f19487f.rewind();
        this.f19487f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m(cVar, i10);
            n(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f19486e.close();
        if (this.f19486e.isEmpty()) {
            return;
        }
        path.op(this.f19486e, Path.Op.UNION);
    }

    public final void f(int i10, @NonNull RectF rectF, @NonNull PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    public final id.c g(int i10, @NonNull k kVar) {
        if (i10 == 1) {
            return kVar.l();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.t() : kVar.r();
        }
        return kVar.j();
    }

    public final d h(int i10, @NonNull k kVar) {
        if (i10 == 1) {
            return kVar.k();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.s() : kVar.q();
        }
        return kVar.i();
    }

    public final float i(@NonNull RectF rectF, int i10) {
        float[] fArr = this.f19489h;
        m mVar = this.f19483a[i10];
        fArr[0] = mVar.f19500c;
        fArr[1] = mVar.f19501d;
        this.b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f19489h[0]) : Math.abs(rectF.centerY() - this.f19489h[1]);
    }

    public final f j(int i10, @NonNull k kVar) {
        if (i10 == 1) {
            return kVar.h();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.o() : kVar.p();
        }
        return kVar.n();
    }

    public final boolean l(Path path, int i10) {
        this.f19492k.reset();
        this.f19483a[i10].d(this.b[i10], this.f19492k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f19492k.computeBounds(rectF, true);
        path.op(this.f19492k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    public final void m(@NonNull c cVar, int i10) {
        h(i10, cVar.f19495a).b(this.f19483a[i10], 90.0f, cVar.f19498e, cVar.f19496c, g(i10, cVar.f19495a));
        float fA = a(i10);
        this.b[i10].reset();
        f(i10, cVar.f19496c, this.f19485d);
        Matrix matrix = this.b[i10];
        PointF pointF = this.f19485d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.b[i10].preRotate(fA);
    }

    public final void n(int i10) {
        this.f19489h[0] = this.f19483a[i10].i();
        this.f19489h[1] = this.f19483a[i10].j();
        this.b[i10].mapPoints(this.f19489h);
        float fA = a(i10);
        this.f19484c[i10].reset();
        Matrix matrix = this.f19484c[i10];
        float[] fArr = this.f19489h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f19484c[i10].preRotate(fA);
    }
}
