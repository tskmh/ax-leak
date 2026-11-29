package j7;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class n extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f20157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PointF f20158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a<Float, Float> f20159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a<Float, Float> f20160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u7.c<Float> f20161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u7.c<Float> f20162n;

    public n(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.EMPTY_LIST);
        this.f20157i = new PointF();
        this.f20158j = new PointF();
        this.f20159k = aVar;
        this.f20160l = aVar2;
        n(f());
    }

    @Override // j7.a
    public void n(float f10) {
        this.f20159k.n(f10);
        this.f20160l.n(f10);
        this.f20157i.set(this.f20159k.h().floatValue(), this.f20160l.h().floatValue());
        for (int i10 = 0; i10 < this.f20120a.size(); i10++) {
            this.f20120a.get(i10).a();
        }
    }

    @Override // j7.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    @Override // j7.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF i(u7.a<PointF> aVar, float f10) {
        Float fB;
        u7.a<Float> aVarB;
        u7.a<Float> aVarB2;
        Float fB2 = null;
        if (this.f20161m == null || (aVarB2 = this.f20159k.b()) == null) {
            fB = null;
        } else {
            Float f11 = aVarB2.f33275h;
            u7.c<Float> cVar = this.f20161m;
            float f12 = aVarB2.f33274g;
            fB = cVar.b(f12, f11 == null ? f12 : f11.floatValue(), aVarB2.b, aVarB2.f33270c, this.f20159k.d(), this.f20159k.e(), this.f20159k.f());
        }
        if (this.f20162n != null && (aVarB = this.f20160l.b()) != null) {
            Float f13 = aVarB.f33275h;
            u7.c<Float> cVar2 = this.f20162n;
            float f14 = aVarB.f33274g;
            fB2 = cVar2.b(f14, f13 == null ? f14 : f13.floatValue(), aVarB.b, aVarB.f33270c, this.f20160l.d(), this.f20160l.e(), this.f20160l.f());
        }
        if (fB == null) {
            this.f20158j.set(this.f20157i.x, 0.0f);
        } else {
            this.f20158j.set(fB.floatValue(), 0.0f);
        }
        if (fB2 == null) {
            PointF pointF = this.f20158j;
            pointF.set(pointF.x, this.f20157i.y);
        } else {
            PointF pointF2 = this.f20158j;
            pointF2.set(pointF2.x, fB2.floatValue());
        }
        return this.f20158j;
    }

    public void t(u7.c<Float> cVar) {
        u7.c<Float> cVar2 = this.f20161m;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f20161m = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void u(u7.c<Float> cVar) {
        u7.c<Float> cVar2 = this.f20162n;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f20162n = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
