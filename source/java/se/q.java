package se;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class q extends se.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f31432a;
    public final gf.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.a f31433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f31434d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u f31435a;
        public gf.c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f31436c;

        public q a() throws GeneralSecurityException {
            u uVar = this.f31435a;
            if (uVar == null || this.b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (uVar.d() != this.b.c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f31435a.a() && this.f31436c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f31435a.a() && this.f31436c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new q(this.f31435a, this.b, b(), this.f31436c);
        }

        public final gf.a b() {
            if (this.f31435a.f() == u.c.f31462d) {
                return ye.e0.f37780a;
            }
            if (this.f31435a.f() == u.c.f31461c) {
                return ye.e0.a(this.f31436c.intValue());
            }
            if (this.f31435a.f() == u.c.b) {
                return ye.e0.b(this.f31436c.intValue());
            }
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f31435a.f());
        }

        public b c(Integer num) {
            this.f31436c = num;
            return this;
        }

        public b d(gf.c cVar) {
            this.b = cVar;
            return this;
        }

        public b e(u uVar) {
            this.f31435a = uVar;
            return this;
        }

        public b() {
            this.f31435a = null;
            this.b = null;
            this.f31436c = null;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.l
    public Integer a() {
        return this.f31434d;
    }

    public gf.c c() {
        return this.b;
    }

    public gf.a d() {
        return this.f31433c;
    }

    public u e() {
        return this.f31432a;
    }

    public q(u uVar, gf.c cVar, gf.a aVar, Integer num) {
        this.f31432a = uVar;
        this.b = cVar;
        this.f31433c = aVar;
        this.f31434d = num;
    }
}
