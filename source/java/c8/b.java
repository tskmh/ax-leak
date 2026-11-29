package c8;

import com.github.luben.zstd.BuildConfig;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4889a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f4890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, String> f4893f;

    /* JADX INFO: renamed from: c8.b$b, reason: collision with other inner class name */
    public static final class C0100b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4894a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h f4895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f4896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f4897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Map<String, String> f4898f;

        @Override // c8.i.a
        public i d() {
            String str = this.f4894a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " transportName";
            }
            if (this.f4895c == null) {
                str2 = str2 + " encodedPayload";
            }
            if (this.f4896d == null) {
                str2 = str2 + " eventMillis";
            }
            if (this.f4897e == null) {
                str2 = str2 + " uptimeMillis";
            }
            if (this.f4898f == null) {
                str2 = str2 + " autoMetadata";
            }
            if (str2.isEmpty()) {
                return new b(this.f4894a, this.b, this.f4895c, this.f4896d.longValue(), this.f4897e.longValue(), this.f4898f);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // c8.i.a
        public Map<String, String> e() {
            Map<String, String> map = this.f4898f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // c8.i.a
        public i.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f4898f = map;
            return this;
        }

        @Override // c8.i.a
        public i.a g(Integer num) {
            this.b = num;
            return this;
        }

        @Override // c8.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f4895c = hVar;
            return this;
        }

        @Override // c8.i.a
        public i.a i(long j10) {
            this.f4896d = Long.valueOf(j10);
            return this;
        }

        @Override // c8.i.a
        public i.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f4894a = str;
            return this;
        }

        @Override // c8.i.a
        public i.a k(long j10) {
            this.f4897e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // c8.i
    public Map<String, String> c() {
        return this.f4893f;
    }

    @Override // c8.i
    public Integer d() {
        return this.b;
    }

    @Override // c8.i
    public h e() {
        return this.f4890c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f4889a.equals(iVar.j()) && ((num = this.b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f4890c.equals(iVar.e()) && this.f4891d == iVar.f() && this.f4892e == iVar.k() && this.f4893f.equals(iVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // c8.i
    public long f() {
        return this.f4891d;
    }

    public int hashCode() {
        int iHashCode = (this.f4889a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f4890c.hashCode()) * 1000003;
        long j10 = this.f4891d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f4892e;
        return ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f4893f.hashCode();
    }

    @Override // c8.i
    public String j() {
        return this.f4889a;
    }

    @Override // c8.i
    public long k() {
        return this.f4892e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f4889a + ", code=" + this.b + ", encodedPayload=" + this.f4890c + ", eventMillis=" + this.f4891d + ", uptimeMillis=" + this.f4892e + ", autoMetadata=" + this.f4893f + "}";
    }

    public b(String str, Integer num, h hVar, long j10, long j11, Map<String, String> map) {
        this.f4889a = str;
        this.b = num;
        this.f4890c = hVar;
        this.f4891d = j10;
        this.f4892e = j11;
        this.f4893f = map;
    }
}
