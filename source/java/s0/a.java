package s0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31140a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f31141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f31142d;

    public a(float f10, float f11, float f12, float f13) {
        this.f31140a = f10;
        this.b = f11;
        this.f31141c = f12;
        this.f31142d = f13;
    }

    @Override // s0.h, g0.z2
    public float a() {
        return this.b;
    }

    @Override // s0.h, g0.z2
    public float b() {
        return this.f31142d;
    }

    @Override // s0.h, g0.z2
    public float c() {
        return this.f31141c;
    }

    @Override // s0.h, g0.z2
    public float d() {
        return this.f31140a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (Float.floatToIntBits(this.f31140a) == Float.floatToIntBits(hVar.d()) && Float.floatToIntBits(this.b) == Float.floatToIntBits(hVar.a()) && Float.floatToIntBits(this.f31141c) == Float.floatToIntBits(hVar.c()) && Float.floatToIntBits(this.f31142d) == Float.floatToIntBits(hVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f31140a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.f31141c)) * 1000003) ^ Float.floatToIntBits(this.f31142d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f31140a + ", maxZoomRatio=" + this.b + ", minZoomRatio=" + this.f31141c + ", linearZoom=" + this.f31142d + "}";
    }
}
