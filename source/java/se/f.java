package se;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class f extends se.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31353a;
    public final gf.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.c f31354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gf.a f31355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f31356e;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f31357a;
        public gf.c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public gf.c f31358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f31359d;

        public f a() throws GeneralSecurityException {
            k kVar = this.f31357a;
            if (kVar == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            if (this.b == null || this.f31358c == null) {
                throw new GeneralSecurityException("Cannot build without key material");
            }
            if (kVar.c() != this.b.c()) {
                throw new GeneralSecurityException("AES key size mismatch");
            }
            if (this.f31357a.e() != this.f31358c.c()) {
                throw new GeneralSecurityException("HMAC key size mismatch");
            }
            if (this.f31357a.a() && this.f31359d == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f31357a.a() && this.f31359d != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new f(this.f31357a, this.b, this.f31358c, b(), this.f31359d);
        }

        public final gf.a b() {
            if (this.f31357a.h() == k.d.f31397d) {
                return ye.e0.f37780a;
            }
            if (this.f31357a.h() == k.d.f31396c) {
                return ye.e0.a(this.f31359d.intValue());
            }
            if (this.f31357a.h() == k.d.b) {
                return ye.e0.b(this.f31359d.intValue());
            }
            throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + this.f31357a.h());
        }

        public b c(gf.c cVar) {
            this.b = cVar;
            return this;
        }

        public b d(gf.c cVar) {
            this.f31358c = cVar;
            return this;
        }

        public b e(Integer num) {
            this.f31359d = num;
            return this;
        }

        public b f(k kVar) {
            this.f31357a = kVar;
            return this;
        }

        public b() {
            this.f31357a = null;
            this.b = null;
            this.f31358c = null;
            this.f31359d = null;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.l
    public Integer a() {
        return this.f31356e;
    }

    public gf.c c() {
        return this.b;
    }

    public gf.c d() {
        return this.f31354c;
    }

    public gf.a e() {
        return this.f31355d;
    }

    public k f() {
        return this.f31353a;
    }

    public f(k kVar, gf.c cVar, gf.c cVar2, gf.a aVar, Integer num) {
        this.f31353a = kVar;
        this.b = cVar;
        this.f31354c = cVar2;
        this.f31355d = aVar;
        this.f31356e = num;
    }
}
