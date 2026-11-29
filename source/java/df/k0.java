package df;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class k0 extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f12348a;
    public final gf.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.b f12349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gf.b f12350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final gf.b f12351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final gf.b f12352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gf.b f12353g;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l0 f12354a;
        public gf.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public gf.b f12355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public gf.b f12356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public gf.b f12357e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public gf.b f12358f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public gf.b f12359g;

        public k0 a() throws GeneralSecurityException {
            l0 l0Var = this.f12354a;
            if (l0Var == null) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
            }
            if (this.f12355c == null || this.f12356d == null) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (this.b == null) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (this.f12357e == null || this.f12358f == null) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (this.f12359g == null) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger bigIntegerE = l0Var.e().e();
            BigInteger bigIntegerD = this.f12354a.d();
            BigInteger bigIntegerB = this.f12355c.b(re.j.a());
            BigInteger bigIntegerB2 = this.f12356d.b(re.j.a());
            BigInteger bigIntegerB3 = this.b.b(re.j.a());
            BigInteger bigIntegerB4 = this.f12357e.b(re.j.a());
            BigInteger bigIntegerB5 = this.f12358f.b(re.j.a());
            BigInteger bigIntegerB6 = this.f12359g.b(re.j.a());
            if (!bigIntegerB.isProbablePrime(10)) {
                throw new GeneralSecurityException("p is not a prime");
            }
            if (!bigIntegerB2.isProbablePrime(10)) {
                throw new GeneralSecurityException("q is not a prime");
            }
            if (!bigIntegerB.multiply(bigIntegerB2).equals(bigIntegerD)) {
                throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
            }
            BigInteger bigInteger = BigInteger.ONE;
            BigInteger bigIntegerSubtract = bigIntegerB.subtract(bigInteger);
            BigInteger bigIntegerSubtract2 = bigIntegerB2.subtract(bigInteger);
            if (!bigIntegerE.multiply(bigIntegerB3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
                throw new GeneralSecurityException("D is invalid.");
            }
            if (!bigIntegerE.multiply(bigIntegerB4).mod(bigIntegerSubtract).equals(bigInteger)) {
                throw new GeneralSecurityException("dP is invalid.");
            }
            if (!bigIntegerE.multiply(bigIntegerB5).mod(bigIntegerSubtract2).equals(bigInteger)) {
                throw new GeneralSecurityException("dQ is invalid.");
            }
            if (bigIntegerB2.multiply(bigIntegerB6).mod(bigIntegerB).equals(bigInteger)) {
                return new k0(this.f12354a, this.f12355c, this.f12356d, this.b, this.f12357e, this.f12358f, this.f12359g);
            }
            throw new GeneralSecurityException("qInv is invalid.");
        }

        public b b(gf.b bVar) {
            this.f12359g = bVar;
            return this;
        }

        public b c(gf.b bVar, gf.b bVar2) {
            this.f12357e = bVar;
            this.f12358f = bVar2;
            return this;
        }

        public b d(gf.b bVar, gf.b bVar2) {
            this.f12355c = bVar;
            this.f12356d = bVar2;
            return this;
        }

        public b e(gf.b bVar) {
            this.b = bVar;
            return this;
        }

        public b f(l0 l0Var) {
            this.f12354a = l0Var;
            return this;
        }

        public b() {
            this.f12354a = null;
            this.b = null;
            this.f12355c = null;
            this.f12356d = null;
            this.f12357e = null;
            this.f12358f = null;
            this.f12359g = null;
        }
    }

    public static b d() {
        return new b();
    }

    public gf.b e() {
        return this.f12353g;
    }

    public j0 f() {
        return this.f12348a.e();
    }

    public gf.b g() {
        return this.f12351e;
    }

    public gf.b h() {
        return this.f12352f;
    }

    public gf.b i() {
        return this.f12349c;
    }

    public gf.b j() {
        return this.f12350d;
    }

    public gf.b k() {
        return this.b;
    }

    @Override // df.b1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public l0 c() {
        return this.f12348a;
    }

    public k0(l0 l0Var, gf.b bVar, gf.b bVar2, gf.b bVar3, gf.b bVar4, gf.b bVar5, gf.b bVar6) {
        this.f12348a = l0Var;
        this.f12349c = bVar;
        this.f12350d = bVar2;
        this.b = bVar3;
        this.f12351e = bVar4;
        this.f12352f = bVar5;
        this.f12353g = bVar6;
    }
}
