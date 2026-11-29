package j7;

import android.graphics.Matrix;
import android.graphics.PointF;
import g7.o0;
import java.util.Collections;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f20167a = new Matrix();
    public final Matrix b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f20168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f20169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f20170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a<PointF, PointF> f20171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a<?, PointF> f20172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a<u7.d, u7.d> f20173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a<Float, Float> f20174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a<Integer, Integer> f20175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f20176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f20177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a<?, Float> f20178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a<?, Float> f20179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f20180o;

    public p(n7.n nVar) {
        this.f20171f = nVar.c() == null ? null : nVar.c().a();
        this.f20172g = nVar.f() == null ? null : nVar.f().a();
        this.f20173h = nVar.h() == null ? null : nVar.h().a();
        this.f20174i = nVar.g() == null ? null : nVar.g().a();
        this.f20176k = nVar.i() == null ? null : nVar.i().a();
        this.f20180o = nVar.l();
        if (this.f20176k != null) {
            this.b = new Matrix();
            this.f20168c = new Matrix();
            this.f20169d = new Matrix();
            this.f20170e = new float[9];
        } else {
            this.b = null;
            this.f20168c = null;
            this.f20169d = null;
            this.f20170e = null;
        }
        this.f20177l = nVar.j() == null ? null : nVar.j().a();
        if (nVar.e() != null) {
            this.f20175j = nVar.e().a();
        }
        if (nVar.k() != null) {
            this.f20178m = nVar.k().a();
        } else {
            this.f20178m = null;
        }
        if (nVar.d() != null) {
            this.f20179n = nVar.d().a();
        } else {
            this.f20179n = null;
        }
    }

    public void a(p7.b bVar) {
        bVar.j(this.f20175j);
        bVar.j(this.f20178m);
        bVar.j(this.f20179n);
        bVar.j(this.f20171f);
        bVar.j(this.f20172g);
        bVar.j(this.f20173h);
        bVar.j(this.f20174i);
        bVar.j(this.f20176k);
        bVar.j(this.f20177l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.f20175j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f20178m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f20179n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f20171f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f20172g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<u7.d, u7.d> aVar6 = this.f20173h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f20174i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        d dVar = this.f20176k;
        if (dVar != null) {
            dVar.a(bVar);
        }
        d dVar2 = this.f20177l;
        if (dVar2 != null) {
            dVar2.a(bVar);
        }
    }

    public <T> boolean c(T t8, u7.c<T> cVar) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (t8 == o0.f17535f) {
            a<PointF, PointF> aVar = this.f20171f;
            if (aVar == null) {
                this.f20171f = new q(cVar, new PointF());
                return true;
            }
            aVar.o(cVar);
            return true;
        }
        if (t8 == o0.f17536g) {
            a<?, PointF> aVar2 = this.f20172g;
            if (aVar2 == null) {
                this.f20172g = new q(cVar, new PointF());
                return true;
            }
            aVar2.o(cVar);
            return true;
        }
        if (t8 == o0.f17537h) {
            a<?, PointF> aVar3 = this.f20172g;
            if (aVar3 instanceof n) {
                ((n) aVar3).t(cVar);
                return true;
            }
        }
        if (t8 == o0.f17538i) {
            a<?, PointF> aVar4 = this.f20172g;
            if (aVar4 instanceof n) {
                ((n) aVar4).u(cVar);
                return true;
            }
        }
        if (t8 == o0.f17544o) {
            a<u7.d, u7.d> aVar5 = this.f20173h;
            if (aVar5 == null) {
                this.f20173h = new q(cVar, new u7.d());
                return true;
            }
            aVar5.o(cVar);
            return true;
        }
        if (t8 == o0.f17545p) {
            a<Float, Float> aVar6 = this.f20174i;
            if (aVar6 == null) {
                this.f20174i = new q(cVar, fValueOf2);
                return true;
            }
            aVar6.o(cVar);
            return true;
        }
        if (t8 == o0.f17532c) {
            a<Integer, Integer> aVar7 = this.f20175j;
            if (aVar7 == null) {
                this.f20175j = new q(cVar, 100);
                return true;
            }
            aVar7.o(cVar);
            return true;
        }
        if (t8 == o0.C) {
            a<?, Float> aVar8 = this.f20178m;
            if (aVar8 == null) {
                this.f20178m = new q(cVar, fValueOf);
                return true;
            }
            aVar8.o(cVar);
            return true;
        }
        if (t8 == o0.D) {
            a<?, Float> aVar9 = this.f20179n;
            if (aVar9 == null) {
                this.f20179n = new q(cVar, fValueOf);
                return true;
            }
            aVar9.o(cVar);
            return true;
        }
        if (t8 == o0.f17546q) {
            if (this.f20176k == null) {
                this.f20176k = new d(Collections.singletonList(new u7.a(fValueOf2)));
            }
            this.f20176k.o(cVar);
            return true;
        }
        if (t8 != o0.f17547r) {
            return false;
        }
        if (this.f20177l == null) {
            this.f20177l = new d(Collections.singletonList(new u7.a(fValueOf2)));
        }
        this.f20177l.o(cVar);
        return true;
    }

    public final void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f20170e[i10] = 0.0f;
        }
    }

    public a<?, Float> e() {
        return this.f20179n;
    }

    public Matrix f() {
        PointF pointFH;
        u7.d dVarH;
        PointF pointFH2;
        this.f20167a.reset();
        a<?, PointF> aVar = this.f20172g;
        if (aVar != null && (pointFH2 = aVar.h()) != null) {
            float f10 = pointFH2.x;
            if (f10 != 0.0f || pointFH2.y != 0.0f) {
                this.f20167a.preTranslate(f10, pointFH2.y);
            }
        }
        if (!this.f20180o) {
            a<Float, Float> aVar2 = this.f20174i;
            if (aVar2 != null) {
                float fFloatValue = aVar2 instanceof q ? aVar2.h().floatValue() : ((d) aVar2).r();
                if (fFloatValue != 0.0f) {
                    this.f20167a.preRotate(fFloatValue);
                }
            }
        } else if (aVar != null) {
            float f11 = aVar.f();
            PointF pointFH3 = aVar.h();
            float f12 = pointFH3.x;
            float f13 = pointFH3.y;
            aVar.n(1.0E-4f + f11);
            PointF pointFH4 = aVar.h();
            aVar.n(f11);
            this.f20167a.preRotate((float) Math.toDegrees(Math.atan2(pointFH4.y - f13, pointFH4.x - f12)));
        }
        d dVar = this.f20176k;
        if (dVar != null) {
            d dVar2 = this.f20177l;
            float fCos = dVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-dVar2.r()) + 90.0f));
            d dVar3 = this.f20177l;
            float fSin = dVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-dVar3.r()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(dVar.r()));
            d();
            float[] fArr = this.f20170e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f14 = -fSin;
            fArr[3] = f14;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.b.setValues(fArr);
            d();
            float[] fArr2 = this.f20170e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f20168c.setValues(fArr2);
            d();
            float[] fArr3 = this.f20170e;
            fArr3[0] = fCos;
            fArr3[1] = f14;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f20169d.setValues(fArr3);
            this.f20168c.preConcat(this.b);
            this.f20169d.preConcat(this.f20168c);
            this.f20167a.preConcat(this.f20169d);
        }
        a<u7.d, u7.d> aVar3 = this.f20173h;
        if (aVar3 != null && (dVarH = aVar3.h()) != null && (dVarH.b() != 1.0f || dVarH.c() != 1.0f)) {
            this.f20167a.preScale(dVarH.b(), dVarH.c());
        }
        a<PointF, PointF> aVar4 = this.f20171f;
        if (aVar4 != null && (pointFH = aVar4.h()) != null) {
            float f15 = pointFH.x;
            if (f15 != 0.0f || pointFH.y != 0.0f) {
                this.f20167a.preTranslate(-f15, -pointFH.y);
            }
        }
        return this.f20167a;
    }

    public Matrix g(float f10) {
        a<?, PointF> aVar = this.f20172g;
        PointF pointFH = aVar == null ? null : aVar.h();
        a<u7.d, u7.d> aVar2 = this.f20173h;
        u7.d dVarH = aVar2 == null ? null : aVar2.h();
        this.f20167a.reset();
        if (pointFH != null) {
            this.f20167a.preTranslate(pointFH.x * f10, pointFH.y * f10);
        }
        if (dVarH != null) {
            double d10 = f10;
            this.f20167a.preScale((float) Math.pow(dVarH.b(), d10), (float) Math.pow(dVarH.c(), d10));
        }
        a<Float, Float> aVar3 = this.f20174i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f20171f;
            PointF pointFH2 = aVar4 != null ? aVar4.h() : null;
            this.f20167a.preRotate(fFloatValue * f10, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.f20167a;
    }

    public a<?, Integer> h() {
        return this.f20175j;
    }

    public a<?, Float> i() {
        return this.f20178m;
    }

    public void j(float f10) {
        a<Integer, Integer> aVar = this.f20175j;
        if (aVar != null) {
            aVar.n(f10);
        }
        a<?, Float> aVar2 = this.f20178m;
        if (aVar2 != null) {
            aVar2.n(f10);
        }
        a<?, Float> aVar3 = this.f20179n;
        if (aVar3 != null) {
            aVar3.n(f10);
        }
        a<PointF, PointF> aVar4 = this.f20171f;
        if (aVar4 != null) {
            aVar4.n(f10);
        }
        a<?, PointF> aVar5 = this.f20172g;
        if (aVar5 != null) {
            aVar5.n(f10);
        }
        a<u7.d, u7.d> aVar6 = this.f20173h;
        if (aVar6 != null) {
            aVar6.n(f10);
        }
        a<Float, Float> aVar7 = this.f20174i;
        if (aVar7 != null) {
            aVar7.n(f10);
        }
        d dVar = this.f20176k;
        if (dVar != null) {
            dVar.n(f10);
        }
        d dVar2 = this.f20177l;
        if (dVar2 != null) {
            dVar2.n(f10);
        }
    }
}
