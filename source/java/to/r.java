package to;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class r implements wt.d<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f32661a;

    public r(g gVar) {
        this.f32661a = gVar;
    }

    public static r a(g gVar) {
        return new r(gVar);
    }

    public static d c(g gVar) {
        return (d) wt.h.e(gVar.k());
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c(this.f32661a);
    }
}
