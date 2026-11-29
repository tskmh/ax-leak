package k8;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a extends e {
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21189f;

    public static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f21190a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f21191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f21192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f21193e;

        @Override // k8.e.a
        public e a() {
            Long l10 = this.f21190a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " maxStorageSizeInBytes";
            }
            if (this.b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f21191c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f21192d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f21193e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f21190a.longValue(), this.b.intValue(), this.f21191c.intValue(), this.f21192d.longValue(), this.f21193e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // k8.e.a
        public e.a b(int i10) {
            this.f21191c = Integer.valueOf(i10);
            return this;
        }

        @Override // k8.e.a
        public e.a c(long j10) {
            this.f21192d = Long.valueOf(j10);
            return this;
        }

        @Override // k8.e.a
        public e.a d(int i10) {
            this.b = Integer.valueOf(i10);
            return this;
        }

        @Override // k8.e.a
        public e.a e(int i10) {
            this.f21193e = Integer.valueOf(i10);
            return this;
        }

        @Override // k8.e.a
        public e.a f(long j10) {
            this.f21190a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // k8.e
    public int b() {
        return this.f21187d;
    }

    @Override // k8.e
    public long c() {
        return this.f21188e;
    }

    @Override // k8.e
    public int d() {
        return this.f21186c;
    }

    @Override // k8.e
    public int e() {
        return this.f21189f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.b == eVar.f() && this.f21186c == eVar.d() && this.f21187d == eVar.b() && this.f21188e == eVar.c() && this.f21189f == eVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // k8.e
    public long f() {
        return this.b;
    }

    public int hashCode() {
        long j10 = this.b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f21186c) * 1000003) ^ this.f21187d) * 1000003;
        long j11 = this.f21188e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f21189f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.b + ", loadBatchSize=" + this.f21186c + ", criticalSectionEnterTimeoutMs=" + this.f21187d + ", eventCleanUpAge=" + this.f21188e + ", maxBlobByteSizePerRow=" + this.f21189f + "}";
    }

    public a(long j10, int i10, int i11, long j11, int i12) {
        this.b = j10;
        this.f21186c = i10;
        this.f21187d = i11;
        this.f21188e = j11;
        this.f21189f = i12;
    }
}
