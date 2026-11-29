package o7;

import g7.h0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class r implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26935a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n7.h f26936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26937d;

    public r(String str, int i10, n7.h hVar, boolean z10) {
        this.f26935a = str;
        this.b = i10;
        this.f26936c = hVar;
        this.f26937d = z10;
    }

    @Override // o7.c
    public i7.c a(h0 h0Var, g7.i iVar, p7.b bVar) {
        return new i7.r(h0Var, bVar, this);
    }

    public String b() {
        return this.f26935a;
    }

    public n7.h c() {
        return this.f26936c;
    }

    public boolean d() {
        return this.f26937d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f26935a + ", index=" + this.b + '}';
    }
}
