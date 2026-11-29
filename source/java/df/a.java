package df;

import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a extends a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f12278a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f12279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f12280d;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f12281a;
        public c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f12282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f f12283d;

        public a a() throws GeneralSecurityException {
            e eVar = this.f12281a;
            if (eVar == null) {
                throw new GeneralSecurityException("signature encoding is not set");
            }
            c cVar = this.b;
            if (cVar == null) {
                throw new GeneralSecurityException("EC curve type is not set");
            }
            d dVar = this.f12282c;
            if (dVar == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            f fVar = this.f12283d;
            if (fVar == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (cVar == c.f12284c && dVar != d.b) {
                throw new GeneralSecurityException("NIST_P256 requires SHA256");
            }
            if (cVar == c.f12285d && dVar != d.f12288c && dVar != d.f12289d) {
                throw new GeneralSecurityException("NIST_P384 requires SHA384 or SHA512");
            }
            if (cVar != c.f12286e || dVar == d.f12289d) {
                return new a(eVar, cVar, dVar, fVar);
            }
            throw new GeneralSecurityException("NIST_P521 requires SHA512");
        }

        public b b(c cVar) {
            this.b = cVar;
            return this;
        }

        public b c(d dVar) {
            this.f12282c = dVar;
            return this;
        }

        public b d(e eVar) {
            this.f12281a = eVar;
            return this;
        }

        public b e(f fVar) {
            this.f12283d = fVar;
            return this;
        }

        public b() {
            this.f12281a = null;
            this.b = null;
            this.f12282c = null;
            this.f12283d = f.f12295e;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f12284c = new c("NIST_P256", ye.g.f37792a);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f12285d = new c("NIST_P384", ye.g.b);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f12286e = new c("NIST_P521", ye.g.f37793c);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12287a;
        public final ECParameterSpec b;

        public c(String str, ECParameterSpec eCParameterSpec) {
            this.f12287a = str;
            this.b = eCParameterSpec;
        }

        public ECParameterSpec a() {
            return this.b;
        }

        public String toString() {
            return this.f12287a;
        }
    }

    public static final class d {
        public static final d b = new d("SHA256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f12288c = new d("SHA384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f12289d = new d("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12290a;

        public d(String str) {
            this.f12290a = str;
        }

        public String toString() {
            return this.f12290a;
        }
    }

    public static final class e {
        public static final e b = new e("IEEE_P1363");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f12291c = new e("DER");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12292a;

        public e(String str) {
            this.f12292a = str;
        }

        public String toString() {
            return this.f12292a;
        }
    }

    public static final class f {
        public static final f b = new f("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f12293c = new f("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final f f12294d = new f("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final f f12295e = new f("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12296a;

        public f(String str) {
            this.f12296a = str;
        }

        public String toString() {
            return this.f12296a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.x
    public boolean a() {
        return this.f12280d != f.f12295e;
    }

    public c c() {
        return this.b;
    }

    public d d() {
        return this.f12279c;
    }

    public e e() {
        return this.f12278a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar.e() == e() && aVar.c() == c() && aVar.d() == d() && aVar.f() == f();
    }

    public f f() {
        return this.f12280d;
    }

    public int hashCode() {
        return Objects.hash(a.class, this.f12278a, this.b, this.f12279c, this.f12280d);
    }

    public String toString() {
        return "ECDSA Parameters (variant: " + this.f12280d + ", hashType: " + this.f12279c + ", encoding: " + this.f12278a + ", curve: " + this.b + ")";
    }

    public a(e eVar, c cVar, d dVar, f fVar) {
        this.f12278a = eVar;
        this.b = cVar;
        this.f12279c = dVar;
        this.f12280d = fVar;
    }
}
