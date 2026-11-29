package se;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class k extends se.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31381a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f31384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f31385f;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f31386a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f31387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f31388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f31389e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f31390f;

        public static void h(int i10, c cVar) throws GeneralSecurityException {
            if (cVar == c.b) {
                if (i10 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f31391c) {
                if (i10 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f31392d) {
                if (i10 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i10)));
                }
            } else if (cVar == c.f31393e) {
                if (i10 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i10)));
                }
            } else {
                if (cVar != c.f31394f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                }
                if (i10 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i10)));
                }
            }
        }

        public k a() throws GeneralSecurityException {
            if (this.f31386a == null) {
                throw new GeneralSecurityException("AES key size is not set");
            }
            if (this.b == null) {
                throw new GeneralSecurityException("HMAC key size is not set");
            }
            if (this.f31387c == null) {
                throw new GeneralSecurityException("iv size is not set");
            }
            Integer num = this.f31388d;
            if (num == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f31389e == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f31390f == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            h(num.intValue(), this.f31389e);
            return new k(this.f31386a.intValue(), this.b.intValue(), this.f31387c.intValue(), this.f31388d.intValue(), this.f31390f, this.f31389e);
        }

        public b b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f31386a = Integer.valueOf(i10);
            return this;
        }

        public b c(c cVar) {
            this.f31389e = cVar;
            return this;
        }

        public b d(int i10) throws InvalidAlgorithmParameterException {
            if (i10 < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i10)));
            }
            this.b = Integer.valueOf(i10);
            return this;
        }

        public b e(int i10) throws GeneralSecurityException {
            if (i10 < 12 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i10)));
            }
            this.f31387c = Integer.valueOf(i10);
            return this;
        }

        public b f(int i10) throws GeneralSecurityException {
            if (i10 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
            }
            this.f31388d = Integer.valueOf(i10);
            return this;
        }

        public b g(d dVar) {
            this.f31390f = dVar;
            return this;
        }

        public b() {
            this.f31386a = null;
            this.b = null;
            this.f31387c = null;
            this.f31388d = null;
            this.f31389e = null;
            this.f31390f = d.f31397d;
        }
    }

    public static final class c {
        public static final c b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f31391c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f31392d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f31393e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f31394f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f31395a;

        public c(String str) {
            this.f31395a = str;
        }

        public String toString() {
            return this.f31395a;
        }
    }

    public static final class d {
        public static final d b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f31396c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f31397d = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f31398a;

        public d(String str) {
            this.f31398a = str;
        }

        public String toString() {
            return this.f31398a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.x
    public boolean a() {
        return this.f31384e != d.f31397d;
    }

    public int c() {
        return this.f31381a;
    }

    public c d() {
        return this.f31385f;
    }

    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.c() == c() && kVar.e() == e() && kVar.f() == f() && kVar.g() == g() && kVar.h() == h() && kVar.d() == d();
    }

    public int f() {
        return this.f31382c;
    }

    public int g() {
        return this.f31383d;
    }

    public d h() {
        return this.f31384e;
    }

    public int hashCode() {
        return Objects.hash(k.class, Integer.valueOf(this.f31381a), Integer.valueOf(this.b), Integer.valueOf(this.f31382c), Integer.valueOf(this.f31383d), this.f31384e, this.f31385f);
    }

    public String toString() {
        return "AesCtrHmacAead Parameters (variant: " + this.f31384e + ", hashType: " + this.f31385f + ", " + this.f31382c + "-byte IV, and " + this.f31383d + "-byte tags, and " + this.f31381a + "-byte AES key, and " + this.b + "-byte HMAC key)";
    }

    public k(int i10, int i11, int i12, int i13, d dVar, c cVar) {
        this.f31381a = i10;
        this.b = i11;
        this.f31382c = i12;
        this.f31383d = i13;
        this.f31384e = dVar;
        this.f31385f = cVar;
    }
}
