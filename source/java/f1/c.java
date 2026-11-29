package f1;

import android.util.Range;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c extends f1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Range<Integer> f14919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Range<Integer> f14922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f14923h;

    public static final class b extends f1.a.AbstractC0289a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Range<Integer> f14924a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f14925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Range<Integer> f14926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f14927e;

        @Override // f1.a.AbstractC0289a
        public f1.a a() {
            Range<Integer> range = this.f14924a;
            String str = BuildConfig.FLAVOR;
            if (range == null) {
                str = BuildConfig.FLAVOR + " bitrate";
            }
            if (this.b == null) {
                str = str + " sourceFormat";
            }
            if (this.f14925c == null) {
                str = str + " source";
            }
            if (this.f14926d == null) {
                str = str + " sampleRate";
            }
            if (this.f14927e == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new c(this.f14924a, this.b.intValue(), this.f14925c.intValue(), this.f14926d, this.f14927e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f1.a.AbstractC0289a
        public f1.a.AbstractC0289a b(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f14924a = range;
            return this;
        }

        @Override // f1.a.AbstractC0289a
        public f1.a.AbstractC0289a c(int i10) {
            this.f14927e = Integer.valueOf(i10);
            return this;
        }

        @Override // f1.a.AbstractC0289a
        public f1.a.AbstractC0289a d(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null sampleRate");
            }
            this.f14926d = range;
            return this;
        }

        @Override // f1.a.AbstractC0289a
        public f1.a.AbstractC0289a e(int i10) {
            this.f14925c = Integer.valueOf(i10);
            return this;
        }

        public f1.a.AbstractC0289a f(int i10) {
            this.b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // f1.a
    public Range<Integer> b() {
        return this.f14919d;
    }

    @Override // f1.a
    public int c() {
        return this.f14923h;
    }

    @Override // f1.a
    public Range<Integer> d() {
        return this.f14922g;
    }

    @Override // f1.a
    public int e() {
        return this.f14921f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f1.a) {
            f1.a aVar = (f1.a) obj;
            if (this.f14919d.equals(aVar.b()) && this.f14920e == aVar.f() && this.f14921f == aVar.e() && this.f14922g.equals(aVar.d()) && this.f14923h == aVar.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // f1.a
    public int f() {
        return this.f14920e;
    }

    public int hashCode() {
        return ((((((((this.f14919d.hashCode() ^ 1000003) * 1000003) ^ this.f14920e) * 1000003) ^ this.f14921f) * 1000003) ^ this.f14922g.hashCode()) * 1000003) ^ this.f14923h;
    }

    public String toString() {
        return "AudioSpec{bitrate=" + this.f14919d + ", sourceFormat=" + this.f14920e + ", source=" + this.f14921f + ", sampleRate=" + this.f14922g + ", channelCount=" + this.f14923h + "}";
    }

    public c(Range<Integer> range, int i10, int i11, Range<Integer> range2, int i12) {
        this.f14919d = range;
        this.f14920e = i10;
        this.f14921f = i11;
        this.f14922g = range2;
        this.f14923h = i12;
    }
}
