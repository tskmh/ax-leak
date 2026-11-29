package m1;

import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import n0.a4;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d extends p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22761a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a4 f22762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f22763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q1 f22765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f22769j;

    public static final class b extends p1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22770a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a4 f22771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Size f22772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f22773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public q1 f22774f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Integer f22775g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Integer f22776h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Integer f22777i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Integer f22778j;

        @Override // m1.p1.a
        public p1 a() {
            String str = this.f22770a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " mimeType";
            }
            if (this.b == null) {
                str2 = str2 + " profile";
            }
            if (this.f22771c == null) {
                str2 = str2 + " inputTimebase";
            }
            if (this.f22772d == null) {
                str2 = str2 + " resolution";
            }
            if (this.f22773e == null) {
                str2 = str2 + " colorFormat";
            }
            if (this.f22774f == null) {
                str2 = str2 + " dataSpace";
            }
            if (this.f22775g == null) {
                str2 = str2 + " captureFrameRate";
            }
            if (this.f22776h == null) {
                str2 = str2 + " encodeFrameRate";
            }
            if (this.f22777i == null) {
                str2 = str2 + " IFrameInterval";
            }
            if (this.f22778j == null) {
                str2 = str2 + " bitrate";
            }
            if (str2.isEmpty()) {
                return new d(this.f22770a, this.b.intValue(), this.f22771c, this.f22772d, this.f22773e.intValue(), this.f22774f, this.f22775g.intValue(), this.f22776h.intValue(), this.f22777i.intValue(), this.f22778j.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // m1.p1.a
        public p1.a b(int i10) {
            this.f22778j = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.p1.a
        public p1.a c(int i10) {
            this.f22775g = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.p1.a
        public p1.a d(int i10) {
            this.f22773e = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.p1.a
        public p1.a e(q1 q1Var) {
            if (q1Var == null) {
                throw new NullPointerException("Null dataSpace");
            }
            this.f22774f = q1Var;
            return this;
        }

        @Override // m1.p1.a
        public p1.a f(int i10) {
            this.f22776h = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.p1.a
        public p1.a g(int i10) {
            this.f22777i = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.p1.a
        public p1.a h(a4 a4Var) {
            if (a4Var == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f22771c = a4Var;
            return this;
        }

        @Override // m1.p1.a
        public p1.a i(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f22770a = str;
            return this;
        }

        @Override // m1.p1.a
        public p1.a j(int i10) {
            this.b = Integer.valueOf(i10);
            return this;
        }

        @Override // m1.p1.a
        public p1.a k(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f22772d = size;
            return this;
        }

        public b() {
        }

        public b(p1 p1Var) {
            this.f22770a = p1Var.b();
            this.b = Integer.valueOf(p1Var.k());
            this.f22771c = p1Var.c();
            this.f22772d = p1Var.l();
            this.f22773e = Integer.valueOf(p1Var.g());
            this.f22774f = p1Var.h();
            this.f22775g = Integer.valueOf(p1Var.f());
            this.f22776h = Integer.valueOf(p1Var.i());
            this.f22777i = Integer.valueOf(p1Var.j());
            this.f22778j = Integer.valueOf(p1Var.e());
        }
    }

    @Override // m1.p1, m1.n
    public String b() {
        return this.f22761a;
    }

    @Override // m1.p1, m1.n
    public a4 c() {
        return this.f22762c;
    }

    @Override // m1.p1
    public int e() {
        return this.f22769j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p1) {
            p1 p1Var = (p1) obj;
            if (this.f22761a.equals(p1Var.b()) && this.b == p1Var.k() && this.f22762c.equals(p1Var.c()) && this.f22763d.equals(p1Var.l()) && this.f22764e == p1Var.g() && this.f22765f.equals(p1Var.h()) && this.f22766g == p1Var.f() && this.f22767h == p1Var.i() && this.f22768i == p1Var.j() && this.f22769j == p1Var.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // m1.p1
    public int f() {
        return this.f22766g;
    }

    @Override // m1.p1
    public int g() {
        return this.f22764e;
    }

    @Override // m1.p1
    public q1 h() {
        return this.f22765f;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f22761a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f22762c.hashCode()) * 1000003) ^ this.f22763d.hashCode()) * 1000003) ^ this.f22764e) * 1000003) ^ this.f22765f.hashCode()) * 1000003) ^ this.f22766g) * 1000003) ^ this.f22767h) * 1000003) ^ this.f22768i) * 1000003) ^ this.f22769j;
    }

    @Override // m1.p1
    public int i() {
        return this.f22767h;
    }

    @Override // m1.p1
    public int j() {
        return this.f22768i;
    }

    @Override // m1.p1
    public int k() {
        return this.b;
    }

    @Override // m1.p1
    public Size l() {
        return this.f22763d;
    }

    @Override // m1.p1
    public p1.a m() {
        return new b(this);
    }

    public String toString() {
        return "VideoEncoderConfig{mimeType=" + this.f22761a + ", profile=" + this.b + ", inputTimebase=" + this.f22762c + ", resolution=" + this.f22763d + ", colorFormat=" + this.f22764e + ", dataSpace=" + this.f22765f + ", captureFrameRate=" + this.f22766g + ", encodeFrameRate=" + this.f22767h + ", IFrameInterval=" + this.f22768i + ", bitrate=" + this.f22769j + "}";
    }

    public d(String str, int i10, a4 a4Var, Size size, int i11, q1 q1Var, int i12, int i13, int i14, int i15) {
        this.f22761a = str;
        this.b = i10;
        this.f22762c = a4Var;
        this.f22763d = size;
        this.f22764e = i11;
        this.f22765f = q1Var;
        this.f22766g = i12;
        this.f22767h = i13;
        this.f22768i = i14;
        this.f22769j = i15;
    }
}
