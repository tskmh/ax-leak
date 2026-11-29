package x7;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f36307c = new e(null, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f36308d = new e(a.none, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f36309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f36310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f36311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f36312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f36313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f36314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f36315k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f36316a;
    public b b;

    public enum a {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    public enum b {
        meet,
        slice
    }

    static {
        a aVar = a.xMidYMid;
        b bVar = b.meet;
        f36309e = new e(aVar, bVar);
        a aVar2 = a.xMinYMin;
        f36310f = new e(aVar2, bVar);
        f36311g = new e(a.xMaxYMax, bVar);
        f36312h = new e(a.xMidYMin, bVar);
        f36313i = new e(a.xMidYMax, bVar);
        b bVar2 = b.slice;
        f36314j = new e(aVar, bVar2);
        f36315k = new e(aVar2, bVar2);
    }

    public e(a aVar, b bVar) {
        this.f36316a = aVar;
        this.b = bVar;
    }

    public a a() {
        return this.f36316a;
    }

    public b b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f36316a == eVar.f36316a && this.b == eVar.b;
    }

    public String toString() {
        return this.f36316a + " " + this.b;
    }
}
