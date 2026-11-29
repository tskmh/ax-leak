package t7;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32176a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f32177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f32179e = null;

    public b(float f10, float f11, float f12, int i10) {
        this.f32176a = f10;
        this.b = f11;
        this.f32177c = f12;
        this.f32178d = i10;
    }

    public void a(Paint paint) {
        if (Color.alpha(this.f32178d) > 0) {
            paint.setShadowLayer(Math.max(this.f32176a, Float.MIN_VALUE), this.b, this.f32177c, this.f32178d);
        } else {
            paint.clearShadowLayer();
        }
    }

    public void b(l.a aVar) {
        if (Color.alpha(this.f32178d) > 0) {
            aVar.f32228d = this;
        } else {
            aVar.f32228d = null;
        }
    }

    public void c(int i10, Paint paint) {
        int iL = m.l(Color.alpha(this.f32178d), j.c(i10, 0, 255));
        if (iL <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f32176a, Float.MIN_VALUE), this.b, this.f32177c, Color.argb(iL, Color.red(this.f32178d), Color.green(this.f32178d), Color.blue(this.f32178d)));
        }
    }

    public void d(int i10, l.a aVar) {
        b bVar = new b(this);
        aVar.f32228d = bVar;
        bVar.i(i10);
    }

    public int e() {
        return this.f32178d;
    }

    public float f() {
        return this.b;
    }

    public float g() {
        return this.f32177c;
    }

    public float h() {
        return this.f32176a;
    }

    public void i(int i10) {
        this.f32178d = Color.argb(Math.round((Color.alpha(this.f32178d) * j.c(i10, 0, 255)) / 255.0f), Color.red(this.f32178d), Color.green(this.f32178d), Color.blue(this.f32178d));
    }

    public boolean j(b bVar) {
        return this.f32176a == bVar.f32176a && this.b == bVar.b && this.f32177c == bVar.f32177c && this.f32178d == bVar.f32178d;
    }

    public void k(Matrix matrix) {
        if (this.f32179e == null) {
            this.f32179e = new float[2];
        }
        float[] fArr = this.f32179e;
        fArr[0] = this.b;
        fArr[1] = this.f32177c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f32179e;
        this.b = fArr2[0];
        this.f32177c = fArr2[1];
        this.f32176a = matrix.mapRadius(this.f32176a);
    }

    public b(b bVar) {
        this.f32176a = 0.0f;
        this.b = 0.0f;
        this.f32177c = 0.0f;
        this.f32178d = 0;
        this.f32176a = bVar.f32176a;
        this.b = bVar.b;
        this.f32177c = bVar.f32177c;
        this.f32178d = bVar.f32178d;
    }
}
