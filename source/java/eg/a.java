package eg;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13482a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f13484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d.b f13485e;

    public static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f13486a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f13487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f f13488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d.b f13489e;

        @Override // eg.d.a
        public d a() {
            return new a(this.f13486a, this.b, this.f13487c, this.f13488d, this.f13489e);
        }

        @Override // eg.d.a
        public d.a b(f fVar) {
            this.f13488d = fVar;
            return this;
        }

        @Override // eg.d.a
        public d.a c(String str) {
            this.b = str;
            return this;
        }

        @Override // eg.d.a
        public d.a d(String str) {
            this.f13487c = str;
            return this;
        }

        @Override // eg.d.a
        public d.a e(d.b bVar) {
            this.f13489e = bVar;
            return this;
        }

        @Override // eg.d.a
        public d.a f(String str) {
            this.f13486a = str;
            return this;
        }
    }

    @Override // eg.d
    public f b() {
        return this.f13484d;
    }

    @Override // eg.d
    public String c() {
        return this.b;
    }

    @Override // eg.d
    public String d() {
        return this.f13483c;
    }

    @Override // eg.d
    public d.b e() {
        return this.f13485e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f13482a;
            if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
                String str2 = this.b;
                if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                    String str3 = this.f13483c;
                    if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                        f fVar = this.f13484d;
                        if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                            d.b bVar = this.f13485e;
                            if (bVar != null ? bVar.equals(dVar.e()) : dVar.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // eg.d
    public String f() {
        return this.f13482a;
    }

    public int hashCode() {
        String str = this.f13482a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f13483c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f13484d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f13485e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f13482a + ", fid=" + this.b + ", refreshToken=" + this.f13483c + ", authToken=" + this.f13484d + ", responseCode=" + this.f13485e + "}";
    }

    public a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f13482a = str;
        this.b = str2;
        this.f13483c = str3;
        this.f13484d = fVar;
        this.f13485e = bVar;
    }
}
