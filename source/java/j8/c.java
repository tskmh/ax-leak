package j8;

import com.github.luben.zstd.BuildConfig;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20183a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<f.c> f20184c;

    public static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f20185a;
        public Long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set<f.c> f20186c;

        @Override // j8.f.b.a
        public f.b a() {
            Long l10 = this.f20185a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " delta";
            }
            if (this.b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f20186c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f20185a.longValue(), this.b.longValue(), this.f20186c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // j8.f.b.a
        public f.b.a b(long j10) {
            this.f20185a = Long.valueOf(j10);
            return this;
        }

        @Override // j8.f.b.a
        public f.b.a c(Set<f.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f20186c = set;
            return this;
        }

        @Override // j8.f.b.a
        public f.b.a d(long j10) {
            this.b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // j8.f.b
    public long b() {
        return this.f20183a;
    }

    @Override // j8.f.b
    public Set<f.c> c() {
        return this.f20184c;
    }

    @Override // j8.f.b
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f20183a == bVar.b() && this.b == bVar.d() && this.f20184c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f20183a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f20184c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f20183a + ", maxAllowedDelay=" + this.b + ", flags=" + this.f20184c + "}";
    }

    public c(long j10, long j11, Set<f.c> set) {
        this.f20183a = j10;
        this.b = j11;
        this.f20184c = set;
    }
}
