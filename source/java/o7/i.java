package o7;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f26890a;
    public final n7.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n7.d f26891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26892d;

    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public i(a aVar, n7.h hVar, n7.d dVar, boolean z10) {
        this.f26890a = aVar;
        this.b = hVar;
        this.f26891c = dVar;
        this.f26892d = z10;
    }

    public a a() {
        return this.f26890a;
    }

    public n7.h b() {
        return this.b;
    }

    public n7.d c() {
        return this.f26891c;
    }

    public boolean d() {
        return this.f26892d;
    }
}
