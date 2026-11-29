package n0;

import android.util.Size;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class t extends x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f25181a;
    public final Map<Integer, Size> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f25182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<Integer, Size> f25183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f25184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<Integer, Size> f25185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<Integer, Size> f25186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<Integer, Size> f25187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map<Integer, Size> f25188i;

    public t(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4, Map<Integer, Size> map5, Map<Integer, Size> map6) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f25181a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f25182c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f25183d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f25184e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f25185f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null maximum4x3SizeMap");
        }
        this.f25186g = map4;
        if (map5 == null) {
            throw new NullPointerException("Null maximum16x9SizeMap");
        }
        this.f25187h = map5;
        if (map6 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f25188i = map6;
    }

    @Override // n0.x3
    public Size b() {
        return this.f25181a;
    }

    @Override // n0.x3
    public Map<Integer, Size> d() {
        return this.f25187h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x3) {
            x3 x3Var = (x3) obj;
            if (this.f25181a.equals(x3Var.b()) && this.b.equals(x3Var.n()) && this.f25182c.equals(x3Var.i()) && this.f25183d.equals(x3Var.l()) && this.f25184e.equals(x3Var.j()) && this.f25185f.equals(x3Var.h()) && this.f25186g.equals(x3Var.f()) && this.f25187h.equals(x3Var.d()) && this.f25188i.equals(x3Var.p())) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.x3
    public Map<Integer, Size> f() {
        return this.f25186g;
    }

    @Override // n0.x3
    public Map<Integer, Size> h() {
        return this.f25185f;
    }

    public int hashCode() {
        return ((((((((((((((((this.f25181a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f25182c.hashCode()) * 1000003) ^ this.f25183d.hashCode()) * 1000003) ^ this.f25184e.hashCode()) * 1000003) ^ this.f25185f.hashCode()) * 1000003) ^ this.f25186g.hashCode()) * 1000003) ^ this.f25187h.hashCode()) * 1000003) ^ this.f25188i.hashCode();
    }

    @Override // n0.x3
    public Size i() {
        return this.f25182c;
    }

    @Override // n0.x3
    public Size j() {
        return this.f25184e;
    }

    @Override // n0.x3
    public Map<Integer, Size> l() {
        return this.f25183d;
    }

    @Override // n0.x3
    public Map<Integer, Size> n() {
        return this.b;
    }

    @Override // n0.x3
    public Map<Integer, Size> p() {
        return this.f25188i;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f25181a + ", s720pSizeMap=" + this.b + ", previewSize=" + this.f25182c + ", s1440pSizeMap=" + this.f25183d + ", recordSize=" + this.f25184e + ", maximumSizeMap=" + this.f25185f + ", maximum4x3SizeMap=" + this.f25186g + ", maximum16x9SizeMap=" + this.f25187h + ", ultraMaximumSizeMap=" + this.f25188i + "}";
    }
}
