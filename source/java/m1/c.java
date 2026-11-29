package m1;

import com.github.luben.zstd.BuildConfig;
import n0.a4;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c extends m1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22747a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a4 f22748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22752g;

    public static final class b extends m1.a.AbstractC0452a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22753a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a4 f22754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f22755d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f22756e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Integer f22757f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Integer f22758g;

        @Override // m1.a.AbstractC0452a
        public m1.a a() {
            String str = this.f22753a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " mimeType";
            }
            if (this.b == null) {
                str2 = str2 + " profile";
            }
            if (this.f22754c == null) {
                str2 = str2 + " inputTimebase";
            }
            if (this.f22755d == null) {
                str2 = str2 + " bitrate";
            }
            if (this.f22756e == null) {
                str2 = str2 + " captureSampleRate";
            }
            if (this.f22757f == null) {
                str2 = str2 + " encodeSampleRate";
            }
            if (this.f22758g == null) {
                str2 = str2 + " channelCount";
            }
            if (str2.isEmpty()) {
                return new c(this.f22753a, this.b.intValue(), this.f22754c, this.f22755d.intValue(), this.f22756e.intValue(), this.f22757f.intValue(), this.f22758g.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // m1.a.AbstractC0452a
        public m1.a.AbstractC0452a c(int i10) {
            this.f22755d = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.a.AbstractC0452a
        public m1.a.AbstractC0452a d(int i10) {
            this.f22756e = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.a.AbstractC0452a
        public m1.a.AbstractC0452a e(int i10) {
            this.f22758g = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.a.AbstractC0452a
        public m1.a.AbstractC0452a f(int i10) {
            this.f22757f = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.a.AbstractC0452a
        public m1.a.AbstractC0452a g(a4 a4Var) {
            if (a4Var == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f22754c = a4Var;
            return this;
        }

        @Override // m1.a.AbstractC0452a
        public m1.a.AbstractC0452a h(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f22753a = str;
            return this;
        }

        @Override // m1.a.AbstractC0452a
        public m1.a.AbstractC0452a i(int i10) {
            this.b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // m1.a, m1.n
    public String b() {
        return this.f22747a;
    }

    @Override // m1.a, m1.n
    public a4 c() {
        return this.f22748c;
    }

    @Override // m1.a
    public int e() {
        return this.f22749d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m1.a) {
            m1.a aVar = (m1.a) obj;
            if (this.f22747a.equals(aVar.b()) && this.b == aVar.i() && this.f22748c.equals(aVar.c()) && this.f22749d == aVar.e() && this.f22750e == aVar.f() && this.f22751f == aVar.h() && this.f22752g == aVar.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // m1.a
    public int f() {
        return this.f22750e;
    }

    @Override // m1.a
    public int g() {
        return this.f22752g;
    }

    @Override // m1.a
    public int h() {
        return this.f22751f;
    }

    public int hashCode() {
        return ((((((((((((this.f22747a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f22748c.hashCode()) * 1000003) ^ this.f22749d) * 1000003) ^ this.f22750e) * 1000003) ^ this.f22751f) * 1000003) ^ this.f22752g;
    }

    @Override // m1.a
    public int i() {
        return this.b;
    }

    public String toString() {
        return "AudioEncoderConfig{mimeType=" + this.f22747a + ", profile=" + this.b + ", inputTimebase=" + this.f22748c + ", bitrate=" + this.f22749d + ", captureSampleRate=" + this.f22750e + ", encodeSampleRate=" + this.f22751f + ", channelCount=" + this.f22752g + "}";
    }

    public c(String str, int i10, a4 a4Var, int i11, int i12, int i13, int i14) {
        this.f22747a = str;
        this.b = i10;
        this.f22748c = a4Var;
        this.f22749d = i11;
        this.f22750e = i12;
        this.f22751f = i13;
        this.f22752g = i14;
    }
}
