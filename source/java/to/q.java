package to;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class q implements wt.d<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f32660a;

    public q(g gVar) {
        this.f32660a = gVar;
    }

    public static q a(g gVar) {
        return new q(gVar);
    }

    public static d c(g gVar) {
        return (d) wt.h.e(gVar.j());
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c(this.f32660a);
    }
}
