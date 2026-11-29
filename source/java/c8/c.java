package c8;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f4899a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z7.d<?> f4900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z7.g<?, byte[]> f4901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z7.c f4902e;

    public static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f4903a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public z7.d<?> f4904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public z7.g<?, byte[]> f4905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public z7.c f4906e;

        @Override // c8.n.a
        public n a() {
            o oVar = this.f4903a;
            String str = BuildConfig.FLAVOR;
            if (oVar == null) {
                str = BuildConfig.FLAVOR + " transportContext";
            }
            if (this.b == null) {
                str = str + " transportName";
            }
            if (this.f4904c == null) {
                str = str + " event";
            }
            if (this.f4905d == null) {
                str = str + " transformer";
            }
            if (this.f4906e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f4903a, this.b, this.f4904c, this.f4905d, this.f4906e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // c8.n.a
        public n.a b(z7.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f4906e = cVar;
            return this;
        }

        @Override // c8.n.a
        public n.a c(z7.d<?> dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f4904c = dVar;
            return this;
        }

        @Override // c8.n.a
        public n.a d(z7.g<?, byte[]> gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f4905d = gVar;
            return this;
        }

        @Override // c8.n.a
        public n.a e(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f4903a = oVar;
            return this;
        }

        @Override // c8.n.a
        public n.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.b = str;
            return this;
        }
    }

    @Override // c8.n
    public z7.c b() {
        return this.f4902e;
    }

    @Override // c8.n
    public z7.d<?> c() {
        return this.f4900c;
    }

    @Override // c8.n
    public z7.g<?, byte[]> e() {
        return this.f4901d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f4899a.equals(nVar.f()) && this.b.equals(nVar.g()) && this.f4900c.equals(nVar.c()) && this.f4901d.equals(nVar.e()) && this.f4902e.equals(nVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // c8.n
    public o f() {
        return this.f4899a;
    }

    @Override // c8.n
    public String g() {
        return this.b;
    }

    public int hashCode() {
        return ((((((((this.f4899a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f4900c.hashCode()) * 1000003) ^ this.f4901d.hashCode()) * 1000003) ^ this.f4902e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f4899a + ", transportName=" + this.b + ", event=" + this.f4900c + ", transformer=" + this.f4901d + ", encoding=" + this.f4902e + "}";
    }

    public c(o oVar, String str, z7.d<?> dVar, z7.g<?, byte[]> gVar, z7.c cVar) {
        this.f4899a = oVar;
        this.b = str;
        this.f4900c = dVar;
        this.f4901d = gVar;
        this.f4902e = cVar;
    }
}
