package to;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class i implements wt.d<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f32652a;

    public i(g gVar) {
        this.f32652a = gVar;
    }

    public static i a(g gVar) {
        return new i(gVar);
    }

    public static d b(g gVar) {
        return (d) wt.h.e(gVar.b());
    }

    @Override // yt.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d get() {
        return b(this.f32652a);
    }
}
