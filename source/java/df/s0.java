package df;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class s0 extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f12398a;
    public final gf.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.b f12399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gf.b f12400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final gf.b f12401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final gf.b f12402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gf.b f12403g;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public t0 f12404a;
        public gf.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public gf.b f12405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public gf.b f12406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public gf.b f12407e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public gf.b f12408f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public gf.b f12409g;

        public s0 a() throws GeneralSecurityException {
            t0 t0Var = this.f12404a;
            if (t0Var == null) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
            }
            if (this.f12405c == null || this.f12406d == null) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (this.b == null) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (this.f12407e == null || this.f12408f == null) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (this.f12409g == null) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger bigIntegerE = t0Var.e().e();
            BigInteger bigIntegerD = this.f12404a.d();
            BigInteger bigIntegerB = this.f12405c.b(re.j.a());
            BigInteger bigIntegerB2 = this.f12406d.b(re.j.a());
            BigInteger bigIntegerB3 = this.b.b(re.j.a());
            BigInteger bigIntegerB4 = this.f12407e.b(re.j.a());
            BigInteger bigIntegerB5 = this.f12408f.b(re.j.a());
            BigInteger bigIntegerB6 = this.f12409g.b(re.j.a());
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
                return new s0(this.f12404a, this.f12405c, this.f12406d, this.b, this.f12407e, this.f12408f, this.f12409g);
            }
            throw new GeneralSecurityException("qInv is invalid.");
        }

        public b b(gf.b bVar) {
            this.f12409g = bVar;
            return this;
        }

        public b c(gf.b bVar, gf.b bVar2) {
            this.f12407e = bVar;
            this.f12408f = bVar2;
            return this;
        }

        public b d(gf.b bVar, gf.b bVar2) {
            this.f12405c = bVar;
            this.f12406d = bVar2;
            return this;
        }

        public b e(gf.b bVar) {
            this.b = bVar;
            return this;
        }

        public b f(t0 t0Var) {
            this.f12404a = t0Var;
            return this;
        }

        public b() {
            this.f12404a = null;
            this.b = null;
            this.f12405c = null;
            this.f12406d = null;
            this.f12407e = null;
            this.f12408f = null;
            this.f12409g = null;
        }
    }

    public static b d() {
        return new b();
    }

    public gf.b e() {
        return this.f12403g;
    }

    public r0 f() {
        return this.f12398a.e();
    }

    public gf.b g() {
        return this.f12401e;
    }

    public gf.b h() {
        return this.f12402f;
    }

    public gf.b i() {
        return this.f12399c;
    }

    public gf.b j() {
        return this.f12400d;
    }

    public gf.b k() {
        return this.b;
    }

    @Override // df.b1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public t0 c() {
        return this.f12398a;
    }

    public s0(t0 t0Var, gf.b bVar, gf.b bVar2, gf.b bVar3, gf.b bVar4, gf.b bVar5, gf.b bVar6) {
        this.f12398a = t0Var;
        this.f12399c = bVar;
        this.f12400d = bVar2;
        this.b = bVar3;
        this.f12401e = bVar4;
        this.f12402f = bVar5;
        this.f12403g = bVar6;
    }
}
