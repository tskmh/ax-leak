package dg;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a extends d {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f12430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f12433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f12434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12435h;

    public static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12436a;
        public c.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f12437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f12438d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f12439e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f12440f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f12441g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f12442h;

        @Override // dg.d.a
        public d a() {
            if (this.f12442h == 3 && this.b != null) {
                return new a(this.f12436a, this.b, this.f12437c, this.f12438d, this.f12439e, this.f12440f, this.f12441g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.b == null) {
                sb2.append(" registrationStatus");
            }
            if ((this.f12442h & 1) == 0) {
                sb2.append(" expiresInSecs");
            }
            if ((this.f12442h & 2) == 0) {
                sb2.append(" tokenCreationEpochInSecs");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // dg.d.a
        public d.a b(String str) {
            this.f12437c = str;
            return this;
        }

        @Override // dg.d.a
        public d.a c(long j10) {
            this.f12439e = j10;
            this.f12442h = (byte) (this.f12442h | 1);
            return this;
        }

        @Override // dg.d.a
        public d.a d(String str) {
            this.f12436a = str;
            return this;
        }

        @Override // dg.d.a
        public d.a e(String str) {
            this.f12441g = str;
            return this;
        }

        @Override // dg.d.a
        public d.a f(String str) {
            this.f12438d = str;
            return this;
        }

        @Override // dg.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.b = aVar;
            return this;
        }

        @Override // dg.d.a
        public d.a h(long j10) {
            this.f12440f = j10;
            this.f12442h = (byte) (this.f12442h | 2);
            return this;
        }

        public b() {
        }

        public b(d dVar) {
            this.f12436a = dVar.d();
            this.b = dVar.g();
            this.f12437c = dVar.b();
            this.f12438d = dVar.f();
            this.f12439e = dVar.c();
            this.f12440f = dVar.h();
            this.f12441g = dVar.e();
            this.f12442h = (byte) 3;
        }
    }

    @Override // dg.d
    public String b() {
        return this.f12431d;
    }

    @Override // dg.d
    public long c() {
        return this.f12433f;
    }

    @Override // dg.d
    public String d() {
        return this.b;
    }

    @Override // dg.d
    public String e() {
        return this.f12435h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str4 = this.b;
            if (str4 != null ? str4.equals(dVar.d()) : dVar.d() == null) {
                if (this.f12430c.equals(dVar.g()) && ((str = this.f12431d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f12432e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f12433f == dVar.c() && this.f12434g == dVar.h() && ((str3 = this.f12435h) != null ? str3.equals(dVar.e()) : dVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // dg.d
    public String f() {
        return this.f12432e;
    }

    @Override // dg.d
    @NonNull
    public c.a g() {
        return this.f12430c;
    }

    @Override // dg.d
    public long h() {
        return this.f12434g;
    }

    public int hashCode() {
        String str = this.b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f12430c.hashCode()) * 1000003;
        String str2 = this.f12431d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f12432e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f12433f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f12434g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f12435h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // dg.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.b + ", registrationStatus=" + this.f12430c + ", authToken=" + this.f12431d + ", refreshToken=" + this.f12432e + ", expiresInSecs=" + this.f12433f + ", tokenCreationEpochInSecs=" + this.f12434g + ", fisError=" + this.f12435h + "}";
    }

    public a(String str, c.a aVar, String str2, String str3, long j10, long j11, String str4) {
        this.b = str;
        this.f12430c = aVar;
        this.f12431d = str2;
        this.f12432e = str3;
        this.f12433f = j10;
        this.f12434g = j11;
        this.f12435h = str4;
    }
}
