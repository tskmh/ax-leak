package se;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class l extends se.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f31402a;
    public final gf.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.a f31403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f31404d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f31405a;
        public gf.c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f31406c;

        public l a() throws GeneralSecurityException {
            p pVar = this.f31405a;
            if (pVar == null || this.b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (pVar.d() != this.b.c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f31405a.a() && this.f31406c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f31405a.a() && this.f31406c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new l(this.f31405a, this.b, b(), this.f31406c);
        }

        public final gf.a b() {
            if (this.f31405a.f() == p.c.f31427d) {
                return ye.e0.f37780a;
            }
            if (this.f31405a.f() == p.c.f31426c) {
                return ye.e0.a(this.f31406c.intValue());
            }
            if (this.f31405a.f() == p.c.b) {
                return ye.e0.b(this.f31406c.intValue());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f31405a.f());
        }

        public b c(Integer num) {
            this.f31406c = num;
            return this;
        }

        public b d(gf.c cVar) {
            this.b = cVar;
            return this;
        }

        public b e(p pVar) {
            this.f31405a = pVar;
            return this;
        }

        public b() {
            this.f31405a = null;
            this.b = null;
            this.f31406c = null;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.l
    public Integer a() {
        return this.f31404d;
    }

    public gf.c c() {
        return this.b;
    }

    public gf.a d() {
        return this.f31403c;
    }

    public p e() {
        return this.f31402a;
    }

    public l(p pVar, gf.c cVar, gf.a aVar, Integer num) {
        this.f31402a = pVar;
        this.b = cVar;
        this.f31403c = aVar;
        this.f31404d = num;
    }
}
