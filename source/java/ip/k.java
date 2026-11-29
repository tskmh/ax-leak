package ip;

import android.content.Context;
import sn.a0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class k implements wt.d<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<Context> f19693a;
    public final wt.i<a0.a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt.i<un.c.a> f19694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt.i<ir.b> f19695d;

    public k(wt.i<Context> iVar, wt.i<a0.a> iVar2, wt.i<un.c.a> iVar3, wt.i<ir.b> iVar4) {
        this.f19693a = iVar;
        this.b = iVar2;
        this.f19694c = iVar3;
        this.f19695d = iVar4;
    }

    public static k a(wt.i<Context> iVar, wt.i<a0.a> iVar2, wt.i<un.c.a> iVar3, wt.i<ir.b> iVar4) {
        return new k(iVar, iVar2, iVar3, iVar4);
    }

    public static j c(Context context, a0.a aVar, un.c.a aVar2, ir.b bVar) {
        return new j(context, aVar, aVar2, bVar);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c(this.f19693a.get(), this.b.get(), this.f19694c.get(), this.f19695d.get());
    }
}
