package ze;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class o extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39305a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f39306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f39307d;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f39308a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f39309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d f39310d;

        public static void f(int i10, c cVar) throws GeneralSecurityException {
            if (i10 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
            }
            if (cVar == c.b) {
                if (i10 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f39311c) {
                if (i10 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f39312d) {
                if (i10 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i10)));
                }
            } else if (cVar == c.f39313e) {
                if (i10 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i10)));
                }
            } else {
                if (cVar != c.f39314f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (i10 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i10)));
                }
            }
        }

        public o a() throws GeneralSecurityException {
            Integer num = this.f39308a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f39309c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f39310d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f39308a));
            }
            f(this.b.intValue(), this.f39309c);
            return new o(this.f39308a.intValue(), this.b.intValue(), this.f39310d, this.f39309c);
        }

        public b b(c cVar) {
            this.f39309c = cVar;
            return this;
        }

        public b c(int i10) {
            this.f39308a = Integer.valueOf(i10);
            return this;
        }

        public b d(int i10) {
            this.b = Integer.valueOf(i10);
            return this;
        }

        public b e(d dVar) {
            this.f39310d = dVar;
            return this;
        }

        public b() {
            this.f39308a = null;
            this.b = null;
            this.f39309c = null;
            this.f39310d = d.f39318e;
        }
    }

    public static final class c {
        public static final c b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f39311c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f39312d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f39313e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f39314f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f39315a;

        public c(String str) {
            this.f39315a = str;
        }

        public String toString() {
            return this.f39315a;
        }
    }

    public static final class d {
        public static final d b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f39316c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f39317d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f39318e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f39319a;

        public d(String str) {
            this.f39319a = str;
        }

        public String toString() {
            return this.f39319a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.x
    public boolean a() {
        return this.f39306c != d.f39318e;
    }

    public int c() {
        return this.b;
    }

    public c d() {
        return this.f39307d;
    }

    public int e() {
        return this.f39305a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return oVar.e() == e() && oVar.f() == f() && oVar.g() == g() && oVar.d() == d();
    }

    public int f() {
        d dVar = this.f39306c;
        if (dVar == d.f39318e) {
            return c();
        }
        if (dVar != d.b && dVar != d.f39316c && dVar != d.f39317d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iC = c();
        return iC + 5;
    }

    public d g() {
        return this.f39306c;
    }

    public int hashCode() {
        return Objects.hash(o.class, Integer.valueOf(this.f39305a), Integer.valueOf(this.b), this.f39306c, this.f39307d);
    }

    public String toString() {
        return "HMAC Parameters (variant: " + this.f39306c + ", hashType: " + this.f39307d + ", " + this.b + "-byte tags, and " + this.f39305a + "-byte key)";
    }

    public o(int i10, int i11, d dVar, c cVar) {
        this.f39305a = i10;
        this.b = i11;
        this.f39306c = dVar;
        this.f39307d = cVar;
    }
}
