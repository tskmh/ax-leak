package n0;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class h extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SurfaceConfig f24985a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f24986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0.k0 f24987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<j4.b> f24988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n1 f24989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f24990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Range<Integer> f24991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f24992i;

    public h(SurfaceConfig surfaceConfig, int i10, Size size, g0.k0 k0Var, List<j4.b> list, n1 n1Var, int i11, Range<Integer> range, boolean z10) {
        if (surfaceConfig == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f24985a = surfaceConfig;
        this.b = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f24986c = size;
        if (k0Var == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f24987d = k0Var;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f24988e = list;
        this.f24989f = n1Var;
        this.f24990g = i11;
        if (range == null) {
            throw new NullPointerException("Null targetFrameRate");
        }
        this.f24991h = range;
        this.f24992i = z10;
    }

    @Override // n0.g
    public List<j4.b> b() {
        return this.f24988e;
    }

    @Override // n0.g
    public g0.k0 c() {
        return this.f24987d;
    }

    @Override // n0.g
    public int d() {
        return this.b;
    }

    @Override // n0.g
    public n1 e() {
        return this.f24989f;
    }

    public boolean equals(Object obj) {
        n1 n1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f24985a.equals(gVar.h()) && this.b == gVar.d() && this.f24986c.equals(gVar.g()) && this.f24987d.equals(gVar.c()) && this.f24988e.equals(gVar.b()) && ((n1Var = this.f24989f) != null ? n1Var.equals(gVar.e()) : gVar.e() == null) && this.f24990g == gVar.f() && this.f24991h.equals(gVar.i()) && this.f24992i == gVar.j()) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.g
    public int f() {
        return this.f24990g;
    }

    @Override // n0.g
    public Size g() {
        return this.f24986c;
    }

    @Override // n0.g
    public SurfaceConfig h() {
        return this.f24985a;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f24985a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f24986c.hashCode()) * 1000003) ^ this.f24987d.hashCode()) * 1000003) ^ this.f24988e.hashCode()) * 1000003;
        n1 n1Var = this.f24989f;
        return ((((((iHashCode ^ (n1Var == null ? 0 : n1Var.hashCode())) * 1000003) ^ this.f24990g) * 1000003) ^ this.f24991h.hashCode()) * 1000003) ^ (this.f24992i ? 1231 : 1237);
    }

    @Override // n0.g
    public Range<Integer> i() {
        return this.f24991h;
    }

    @Override // n0.g
    public boolean j() {
        return this.f24992i;
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f24985a + ", imageFormat=" + this.b + ", size=" + this.f24986c + ", dynamicRange=" + this.f24987d + ", captureTypes=" + this.f24988e + ", implementationOptions=" + this.f24989f + ", sessionType=" + this.f24990g + ", targetFrameRate=" + this.f24991h + ", strictFrameRateRequired=" + this.f24992i + "}";
    }
}
