package ob;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27243a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f27245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f27246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f27247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f27248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f27249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f27250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f27251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f27252k;

    public e0(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l10, Long l11, Long l12, Boolean bool) {
        o9.s.f(str);
        o9.s.f(str2);
        o9.s.a(j10 >= 0);
        o9.s.a(j11 >= 0);
        o9.s.a(j12 >= 0);
        o9.s.a(j14 >= 0);
        this.f27243a = str;
        this.b = str2;
        this.f27244c = j10;
        this.f27245d = j11;
        this.f27246e = j12;
        this.f27247f = j13;
        this.f27248g = j14;
        this.f27249h = l10;
        this.f27250i = l11;
        this.f27251j = l12;
        this.f27252k = bool;
    }

    public final e0 a(long j10) {
        return new e0(this.f27243a, this.b, this.f27244c, this.f27245d, this.f27246e, j10, this.f27248g, this.f27249h, this.f27250i, this.f27251j, this.f27252k);
    }

    public final e0 b(long j10, long j11) {
        return new e0(this.f27243a, this.b, this.f27244c, this.f27245d, this.f27246e, this.f27247f, j10, Long.valueOf(j11), this.f27250i, this.f27251j, this.f27252k);
    }

    public final e0 c(Long l10, Long l11, Boolean bool) {
        return new e0(this.f27243a, this.b, this.f27244c, this.f27245d, this.f27246e, this.f27247f, this.f27248g, this.f27249h, l10, l11, bool);
    }
}
