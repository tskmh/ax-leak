package f1;

import android.util.Range;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class n extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f14995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Range<Integer> f14997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14998f;

    public static final class b extends c2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a0 f14999a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Range<Integer> f15000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f15001d;

        @Override // f1.c2.a
        public c2 a() {
            a0 a0Var = this.f14999a;
            String str = BuildConfig.FLAVOR;
            if (a0Var == null) {
                str = BuildConfig.FLAVOR + " qualitySelector";
            }
            if (this.b == null) {
                str = str + " encodeFrameRate";
            }
            if (this.f15000c == null) {
                str = str + " bitrate";
            }
            if (this.f15001d == null) {
                str = str + " aspectRatio";
            }
            if (str.isEmpty()) {
                return new n(this.f14999a, this.b.intValue(), this.f15000c, this.f15001d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f1.c2.a
        public c2.a b(int i10) {
            this.f15001d = Integer.valueOf(i10);
            return this;
        }

        @Override // f1.c2.a
        public c2.a c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f15000c = range;
            return this;
        }

        @Override // f1.c2.a
        public c2.a d(int i10) {
            this.b = Integer.valueOf(i10);
            return this;
        }

        @Override // f1.c2.a
        public c2.a e(a0 a0Var) {
            if (a0Var == null) {
                throw new NullPointerException("Null qualitySelector");
            }
            this.f14999a = a0Var;
            return this;
        }

        public b() {
        }

        public b(c2 c2Var) {
            this.f14999a = c2Var.e();
            this.b = Integer.valueOf(c2Var.d());
            this.f15000c = c2Var.c();
            this.f15001d = Integer.valueOf(c2Var.b());
        }
    }

    @Override // f1.c2
    public int b() {
        return this.f14998f;
    }

    @Override // f1.c2
    public Range<Integer> c() {
        return this.f14997e;
    }

    @Override // f1.c2
    public int d() {
        return this.f14996d;
    }

    @Override // f1.c2
    public a0 e() {
        return this.f14995c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c2) {
            c2 c2Var = (c2) obj;
            if (this.f14995c.equals(c2Var.e()) && this.f14996d == c2Var.d() && this.f14997e.equals(c2Var.c()) && this.f14998f == c2Var.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // f1.c2
    public c2.a f() {
        return new b(this);
    }

    public int hashCode() {
        return ((((((this.f14995c.hashCode() ^ 1000003) * 1000003) ^ this.f14996d) * 1000003) ^ this.f14997e.hashCode()) * 1000003) ^ this.f14998f;
    }

    public String toString() {
        return "VideoSpec{qualitySelector=" + this.f14995c + ", encodeFrameRate=" + this.f14996d + ", bitrate=" + this.f14997e + ", aspectRatio=" + this.f14998f + "}";
    }

    public n(a0 a0Var, int i10, Range<Integer> range, int i11) {
        this.f14995c = a0Var;
        this.f14996d = i10;
        this.f14997e = range;
        this.f14998f = i11;
    }
}
