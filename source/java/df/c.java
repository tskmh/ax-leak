package df;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class c extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final df.a f12299a;
    public final ECPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.a f12300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f12301d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public df.a f12302a;
        public ECPoint b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f12303c;

        public c a() throws GeneralSecurityException {
            df.a aVar = this.f12302a;
            if (aVar == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            ECPoint eCPoint = this.b;
            if (eCPoint == null) {
                throw new GeneralSecurityException("Cannot build without public point");
            }
            ye.g.b(eCPoint, aVar.c().a().getCurve());
            if (this.f12302a.a() && this.f12303c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f12302a.a() && this.f12303c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new c(this.f12302a, this.b, b(), this.f12303c);
        }

        public final gf.a b() {
            if (this.f12302a.f() == df.a.f.f12295e) {
                return ye.e0.f37780a;
            }
            if (this.f12302a.f() == df.a.f.f12294d || this.f12302a.f() == df.a.f.f12293c) {
                return ye.e0.a(this.f12303c.intValue());
            }
            if (this.f12302a.f() == df.a.f.b) {
                return ye.e0.b(this.f12303c.intValue());
            }
            throw new IllegalStateException("Unknown EcdsaParameters.Variant: " + this.f12302a.f());
        }

        public b c(Integer num) {
            this.f12303c = num;
            return this;
        }

        public b d(df.a aVar) {
            this.f12302a = aVar;
            return this;
        }

        public b e(ECPoint eCPoint) {
            this.b = eCPoint;
            return this;
        }

        public b() {
            this.f12302a = null;
            this.b = null;
            this.f12303c = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // re.l
    public Integer a() {
        return this.f12301d;
    }

    @Override // df.c1
    public gf.a b() {
        return this.f12300c;
    }

    public df.a d() {
        return this.f12299a;
    }

    public ECPoint e() {
        return this.b;
    }

    public c(df.a aVar, ECPoint eCPoint, gf.a aVar2, Integer num) {
        this.f12299a = aVar;
        this.b = eCPoint;
        this.f12300c = aVar2;
        this.f12301d = num;
    }
}
