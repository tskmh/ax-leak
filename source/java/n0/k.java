package n0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class k extends a2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25045a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25049f;

    public k(int i10, String str, int i11, int i12, int i13, int i14) {
        this.f25045a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.b = str;
        this.f25046c = i11;
        this.f25047d = i12;
        this.f25048e = i13;
        this.f25049f = i14;
    }

    @Override // n0.a2.a
    public int b() {
        return this.f25046c;
    }

    @Override // n0.a2.a
    public int c() {
        return this.f25048e;
    }

    @Override // n0.a2.a
    public int d() {
        return this.f25045a;
    }

    @Override // n0.a2.a
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a2.a) {
            a2.a aVar = (a2.a) obj;
            if (this.f25045a == aVar.d() && this.b.equals(aVar.e()) && this.f25046c == aVar.b() && this.f25047d == aVar.g() && this.f25048e == aVar.c() && this.f25049f == aVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.a2.a
    public int f() {
        return this.f25049f;
    }

    @Override // n0.a2.a
    public int g() {
        return this.f25047d;
    }

    public int hashCode() {
        return ((((((((((this.f25045a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f25046c) * 1000003) ^ this.f25047d) * 1000003) ^ this.f25048e) * 1000003) ^ this.f25049f;
    }

    public String toString() {
        return "AudioProfileProxy{codec=" + this.f25045a + ", mediaType=" + this.b + ", bitrate=" + this.f25046c + ", sampleRate=" + this.f25047d + ", channels=" + this.f25048e + ", profile=" + this.f25049f + "}";
    }
}
