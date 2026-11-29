package ze;

import java.security.GeneralSecurityException;
import ye.e0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class i extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f39295a;
    public final gf.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.a f39296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f39297d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f39298a;
        public gf.c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f39299c;

        public i a() throws GeneralSecurityException {
            o oVar = this.f39298a;
            if (oVar == null || this.b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (oVar.e() != this.b.c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f39298a.a() && this.f39299c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f39298a.a() && this.f39299c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new i(this.f39298a, this.b, b(), this.f39299c);
        }

        public final gf.a b() {
            if (this.f39298a.g() == o.d.f39318e) {
                return e0.f37780a;
            }
            if (this.f39298a.g() == o.d.f39317d || this.f39298a.g() == o.d.f39316c) {
                return e0.a(this.f39299c.intValue());
            }
            if (this.f39298a.g() == o.d.b) {
                return e0.b(this.f39299c.intValue());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.f39298a.g());
        }

        public b c(Integer num) {
            this.f39299c = num;
            return this;
        }

        public b d(gf.c cVar) {
            this.b = cVar;
            return this;
        }

        public b e(o oVar) {
            this.f39298a = oVar;
            return this;
        }

        public b() {
            this.f39298a = null;
            this.b = null;
            this.f39299c = null;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.l
    public Integer a() {
        return this.f39297d;
    }

    public gf.c c() {
        return this.b;
    }

    public gf.a d() {
        return this.f39296c;
    }

    public o e() {
        return this.f39295a;
    }

    public i(o oVar, gf.c cVar, gf.a aVar, Integer num) {
        this.f39295a = oVar;
        this.b = cVar;
        this.f39296c = aVar;
        this.f39297d = num;
    }
}
