package se;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class u0 extends se.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f31464a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f31465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final se.c f31466d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f31467a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f31468c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public se.c f31469d;

        public static boolean b(c cVar, se.c cVar2) {
            if (cVar.equals(c.b) && (cVar2 instanceof u)) {
                return true;
            }
            if (cVar.equals(c.f31471d) && (cVar2 instanceof e0)) {
                return true;
            }
            if (cVar.equals(c.f31470c) && (cVar2 instanceof t1)) {
                return true;
            }
            if (cVar.equals(c.f31472e) && (cVar2 instanceof k)) {
                return true;
            }
            if (cVar.equals(c.f31473f) && (cVar2 instanceof p)) {
                return true;
            }
            return cVar.equals(c.f31474g) && (cVar2 instanceof z);
        }

        public u0 a() throws GeneralSecurityException {
            if (this.f31467a == null) {
                this.f31467a = d.f31476c;
            }
            if (this.b == null) {
                throw new GeneralSecurityException("kekUri must be set");
            }
            if (this.f31468c == null) {
                throw new GeneralSecurityException("dekParsingStrategy must be set");
            }
            se.c cVar = this.f31469d;
            if (cVar == null) {
                throw new GeneralSecurityException("dekParametersForNewKeys must be set");
            }
            if (cVar.a()) {
                throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
            }
            if (b(this.f31468c, this.f31469d)) {
                return new u0(this.f31467a, this.b, this.f31468c, this.f31469d);
            }
            throw new GeneralSecurityException("Cannot use parsing strategy " + this.f31468c.toString() + " when new keys are picked according to " + this.f31469d + ".");
        }

        public b c(se.c cVar) {
            this.f31469d = cVar;
            return this;
        }

        public b d(c cVar) {
            this.f31468c = cVar;
            return this;
        }

        public b e(String str) {
            this.b = str;
            return this;
        }

        public b f(d dVar) {
            this.f31467a = dVar;
            return this;
        }

        public b() {
        }
    }

    public static final class c {
        public static final c b = new c("ASSUME_AES_GCM");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f31470c = new c("ASSUME_XCHACHA20POLY1305");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f31471d = new c("ASSUME_CHACHA20POLY1305");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f31472e = new c("ASSUME_AES_CTR_HMAC");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f31473f = new c("ASSUME_AES_EAX");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f31474g = new c("ASSUME_AES_GCM_SIV");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f31475a;

        public c(String str) {
            this.f31475a = str;
        }

        public String toString() {
            return this.f31475a;
        }
    }

    public static final class d {
        public static final d b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f31476c = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f31477a;

        public d(String str) {
            this.f31477a = str;
        }

        public String toString() {
            return this.f31477a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.x
    public boolean a() {
        return this.f31464a != d.f31476c;
    }

    public se.c c() {
        return this.f31466d;
    }

    public String d() {
        return this.b;
    }

    public d e() {
        return this.f31464a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return u0Var.f31465c.equals(this.f31465c) && u0Var.f31466d.equals(this.f31466d) && u0Var.b.equals(this.b) && u0Var.f31464a.equals(this.f31464a);
    }

    public int hashCode() {
        return Objects.hash(u0.class, this.b, this.f31465c, this.f31466d, this.f31464a);
    }

    public String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.b + ", dekParsingStrategy: " + this.f31465c + ", dekParametersForNewKeys: " + this.f31466d + ", variant: " + this.f31464a + ")";
    }

    public u0(d dVar, String str, c cVar, se.c cVar2) {
        this.f31464a = dVar;
        this.b = str;
        this.f31465c = cVar;
        this.f31466d = cVar2;
    }
}
