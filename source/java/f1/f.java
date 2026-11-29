package f1;

import android.location.Location;
import com.github.luben.zstd.BuildConfig;
import java.io.File;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class f extends r.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14949a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Location f14950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f14951d;

    public static final class b extends r.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f14952a;
        public Long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Location f14953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public File f14954d;

        @Override // f1.r.b.a
        public r.b c() {
            Long l10 = this.f14952a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " fileSizeLimit";
            }
            if (this.b == null) {
                str = str + " durationLimitMillis";
            }
            if (this.f14954d == null) {
                str = str + " file";
            }
            if (str.isEmpty()) {
                return new f(this.f14952a.longValue(), this.b.longValue(), this.f14953c, this.f14954d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f1.r.b.a
        public r.b.a d(File file) {
            if (file == null) {
                throw new NullPointerException("Null file");
            }
            this.f14954d = file;
            return this;
        }

        @Override // f1.u.b.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public r.b.a a(long j10) {
            this.b = Long.valueOf(j10);
            return this;
        }

        @Override // f1.u.b.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public r.b.a b(long j10) {
            this.f14952a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // f1.u.b
    public long a() {
        return this.b;
    }

    @Override // f1.u.b
    public long b() {
        return this.f14949a;
    }

    @Override // f1.u.b
    public Location c() {
        return this.f14950c;
    }

    @Override // f1.r.b
    public File d() {
        return this.f14951d;
    }

    public boolean equals(Object obj) {
        Location location;
        if (obj == this) {
            return true;
        }
        if (obj instanceof r.b) {
            r.b bVar = (r.b) obj;
            if (this.f14949a == bVar.b() && this.b == bVar.a() && ((location = this.f14950c) != null ? location.equals(bVar.c()) : bVar.c() == null) && this.f14951d.equals(bVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f14949a;
        long j11 = this.b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        Location location = this.f14950c;
        return ((i10 ^ (location == null ? 0 : location.hashCode())) * 1000003) ^ this.f14951d.hashCode();
    }

    public String toString() {
        return "FileOutputOptionsInternal{fileSizeLimit=" + this.f14949a + ", durationLimitMillis=" + this.b + ", location=" + this.f14950c + ", file=" + this.f14951d + "}";
    }

    public f(long j10, long j11, Location location, File file) {
        this.f14949a = j10;
        this.b = j11;
        this.f14950c = location;
        this.f14951d = file;
    }
}
