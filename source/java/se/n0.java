package se;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class n0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31411a;
    public final a b;

    public static final class a {
        public static final a b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f31412c = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f31413a;

        public a(String str) {
            this.f31413a = str;
        }

        public String toString() {
            return this.f31413a;
        }
    }

    public n0(String str, a aVar) {
        this.f31411a = str;
        this.b = aVar;
    }

    public static n0 b(String str, a aVar) {
        return new n0(str, aVar);
    }

    @Override // re.x
    public boolean a() {
        return this.b != a.f31412c;
    }

    public String c() {
        return this.f31411a;
    }

    public a d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return n0Var.f31411a.equals(this.f31411a) && n0Var.b.equals(this.b);
    }

    public int hashCode() {
        return Objects.hash(n0.class, this.f31411a, this.b);
    }

    public String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.f31411a + ", variant: " + this.b + ")";
    }
}
