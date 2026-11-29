package m1;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e extends q1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22783h;

    public e(int i10, int i11, int i12) {
        this.f22781f = i10;
        this.f22782g = i11;
        this.f22783h = i12;
    }

    @Override // m1.q1
    public int b() {
        return this.f22783h;
    }

    @Override // m1.q1
    public int c() {
        return this.f22781f;
    }

    @Override // m1.q1
    public int d() {
        return this.f22782g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q1) {
            q1 q1Var = (q1) obj;
            if (this.f22781f == q1Var.c() && this.f22782g == q1Var.d() && this.f22783h == q1Var.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f22781f ^ 1000003) * 1000003) ^ this.f22782g) * 1000003) ^ this.f22783h;
    }

    public String toString() {
        return "VideoEncoderDataSpace{standard=" + this.f22781f + ", transfer=" + this.f22782g + ", range=" + this.f22783h + "}";
    }
}
