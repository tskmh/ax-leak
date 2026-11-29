package p7;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Locale;
import n7.j;
import n7.k;
import n7.n;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<o7.c> f29020a;
    public final g7.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f29023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f29024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f29025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<o7.i> f29026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f29027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f29028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f29029k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f29030l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f29031m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f29032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f29033o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f29034p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f29035q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k f29036r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n7.b f29037s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List<u7.a<Float>> f29038t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f29039u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f29040v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final o7.a f29041w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final r7.j f29042x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final o7.h f29043y;

    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public e(List<o7.c> list, g7.i iVar, String str, long j10, a aVar, long j11, String str2, List<o7.i> list2, n nVar, int i10, int i11, int i12, float f10, float f11, float f12, float f13, j jVar, k kVar, List<u7.a<Float>> list3, b bVar, n7.b bVar2, boolean z10, o7.a aVar2, r7.j jVar2, o7.h hVar) {
        this.f29020a = list;
        this.b = iVar;
        this.f29021c = str;
        this.f29022d = j10;
        this.f29023e = aVar;
        this.f29024f = j11;
        this.f29025g = str2;
        this.f29026h = list2;
        this.f29027i = nVar;
        this.f29028j = i10;
        this.f29029k = i11;
        this.f29030l = i12;
        this.f29031m = f10;
        this.f29032n = f11;
        this.f29033o = f12;
        this.f29034p = f13;
        this.f29035q = jVar;
        this.f29036r = kVar;
        this.f29038t = list3;
        this.f29039u = bVar;
        this.f29037s = bVar2;
        this.f29040v = z10;
        this.f29041w = aVar2;
        this.f29042x = jVar2;
        this.f29043y = hVar;
    }

    public o7.h a() {
        return this.f29043y;
    }

    public o7.a b() {
        return this.f29041w;
    }

    public g7.i c() {
        return this.b;
    }

    public r7.j d() {
        return this.f29042x;
    }

    public long e() {
        return this.f29022d;
    }

    public List<u7.a<Float>> f() {
        return this.f29038t;
    }

    public a g() {
        return this.f29023e;
    }

    public List<o7.i> h() {
        return this.f29026h;
    }

    public b i() {
        return this.f29039u;
    }

    public String j() {
        return this.f29021c;
    }

    public long k() {
        return this.f29024f;
    }

    public float l() {
        return this.f29034p;
    }

    public float m() {
        return this.f29033o;
    }

    public String n() {
        return this.f29025g;
    }

    public List<o7.c> o() {
        return this.f29020a;
    }

    public int p() {
        return this.f29030l;
    }

    public int q() {
        return this.f29029k;
    }

    public int r() {
        return this.f29028j;
    }

    public float s() {
        return this.f29032n / this.b.e();
    }

    public j t() {
        return this.f29035q;
    }

    public String toString() {
        return z(BuildConfig.FLAVOR);
    }

    public k u() {
        return this.f29036r;
    }

    public n7.b v() {
        return this.f29037s;
    }

    public float w() {
        return this.f29031m;
    }

    public n x() {
        return this.f29027i;
    }

    public boolean y() {
        return this.f29040v;
    }

    public String z(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(j());
        sb2.append("\n");
        e eVarT = this.b.t(k());
        if (eVarT != null) {
            sb2.append("\t\tParents: ");
            sb2.append(eVarT.j());
            e eVarT2 = this.b.t(eVarT.k());
            while (eVarT2 != null) {
                sb2.append("->");
                sb2.append(eVarT2.j());
                eVarT2 = this.b.t(eVarT2.k());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!h().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(h().size());
            sb2.append("\n");
        }
        if (r() != 0 && q() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(r()), Integer.valueOf(q()), Integer.valueOf(p())));
        }
        if (!this.f29020a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (o7.c cVar : this.f29020a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(cVar);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
