package se;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class v extends se.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f31478a;
    public final gf.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.a f31479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f31480d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public z f31481a;
        public gf.c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f31482c;

        public v a() throws GeneralSecurityException {
            z zVar = this.f31481a;
            if (zVar == null || this.b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (zVar.c() != this.b.c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f31481a.a() && this.f31482c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f31481a.a() && this.f31482c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new v(this.f31481a, this.b, b(), this.f31482c);
        }

        public final gf.a b() {
            if (this.f31481a.d() == z.c.f31489d) {
                return ye.e0.f37780a;
            }
            if (this.f31481a.d() == z.c.f31488c) {
                return ye.e0.a(this.f31482c.intValue());
            }
            if (this.f31481a.d() == z.c.b) {
                return ye.e0.b(this.f31482c.intValue());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f31481a.d());
        }

        public b c(Integer num) {
            this.f31482c = num;
            return this;
        }

        public b d(gf.c cVar) {
            this.b = cVar;
            return this;
        }

        public b e(z zVar) {
            this.f31481a = zVar;
            return this;
        }

        public b() {
            this.f31481a = null;
            this.b = null;
            this.f31482c = null;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.l
    public Integer a() {
        return this.f31480d;
    }

    public gf.c c() {
        return this.b;
    }

    public gf.a d() {
        return this.f31479c;
    }

    public z e() {
        return this.f31478a;
    }

    public v(z zVar, gf.c cVar, gf.a aVar, Integer num) {
        this.f31478a = zVar;
        this.b = cVar;
        this.f31479c = aVar;
        this.f31480d = num;
    }
}
