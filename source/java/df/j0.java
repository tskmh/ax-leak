package df;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class j0 extends a1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f12332e = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12333a;
    public final BigInteger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f12334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f12335d;

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final BigInteger f12336e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final BigInteger f12337f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f12338a;
        public BigInteger b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f12339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d f12340d;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            f12336e = bigIntegerValueOf;
            f12337f = bigIntegerValueOf.pow(256);
        }

        public j0 a() throws GeneralSecurityException {
            Integer num = this.f12338a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.b == null) {
                throw new GeneralSecurityException("publicExponent is not set");
            }
            if (this.f12339c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f12340d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.f12338a));
            }
            f(this.b);
            return new j0(this.f12338a.intValue(), this.b, this.f12340d, this.f12339c);
        }

        public b b(c cVar) {
            this.f12339c = cVar;
            return this;
        }

        public b c(int i10) {
            this.f12338a = Integer.valueOf(i10);
            return this;
        }

        public b d(BigInteger bigInteger) {
            this.b = bigInteger;
            return this;
        }

        public b e(d dVar) {
            this.f12340d = dVar;
            return this;
        }

        public final void f(BigInteger bigInteger) throws InvalidAlgorithmParameterException {
            int iCompareTo = bigInteger.compareTo(j0.f12332e);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f12336e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f12337f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }

        public b() {
            this.f12338a = null;
            this.b = j0.f12332e;
            this.f12339c = null;
            this.f12340d = d.f12346e;
        }
    }

    public static final class c {
        public static final c b = new c("SHA256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f12341c = new c("SHA384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f12342d = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12343a;

        public c(String str) {
            this.f12343a = str;
        }

        public String toString() {
            return this.f12343a;
        }
    }

    public static final class d {
        public static final d b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f12344c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f12345d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f12346e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12347a;

        public d(String str) {
            this.f12347a = str;
        }

        public String toString() {
            return this.f12347a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.x
    public boolean a() {
        return this.f12334c != d.f12346e;
    }

    public c c() {
        return this.f12335d;
    }

    public int d() {
        return this.f12333a;
    }

    public BigInteger e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return j0Var.d() == d() && Objects.equals(j0Var.e(), e()) && j0Var.f() == f() && j0Var.c() == c();
    }

    public d f() {
        return this.f12334c;
    }

    public int hashCode() {
        return Objects.hash(j0.class, Integer.valueOf(this.f12333a), this.b, this.f12334c, this.f12335d);
    }

    public String toString() {
        return "RSA SSA PKCS1 Parameters (variant: " + this.f12334c + ", hashType: " + this.f12335d + ", publicExponent: " + this.b + ", and " + this.f12333a + "-bit modulus)";
    }

    public j0(int i10, BigInteger bigInteger, d dVar, c cVar) {
        this.f12333a = i10;
        this.b = bigInteger;
        this.f12334c = dVar;
        this.f12335d = cVar;
    }
}
