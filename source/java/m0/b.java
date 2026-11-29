package m0;

import android.util.Size;
import g0.m1;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b extends x.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Size f22608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<Integer> f22610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f22611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m1 f22612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k0 f22613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final x0.u<v0> f22614l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final x0.u<b1.a> f22615m;

    public b(Size size, int i10, List<Integer> list, boolean z10, m1 m1Var, k0 k0Var, x0.u<v0> uVar, x0.u<b1.a> uVar2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f22608f = size;
        this.f22609g = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f22610h = list;
        this.f22611i = z10;
        this.f22612j = m1Var;
        this.f22613k = k0Var;
        if (uVar == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f22614l = uVar;
        if (uVar2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f22615m = uVar2;
    }

    @Override // m0.x.c
    public x0.u<b1.a> b() {
        return this.f22615m;
    }

    @Override // m0.x.c
    public m1 c() {
        return this.f22612j;
    }

    @Override // m0.x.c
    public int d() {
        return this.f22609g;
    }

    @Override // m0.x.c
    public List<Integer> e() {
        return this.f22610h;
    }

    public boolean equals(Object obj) {
        m1 m1Var;
        k0 k0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x.c) {
            x.c cVar = (x.c) obj;
            if (this.f22608f.equals(cVar.k()) && this.f22609g == cVar.d() && this.f22610h.equals(cVar.e()) && this.f22611i == cVar.m() && ((m1Var = this.f22612j) != null ? m1Var.equals(cVar.c()) : cVar.c() == null) && ((k0Var = this.f22613k) != null ? k0Var.equals(cVar.f()) : cVar.f() == null) && this.f22614l.equals(cVar.h()) && this.f22615m.equals(cVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // m0.x.c
    public k0 f() {
        return this.f22613k;
    }

    @Override // m0.x.c
    public x0.u<v0> h() {
        return this.f22614l;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f22608f.hashCode() ^ 1000003) * 1000003) ^ this.f22609g) * 1000003) ^ this.f22610h.hashCode()) * 1000003) ^ (this.f22611i ? 1231 : 1237)) * 1000003;
        m1 m1Var = this.f22612j;
        int iHashCode2 = (iHashCode ^ (m1Var == null ? 0 : m1Var.hashCode())) * 1000003;
        k0 k0Var = this.f22613k;
        return ((((iHashCode2 ^ (k0Var != null ? k0Var.hashCode() : 0)) * 1000003) ^ this.f22614l.hashCode()) * 1000003) ^ this.f22615m.hashCode();
    }

    @Override // m0.x.c
    public Size k() {
        return this.f22608f;
    }

    @Override // m0.x.c
    public boolean m() {
        return this.f22611i;
    }

    public String toString() {
        return "In{size=" + this.f22608f + ", inputFormat=" + this.f22609g + ", outputFormats=" + this.f22610h + ", virtualCamera=" + this.f22611i + ", imageReaderProxyProvider=" + this.f22612j + ", postviewSettings=" + this.f22613k + ", requestEdge=" + this.f22614l + ", errorEdge=" + this.f22615m + "}";
    }
}
