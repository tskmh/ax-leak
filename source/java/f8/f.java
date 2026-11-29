package f8;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f15731c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15732a;
    public final long b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f15733a = 0;
        public long b = 0;

        public f a() {
            return new f(this.f15733a, this.b);
        }

        public a b(long j10) {
            this.b = j10;
            return this;
        }

        public a c(long j10) {
            this.f15733a = j10;
            return this;
        }
    }

    public f(long j10, long j11) {
        this.f15732a = j10;
        this.b = j11;
    }

    public static a c() {
        return new a();
    }

    @wf.d(tag = 2)
    public long a() {
        return this.b;
    }

    @wf.d(tag = 1)
    public long b() {
        return this.f15732a;
    }
}
