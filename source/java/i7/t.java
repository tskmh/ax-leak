package i7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import g7.h0;
import g7.o0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class t extends a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p7.b f19295q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f19296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f19297s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j7.a<Integer, Integer> f19298t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j7.a<ColorFilter, ColorFilter> f19299u;

    public t(h0 h0Var, p7.b bVar, o7.s sVar) {
        super(h0Var, bVar, sVar.b().b(), sVar.e().b(), sVar.g(), sVar.i(), sVar.j(), sVar.f(), sVar.d());
        this.f19295q = bVar;
        this.f19296r = sVar.h();
        this.f19297s = sVar.k();
        j7.a<Integer, Integer> aVarA = sVar.c().a();
        this.f19298t = aVarA;
        aVarA.a(this);
        bVar.j(aVarA);
    }

    @Override // i7.a, i7.e
    public void d(Canvas canvas, Matrix matrix, int i10, t7.b bVar) {
        if (this.f19297s) {
            return;
        }
        this.f19175i.setColor(((j7.b) this.f19298t).r());
        j7.a<ColorFilter, ColorFilter> aVar = this.f19299u;
        if (aVar != null) {
            this.f19175i.setColorFilter(aVar.h());
        }
        super.d(canvas, matrix, i10, bVar);
    }

    @Override // i7.a, m7.f
    public <T> void e(T t8, u7.c<T> cVar) {
        super.e(t8, cVar);
        if (t8 == o0.b) {
            this.f19298t.o(cVar);
            return;
        }
        if (t8 == o0.K) {
            j7.a<ColorFilter, ColorFilter> aVar = this.f19299u;
            if (aVar != null) {
                this.f19295q.I(aVar);
            }
            if (cVar == null) {
                this.f19299u = null;
                return;
            }
            j7.q qVar = new j7.q(cVar);
            this.f19299u = qVar;
            qVar.a(this);
            this.f19295q.j(this.f19298t);
        }
    }

    @Override // i7.c
    public String getName() {
        return this.f19296r;
    }
}
