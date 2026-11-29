package z;

import android.util.Range;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class f extends g5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38330a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f38333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f38334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f38335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f38336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Range<Integer> f38337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f38338j;

    public f(int i10, boolean z10, int i11, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range<Integer> range, boolean z16) {
        this.f38330a = i10;
        this.b = z10;
        this.f38331c = i11;
        this.f38332d = z11;
        this.f38333e = z12;
        this.f38334f = z13;
        this.f38335g = z14;
        this.f38336h = z15;
        if (range == null) {
            throw new NullPointerException("Null getTargetFpsRange");
        }
        this.f38337i = range;
        this.f38338j = z16;
    }

    @Override // z.g5.d
    public int a() {
        return this.f38330a;
    }

    @Override // z.g5.d
    public int b() {
        return this.f38331c;
    }

    @Override // z.g5.d
    public Range<Integer> c() {
        return this.f38337i;
    }

    @Override // z.g5.d
    public boolean d() {
        return this.b;
    }

    @Override // z.g5.d
    public boolean e() {
        return this.f38335g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g5.d) {
            g5.d dVar = (g5.d) obj;
            if (this.f38330a == dVar.a() && this.b == dVar.d() && this.f38331c == dVar.b() && this.f38332d == dVar.g() && this.f38333e == dVar.i() && this.f38334f == dVar.f() && this.f38335g == dVar.e() && this.f38336h == dVar.k() && this.f38337i.equals(dVar.c()) && this.f38338j == dVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // z.g5.d
    public boolean f() {
        return this.f38334f;
    }

    @Override // z.g5.d
    public boolean g() {
        return this.f38332d;
    }

    @Override // z.g5.d
    public boolean h() {
        return this.f38338j;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f38330a ^ 1000003) * 1000003) ^ (this.b ? 1231 : 1237)) * 1000003) ^ this.f38331c) * 1000003) ^ (this.f38332d ? 1231 : 1237)) * 1000003) ^ (this.f38333e ? 1231 : 1237)) * 1000003) ^ (this.f38334f ? 1231 : 1237)) * 1000003) ^ (this.f38335g ? 1231 : 1237)) * 1000003) ^ (this.f38336h ? 1231 : 1237)) * 1000003) ^ this.f38337i.hashCode()) * 1000003) ^ (this.f38338j ? 1231 : 1237);
    }

    @Override // z.g5.d
    public boolean i() {
        return this.f38333e;
    }

    @Override // z.g5.d
    public boolean k() {
        return this.f38336h;
    }

    public String toString() {
        return "FeatureSettings{getCameraMode=" + this.f38330a + ", hasVideoCapture=" + this.b + ", getRequiredMaxBitDepth=" + this.f38331c + ", isPreviewStabilizationOn=" + this.f38332d + ", isUltraHdrOn=" + this.f38333e + ", isHighSpeedOn=" + this.f38334f + ", isFeatureComboInvocation=" + this.f38335g + ", requiresFeatureComboQuery=" + this.f38336h + ", getTargetFpsRange=" + this.f38337i + ", isStrictFpsRequired=" + this.f38338j + "}";
    }
}
