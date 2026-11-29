package o7;

import android.graphics.PointF;
import g7.h0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26917a;
    public final n7.o<PointF, PointF> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n7.o<PointF, PointF> f26918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n7.b f26919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26920e;

    public l(String str, n7.o<PointF, PointF> oVar, n7.o<PointF, PointF> oVar2, n7.b bVar, boolean z10) {
        this.f26917a = str;
        this.b = oVar;
        this.f26918c = oVar2;
        this.f26919d = bVar;
        this.f26920e = z10;
    }

    @Override // o7.c
    public i7.c a(h0 h0Var, g7.i iVar, p7.b bVar) {
        return new i7.o(h0Var, bVar, this);
    }

    public n7.b b() {
        return this.f26919d;
    }

    public String c() {
        return this.f26917a;
    }

    public n7.o<PointF, PointF> d() {
        return this.b;
    }

    public n7.o<PointF, PointF> e() {
        return this.f26918c;
    }

    public boolean f() {
        return this.f26920e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.f26918c + '}';
    }
}
