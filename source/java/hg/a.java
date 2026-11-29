package hg;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f18242p = new C0349a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18243a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f18245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f18246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f18251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f18252k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f18253l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f18254m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f18255n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f18256o;

    /* JADX INFO: renamed from: hg.a$a, reason: collision with other inner class name */
    public static final class C0349a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f18257a = 0;
        public String b = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f18258c = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f18259d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f18260e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f18261f = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f18262g = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f18263h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f18264i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f18265j = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f18266k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public b f18267l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f18268m = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f18269n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f18270o = BuildConfig.FLAVOR;

        public a a() {
            return new a(this.f18257a, this.b, this.f18258c, this.f18259d, this.f18260e, this.f18261f, this.f18262g, this.f18263h, this.f18264i, this.f18265j, this.f18266k, this.f18267l, this.f18268m, this.f18269n, this.f18270o);
        }

        public C0349a b(String str) {
            this.f18268m = str;
            return this;
        }

        public C0349a c(String str) {
            this.f18262g = str;
            return this;
        }

        public C0349a d(String str) {
            this.f18270o = str;
            return this;
        }

        public C0349a e(b bVar) {
            this.f18267l = bVar;
            return this;
        }

        public C0349a f(String str) {
            this.f18258c = str;
            return this;
        }

        public C0349a g(String str) {
            this.b = str;
            return this;
        }

        public C0349a h(c cVar) {
            this.f18259d = cVar;
            return this;
        }

        public C0349a i(String str) {
            this.f18261f = str;
            return this;
        }

        public C0349a j(int i10) {
            this.f18263h = i10;
            return this;
        }

        public C0349a k(long j10) {
            this.f18257a = j10;
            return this;
        }

        public C0349a l(d dVar) {
            this.f18260e = dVar;
            return this;
        }

        public C0349a m(String str) {
            this.f18265j = str;
            return this;
        }

        public C0349a n(int i10) {
            this.f18264i = i10;
            return this;
        }
    }

    public enum b implements wf.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18274a;

        b(int i10) {
            this.f18274a = i10;
        }

        @Override // wf.c
        public int getNumber() {
            return this.f18274a;
        }
    }

    public enum c implements wf.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18279a;

        c(int i10) {
            this.f18279a = i10;
        }

        @Override // wf.c
        public int getNumber() {
            return this.f18279a;
        }
    }

    public enum d implements wf.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18284a;

        d(int i10) {
            this.f18284a = i10;
        }

        @Override // wf.c
        public int getNumber() {
            return this.f18284a;
        }
    }

    public a(long j10, String str, String str2, c cVar, d dVar, String str3, String str4, int i10, int i11, String str5, long j11, b bVar, String str6, long j12, String str7) {
        this.f18243a = j10;
        this.b = str;
        this.f18244c = str2;
        this.f18245d = cVar;
        this.f18246e = dVar;
        this.f18247f = str3;
        this.f18248g = str4;
        this.f18249h = i10;
        this.f18250i = i11;
        this.f18251j = str5;
        this.f18252k = j11;
        this.f18253l = bVar;
        this.f18254m = str6;
        this.f18255n = j12;
        this.f18256o = str7;
    }

    public static C0349a p() {
        return new C0349a();
    }

    @wf.d(tag = 13)
    public String a() {
        return this.f18254m;
    }

    @wf.d(tag = 11)
    public long b() {
        return this.f18252k;
    }

    @wf.d(tag = 14)
    public long c() {
        return this.f18255n;
    }

    @wf.d(tag = 7)
    public String d() {
        return this.f18248g;
    }

    @wf.d(tag = 15)
    public String e() {
        return this.f18256o;
    }

    @wf.d(tag = 12)
    public b f() {
        return this.f18253l;
    }

    @wf.d(tag = 3)
    public String g() {
        return this.f18244c;
    }

    @wf.d(tag = 2)
    public String h() {
        return this.b;
    }

    @wf.d(tag = 4)
    public c i() {
        return this.f18245d;
    }

    @wf.d(tag = 6)
    public String j() {
        return this.f18247f;
    }

    @wf.d(tag = 8)
    public int k() {
        return this.f18249h;
    }

    @wf.d(tag = 1)
    public long l() {
        return this.f18243a;
    }

    @wf.d(tag = 5)
    public d m() {
        return this.f18246e;
    }

    @wf.d(tag = 10)
    public String n() {
        return this.f18251j;
    }

    @wf.d(tag = 9)
    public int o() {
        return this.f18250i;
    }
}
