package o7;

import android.graphics.Path;
import g7.h0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f26849a;
    public final Path.FillType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n7.c f26850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n7.d f26851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n7.f f26852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n7.f f26853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n7.b f26855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n7.b f26856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f26857j;

    public e(String str, g gVar, Path.FillType fillType, n7.c cVar, n7.d dVar, n7.f fVar, n7.f fVar2, n7.b bVar, n7.b bVar2, boolean z10) {
        this.f26849a = gVar;
        this.b = fillType;
        this.f26850c = cVar;
        this.f26851d = dVar;
        this.f26852e = fVar;
        this.f26853f = fVar2;
        this.f26854g = str;
        this.f26855h = bVar;
        this.f26856i = bVar2;
        this.f26857j = z10;
    }

    @Override // o7.c
    public i7.c a(h0 h0Var, g7.i iVar, p7.b bVar) {
        return new i7.h(h0Var, iVar, bVar, this);
    }

    public n7.f b() {
        return this.f26853f;
    }

    public Path.FillType c() {
        return this.b;
    }

    public n7.c d() {
        return this.f26850c;
    }

    public g e() {
        return this.f26849a;
    }

    public String f() {
        return this.f26854g;
    }

    public n7.d g() {
        return this.f26851d;
    }

    public n7.f h() {
        return this.f26852e;
    }

    public boolean i() {
        return this.f26857j;
    }
}
