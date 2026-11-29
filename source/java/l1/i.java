package l1;

import com.github.luben.zstd.BuildConfig;
import n0.a2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21883a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2.c f21884c;

    public static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21885a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a2.c f21886c;

        @Override // l1.p.a
        public p b() {
            String str = this.f21885a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " mimeType";
            }
            if (this.b == null) {
                str2 = str2 + " profile";
            }
            if (str2.isEmpty()) {
                return new i(this.f21885a, this.b.intValue(), this.f21886c);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // l1.p.a
        public p.a c(a2.c cVar) {
            this.f21886c = cVar;
            return this;
        }

        public p.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f21885a = str;
            return this;
        }

        @Override // l1.l.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p.a a(int i10) {
            this.b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // l1.l
    public String a() {
        return this.f21883a;
    }

    @Override // l1.l
    public int b() {
        return this.b;
    }

    @Override // l1.p
    public a2.c d() {
        return this.f21884c;
    }

    public boolean equals(Object obj) {
        a2.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f21883a.equals(pVar.a()) && this.b == pVar.b() && ((cVar = this.f21884c) != null ? cVar.equals(pVar.d()) : pVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f21883a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003;
        a2.c cVar = this.f21884c;
        return iHashCode ^ (cVar == null ? 0 : cVar.hashCode());
    }

    public String toString() {
        return "VideoMimeInfo{mimeType=" + this.f21883a + ", profile=" + this.b + ", compatibleVideoProfile=" + this.f21884c + "}";
    }

    public i(String str, int i10, a2.c cVar) {
        this.f21883a = str;
        this.b = i10;
        this.f21884c = cVar;
    }
}
