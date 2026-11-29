package n0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class m extends a2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25076a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f25082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f25084j;

    public m(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f25076a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.b = str;
        this.f25077c = i11;
        this.f25078d = i12;
        this.f25079e = i13;
        this.f25080f = i14;
        this.f25081g = i15;
        this.f25082h = i16;
        this.f25083i = i17;
        this.f25084j = i18;
    }

    @Override // n0.a2.c
    public int b() {
        return this.f25082h;
    }

    @Override // n0.a2.c
    public int c() {
        return this.f25077c;
    }

    @Override // n0.a2.c
    public int d() {
        return this.f25083i;
    }

    @Override // n0.a2.c
    public int e() {
        return this.f25076a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a2.c) {
            a2.c cVar = (a2.c) obj;
            if (this.f25076a == cVar.e() && this.b.equals(cVar.i()) && this.f25077c == cVar.c() && this.f25078d == cVar.f() && this.f25079e == cVar.l() && this.f25080f == cVar.h() && this.f25081g == cVar.j() && this.f25082h == cVar.b() && this.f25083i == cVar.d() && this.f25084j == cVar.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.a2.c
    public int f() {
        return this.f25078d;
    }

    @Override // n0.a2.c
    public int g() {
        return this.f25084j;
    }

    @Override // n0.a2.c
    public int h() {
        return this.f25080f;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f25076a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f25077c) * 1000003) ^ this.f25078d) * 1000003) ^ this.f25079e) * 1000003) ^ this.f25080f) * 1000003) ^ this.f25081g) * 1000003) ^ this.f25082h) * 1000003) ^ this.f25083i) * 1000003) ^ this.f25084j;
    }

    @Override // n0.a2.c
    public String i() {
        return this.b;
    }

    @Override // n0.a2.c
    public int j() {
        return this.f25081g;
    }

    @Override // n0.a2.c
    public int l() {
        return this.f25079e;
    }

    public String toString() {
        return "VideoProfileProxy{codec=" + this.f25076a + ", mediaType=" + this.b + ", bitrate=" + this.f25077c + ", frameRate=" + this.f25078d + ", width=" + this.f25079e + ", height=" + this.f25080f + ", profile=" + this.f25081g + ", bitDepth=" + this.f25082h + ", chromaSubsampling=" + this.f25083i + ", hdrFormat=" + this.f25084j + "}";
    }
}
