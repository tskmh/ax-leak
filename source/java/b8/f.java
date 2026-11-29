package b8;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3716a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f3718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f3721g;

    public static final class b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f3722a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f3723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f3724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f3725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f3726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public o f3727g;

        @Override // b8.l.a
        public l a() {
            Long l10 = this.f3722a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " eventTimeMs";
            }
            if (this.f3723c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f3726f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f3722a.longValue(), this.b, this.f3723c.longValue(), this.f3724d, this.f3725e, this.f3726f.longValue(), this.f3727g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // b8.l.a
        public l.a b(Integer num) {
            this.b = num;
            return this;
        }

        @Override // b8.l.a
        public l.a c(long j10) {
            this.f3722a = Long.valueOf(j10);
            return this;
        }

        @Override // b8.l.a
        public l.a d(long j10) {
            this.f3723c = Long.valueOf(j10);
            return this;
        }

        @Override // b8.l.a
        public l.a e(o oVar) {
            this.f3727g = oVar;
            return this;
        }

        @Override // b8.l.a
        public l.a f(byte[] bArr) {
            this.f3724d = bArr;
            return this;
        }

        @Override // b8.l.a
        public l.a g(String str) {
            this.f3725e = str;
            return this;
        }

        @Override // b8.l.a
        public l.a h(long j10) {
            this.f3726f = Long.valueOf(j10);
            return this;
        }
    }

    @Override // b8.l
    public Integer b() {
        return this.b;
    }

    @Override // b8.l
    public long c() {
        return this.f3716a;
    }

    @Override // b8.l
    public long d() {
        return this.f3717c;
    }

    @Override // b8.l
    public o e() {
        return this.f3721g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        o oVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f3716a == lVar.c() && ((num = this.b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f3717c == lVar.d()) {
                if (Arrays.equals(this.f3718d, lVar instanceof f ? ((f) lVar).f3718d : lVar.f()) && ((str = this.f3719e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f3720f == lVar.h() && ((oVar = this.f3721g) != null ? oVar.equals(lVar.e()) : lVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // b8.l
    public byte[] f() {
        return this.f3718d;
    }

    @Override // b8.l
    public String g() {
        return this.f3719e;
    }

    @Override // b8.l
    public long h() {
        return this.f3720f;
    }

    public int hashCode() {
        long j10 = this.f3716a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f3717c;
        int iHashCode2 = (((((i10 ^ iHashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f3718d)) * 1000003;
        String str = this.f3719e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f3720f;
        int i11 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        o oVar = this.f3721g;
        return i11 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f3716a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.f3717c + ", sourceExtension=" + Arrays.toString(this.f3718d) + ", sourceExtensionJsonProto3=" + this.f3719e + ", timezoneOffsetSeconds=" + this.f3720f + ", networkConnectionInfo=" + this.f3721g + "}";
    }

    public f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, o oVar) {
        this.f3716a = j10;
        this.b = num;
        this.f3717c = j11;
        this.f3718d = bArr;
        this.f3719e = str;
        this.f3720f = j12;
        this.f3721g = oVar;
    }
}
