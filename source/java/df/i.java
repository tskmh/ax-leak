package df;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class i extends a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12324a;

    public static final class a {
        public static final a b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f12325c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f12326d = new a("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f12327e = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12328a;

        public a(String str) {
            this.f12328a = str;
        }

        public String toString() {
            return this.f12328a;
        }
    }

    public i(a aVar) {
        this.f12324a = aVar;
    }

    public static i b(a aVar) {
        return new i(aVar);
    }

    @Override // re.x
    public boolean a() {
        return this.f12324a != a.f12327e;
    }

    public a c() {
        return this.f12324a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof i) && ((i) obj).c() == c();
    }

    public int hashCode() {
        return Objects.hash(i.class, this.f12324a);
    }

    public String toString() {
        return "Ed25519 Parameters (variant: " + this.f12324a + ")";
    }
}
