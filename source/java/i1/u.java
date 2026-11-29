package i1;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class u extends i1.a {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19112f;

    public static final class b extends i1.a.AbstractC0359a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f19113a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f19114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f19115d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f19116e;

        @Override // i1.a.AbstractC0359a
        public i1.a a() {
            Integer num = this.f19113a;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " audioSource";
            }
            if (this.b == null) {
                str = str + " captureSampleRate";
            }
            if (this.f19114c == null) {
                str = str + " encodeSampleRate";
            }
            if (this.f19115d == null) {
                str = str + " channelCount";
            }
            if (this.f19116e == null) {
                str = str + " audioFormat";
            }
            if (str.isEmpty()) {
                return new u(this.f19113a.intValue(), this.b.intValue(), this.f19114c.intValue(), this.f19115d.intValue(), this.f19116e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // i1.a.AbstractC0359a
        public i1.a.AbstractC0359a c(int i10) {
            this.f19116e = Integer.valueOf(i10);
            return this;
        }

        @Override // i1.a.AbstractC0359a
        public i1.a.AbstractC0359a d(int i10) {
            this.f19113a = Integer.valueOf(i10);
            return this;
        }

        @Override // i1.a.AbstractC0359a
        public i1.a.AbstractC0359a e(int i10) {
            this.b = Integer.valueOf(i10);
            return this;
        }

        @Override // i1.a.AbstractC0359a
        public i1.a.AbstractC0359a f(int i10) {
            this.f19115d = Integer.valueOf(i10);
            return this;
        }

        @Override // i1.a.AbstractC0359a
        public i1.a.AbstractC0359a g(int i10) {
            this.f19114c = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // i1.a
    public int b() {
        return this.f19112f;
    }

    @Override // i1.a
    public int c() {
        return this.b;
    }

    @Override // i1.a
    public int e() {
        return this.f19109c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i1.a) {
            i1.a aVar = (i1.a) obj;
            if (this.b == aVar.c() && this.f19109c == aVar.e() && this.f19110d == aVar.g() && this.f19111e == aVar.f() && this.f19112f == aVar.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // i1.a
    public int f() {
        return this.f19111e;
    }

    @Override // i1.a
    public int g() {
        return this.f19110d;
    }

    public int hashCode() {
        return ((((((((this.b ^ 1000003) * 1000003) ^ this.f19109c) * 1000003) ^ this.f19110d) * 1000003) ^ this.f19111e) * 1000003) ^ this.f19112f;
    }

    public String toString() {
        return "AudioSettings{audioSource=" + this.b + ", captureSampleRate=" + this.f19109c + ", encodeSampleRate=" + this.f19110d + ", channelCount=" + this.f19111e + ", audioFormat=" + this.f19112f + "}";
    }

    public u(int i10, int i11, int i12, int i13, int i14) {
        this.b = i10;
        this.f19109c = i11;
        this.f19110d = i12;
        this.f19111e = i13;
        this.f19112f = i14;
    }
}
