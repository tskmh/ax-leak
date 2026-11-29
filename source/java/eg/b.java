package eg;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13490a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.b f13491c;

    /* JADX INFO: renamed from: eg.b$b, reason: collision with other inner class name */
    public static final class C0261b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f13492a;
        public long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f.b f13493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte f13494d;

        @Override // eg.f.a
        public f a() {
            if (this.f13494d == 1) {
                return new b(this.f13492a, this.b, this.f13493c);
            }
            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
        }

        @Override // eg.f.a
        public f.a b(f.b bVar) {
            this.f13493c = bVar;
            return this;
        }

        @Override // eg.f.a
        public f.a c(String str) {
            this.f13492a = str;
            return this;
        }

        @Override // eg.f.a
        public f.a d(long j10) {
            this.b = j10;
            this.f13494d = (byte) (this.f13494d | 1);
            return this;
        }
    }

    @Override // eg.f
    public f.b b() {
        return this.f13491c;
    }

    @Override // eg.f
    public String c() {
        return this.f13490a;
    }

    @Override // eg.f
    @NonNull
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            String str = this.f13490a;
            if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
                if (this.b == fVar.d() && ((bVar = this.f13491c) != null ? bVar.equals(fVar.b()) : fVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f13490a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        f.b bVar = this.f13491c;
        return i10 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f13490a + ", tokenExpirationTimestamp=" + this.b + ", responseCode=" + this.f13491c + "}";
    }

    public b(String str, long j10, f.b bVar) {
        this.f13490a = str;
        this.b = j10;
        this.f13491c = bVar;
    }
}
