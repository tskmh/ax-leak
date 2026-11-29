package df;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class r0 extends a1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f12378g = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12379a;
    public final BigInteger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f12380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f12381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f12382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12383f;

    public static final class b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final BigInteger f12384g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final BigInteger f12385h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f12386a;
        public BigInteger b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f12387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f12388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f12389e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f12390f;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            f12384g = bigIntegerValueOf;
            f12385h = bigIntegerValueOf.pow(256);
        }

        public r0 a() throws GeneralSecurityException {
            Integer num = this.f12386a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.b == null) {
                throw new GeneralSecurityException("publicExponent is not set");
            }
            if (this.f12387c == null) {
                throw new GeneralSecurityException("signature hash type is not set");
            }
            if (this.f12388d == null) {
                throw new GeneralSecurityException("mgf1 hash type is not set");
            }
            if (this.f12390f == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (this.f12389e == null) {
                throw new GeneralSecurityException("salt length is not set");
            }
            if (num.intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.f12386a, 2048));
            }
            if (this.f12387c != this.f12388d) {
                throw new GeneralSecurityException("MGF1 hash is different from signature hash");
            }
            h(this.b);
            return new r0(this.f12386a.intValue(), this.b, this.f12390f, this.f12387c, this.f12388d, this.f12389e.intValue());
        }

        public b b(c cVar) {
            this.f12388d = cVar;
            return this;
        }

        public b c(int i10) {
            this.f12386a = Integer.valueOf(i10);
            return this;
        }

        public b d(BigInteger bigInteger) {
            this.b = bigInteger;
            return this;
        }

        public b e(int i10) throws GeneralSecurityException {
            if (i10 < 0) {
                throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i10)));
            }
            this.f12389e = Integer.valueOf(i10);
            return this;
        }

        public b f(c cVar) {
            this.f12387c = cVar;
            return this;
        }

        public b g(d dVar) {
            this.f12390f = dVar;
            return this;
        }

        public final void h(BigInteger bigInteger) throws InvalidAlgorithmParameterException {
            int iCompareTo = bigInteger.compareTo(r0.f12378g);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f12384g).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f12385h) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }

        public b() {
            this.f12386a = null;
            this.b = r0.f12378g;
            this.f12387c = null;
            this.f12388d = null;
            this.f12389e = null;
            this.f12390f = d.f12396e;
        }
    }

    public static final class c {
        public static final c b = new c("SHA256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f12391c = new c("SHA384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f12392d = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12393a;

        public c(String str) {
            this.f12393a = str;
        }

        public String toString() {
            return this.f12393a;
        }
    }

    public static final class d {
        public static final d b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f12394c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f12395d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f12396e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12397a;

        public d(String str) {
            this.f12397a = str;
        }

        public String toString() {
            return this.f12397a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.x
    public boolean a() {
        return this.f12380c != d.f12396e;
    }

    public c c() {
        return this.f12382e;
    }

    public int d() {
        return this.f12379a;
    }

    public BigInteger e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return r0Var.d() == d() && Objects.equals(r0Var.e(), e()) && Objects.equals(r0Var.h(), h()) && Objects.equals(r0Var.g(), g()) && Objects.equals(r0Var.c(), c()) && r0Var.f() == f();
    }

    public int f() {
        return this.f12383f;
    }

    public c g() {
        return this.f12381d;
    }

    public d h() {
        return this.f12380c;
    }

    public int hashCode() {
        return Objects.hash(r0.class, Integer.valueOf(this.f12379a), this.b, this.f12380c, this.f12381d, this.f12382e, Integer.valueOf(this.f12383f));
    }

    public String toString() {
        return "RSA SSA PSS Parameters (variant: " + this.f12380c + ", signature hashType: " + this.f12381d + ", mgf1 hashType: " + this.f12382e + ", saltLengthBytes: " + this.f12383f + ", publicExponent: " + this.b + ", and " + this.f12379a + "-bit modulus)";
    }

    public r0(int i10, BigInteger bigInteger, d dVar, c cVar, c cVar2, int i11) {
        this.f12379a = i10;
        this.b = bigInteger;
        this.f12380c = dVar;
        this.f12381d = cVar;
        this.f12382e = cVar2;
        this.f12383f = i11;
    }
}
