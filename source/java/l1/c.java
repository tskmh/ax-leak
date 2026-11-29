package l1;

import g0.r1;
import n0.a2;
import n0.a4;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c implements x2.h<m1.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21867a;
    public final a4 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f1.a f21869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i1.a f21870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a2.a f21871f;

    public c(String str, int i10, a4 a4Var, f1.a aVar, i1.a aVar2, a2.a aVar3) {
        this.f21867a = str;
        this.f21868c = i10;
        this.b = a4Var;
        this.f21869d = aVar;
        this.f21870e = aVar2;
        this.f21871f = aVar3;
    }

    @Override // x2.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public m1.a get() {
        r1.a("AudioEncAdPrflRslvr", "Using resolved AUDIO bitrate from AudioProfile");
        return m1.a.d().h(this.f21867a).i(this.f21868c).g(this.b).e(this.f21870e.f()).d(this.f21870e.e()).f(this.f21870e.g()).c(b.h(this.f21871f.b(), this.f21870e.f(), this.f21871f.c(), this.f21870e.g(), this.f21871f.g(), this.f21869d.b())).b();
    }
}
