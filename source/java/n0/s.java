package n0;

import android.util.Range;
import android.util.Size;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class s extends t3 {
    public final Size b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f25154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0.k0 f25155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Range<Integer> f25157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n1 f25158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f25159h;

    public static final class b extends t3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Size f25160a;
        public Size b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g0.k0 f25161c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f25162d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Range<Integer> f25163e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n1 f25164f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Boolean f25165g;

        @Override // n0.t3.a
        public t3 a() {
            Size size = this.f25160a;
            String str = BuildConfig.FLAVOR;
            if (size == null) {
                str = BuildConfig.FLAVOR + " resolution";
            }
            if (this.b == null) {
                str = str + " originalConfiguredResolution";
            }
            if (this.f25161c == null) {
                str = str + " dynamicRange";
            }
            if (this.f25162d == null) {
                str = str + " sessionType";
            }
            if (this.f25163e == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f25165g == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new s(this.f25160a, this.b, this.f25161c, this.f25162d.intValue(), this.f25163e, this.f25164f, this.f25165g.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // n0.t3.a
        public t3.a b(g0.k0 k0Var) {
            if (k0Var == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f25161c = k0Var;
            return this;
        }

        @Override // n0.t3.a
        public t3.a c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f25163e = range;
            return this;
        }

        @Override // n0.t3.a
        public t3.a d(n1 n1Var) {
            this.f25164f = n1Var;
            return this;
        }

        @Override // n0.t3.a
        public t3.a e(Size size) {
            if (size == null) {
                throw new NullPointerException("Null originalConfiguredResolution");
            }
            this.b = size;
            return this;
        }

        @Override // n0.t3.a
        public t3.a f(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f25160a = size;
            return this;
        }

        @Override // n0.t3.a
        public t3.a g(int i10) {
            this.f25162d = Integer.valueOf(i10);
            return this;
        }

        @Override // n0.t3.a
        public t3.a h(boolean z10) {
            this.f25165g = Boolean.valueOf(z10);
            return this;
        }

        public b() {
        }

        public b(t3 t3Var) {
            this.f25160a = t3Var.f();
            this.b = t3Var.e();
            this.f25161c = t3Var.b();
            this.f25162d = Integer.valueOf(t3Var.g());
            this.f25163e = t3Var.c();
            this.f25164f = t3Var.d();
            this.f25165g = Boolean.valueOf(t3Var.h());
        }
    }

    @Override // n0.t3
    public g0.k0 b() {
        return this.f25155d;
    }

    @Override // n0.t3
    public Range<Integer> c() {
        return this.f25157f;
    }

    @Override // n0.t3
    public n1 d() {
        return this.f25158g;
    }

    @Override // n0.t3
    public Size e() {
        return this.f25154c;
    }

    public boolean equals(Object obj) {
        n1 n1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t3) {
            t3 t3Var = (t3) obj;
            if (this.b.equals(t3Var.f()) && this.f25154c.equals(t3Var.e()) && this.f25155d.equals(t3Var.b()) && this.f25156e == t3Var.g() && this.f25157f.equals(t3Var.c()) && ((n1Var = this.f25158g) != null ? n1Var.equals(t3Var.d()) : t3Var.d() == null) && this.f25159h == t3Var.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.t3
    public Size f() {
        return this.b;
    }

    @Override // n0.t3
    public int g() {
        return this.f25156e;
    }

    @Override // n0.t3
    public boolean h() {
        return this.f25159h;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.f25154c.hashCode()) * 1000003) ^ this.f25155d.hashCode()) * 1000003) ^ this.f25156e) * 1000003) ^ this.f25157f.hashCode()) * 1000003;
        n1 n1Var = this.f25158g;
        return ((iHashCode ^ (n1Var == null ? 0 : n1Var.hashCode())) * 1000003) ^ (this.f25159h ? 1231 : 1237);
    }

    @Override // n0.t3
    public t3.a i() {
        return new b(this);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.b + ", originalConfiguredResolution=" + this.f25154c + ", dynamicRange=" + this.f25155d + ", sessionType=" + this.f25156e + ", expectedFrameRateRange=" + this.f25157f + ", implementationOptions=" + this.f25158g + ", zslDisabled=" + this.f25159h + "}";
    }

    public s(Size size, Size size2, g0.k0 k0Var, int i10, Range<Integer> range, n1 n1Var, boolean z10) {
        this.b = size;
        this.f25154c = size2;
        this.f25155d = k0Var;
        this.f25156e = i10;
        this.f25157f = range;
        this.f25158g = n1Var;
        this.f25159h = z10;
    }
}
