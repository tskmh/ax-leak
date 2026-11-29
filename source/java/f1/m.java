package f1;

import g0.v2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class m extends g1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g1.a f14991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v2.h f14992f;

    public m(int i10, g1.a aVar, v2.h hVar) {
        this.f14990d = i10;
        if (aVar == null) {
            throw new NullPointerException("Null streamState");
        }
        this.f14991e = aVar;
        this.f14992f = hVar;
    }

    @Override // f1.g1
    public int a() {
        return this.f14990d;
    }

    @Override // f1.g1
    public v2.h b() {
        return this.f14992f;
    }

    @Override // f1.g1
    public g1.a c() {
        return this.f14991e;
    }

    public boolean equals(Object obj) {
        v2.h hVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof g1) {
            g1 g1Var = (g1) obj;
            if (this.f14990d == g1Var.a() && this.f14991e.equals(g1Var.c()) && ((hVar = this.f14992f) != null ? hVar.equals(g1Var.b()) : g1Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f14990d ^ 1000003) * 1000003) ^ this.f14991e.hashCode()) * 1000003;
        v2.h hVar = this.f14992f;
        return iHashCode ^ (hVar == null ? 0 : hVar.hashCode());
    }

    public String toString() {
        return "StreamInfo{id=" + this.f14990d + ", streamState=" + this.f14991e + ", inProgressTransformationInfo=" + this.f14992f + "}";
    }
}
