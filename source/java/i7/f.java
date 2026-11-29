package i7;

import android.graphics.Path;
import android.graphics.PointF;
import g7.h0;
import g7.o0;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class f implements m, j7.a.b, k {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f19197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j7.a<?, PointF> f19198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j7.a<?, PointF> f19199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o7.b f19200f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19202h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f19196a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f19201g = new b();

    public f(h0 h0Var, p7.b bVar, o7.b bVar2) {
        this.b = bVar2.b();
        this.f19197c = h0Var;
        j7.a<PointF, PointF> aVarA = bVar2.d().a();
        this.f19198d = aVarA;
        j7.a<PointF, PointF> aVarA2 = bVar2.c().a();
        this.f19199e = aVarA2;
        this.f19200f = bVar2;
        bVar.j(aVarA);
        bVar.j(aVarA2);
        aVarA.a(this);
        aVarA2.a(this);
    }

    @Override // j7.a.b
    public void a() {
        h();
    }

    @Override // i7.c
    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.k() == o7.t.a.SIMULTANEOUSLY) {
                    this.f19201g.a(uVar);
                    uVar.c(this);
                }
            }
        }
    }

    @Override // m7.f
    public void c(m7.e eVar, int i10, List<m7.e> list, m7.e eVar2) {
        t7.j.k(eVar, i10, list, eVar2, this);
    }

    @Override // m7.f
    public <T> void e(T t8, u7.c<T> cVar) {
        if (t8 == o0.f17540k) {
            this.f19198d.o(cVar);
        } else if (t8 == o0.f17543n) {
            this.f19199e.o(cVar);
        }
    }

    @Override // i7.c
    public String getName() {
        return this.b;
    }

    public final void h() {
        this.f19202h = false;
        this.f19197c.invalidateSelf();
    }

    @Override // i7.m
    public Path x() {
        if (this.f19202h) {
            return this.f19196a;
        }
        this.f19196a.reset();
        if (this.f19200f.e()) {
            this.f19202h = true;
            return this.f19196a;
        }
        PointF pointFH = this.f19198d.h();
        float f10 = pointFH.x / 2.0f;
        float f11 = pointFH.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f19196a.reset();
        if (this.f19200f.f()) {
            float f14 = -f11;
            this.f19196a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.f19196a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.f19196a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.f19196a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.f19196a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.f19196a.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.f19196a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.f19196a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.f19196a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.f19196a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointFH2 = this.f19199e.h();
        this.f19196a.offset(pointFH2.x, pointFH2.y);
        this.f19196a.close();
        this.f19201g.b(this.f19196a);
        this.f19202h = true;
        return this.f19196a;
    }
}
