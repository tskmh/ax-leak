package lt;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mt.c f22547a;
    public final pt.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt.a f22548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f22549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qt.a f22550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final pt.d f22551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f22552g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public mt.c f22553a;
        public pt.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public rt.a f22554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f22555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public qt.a f22556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public pt.d f22557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public k f22558g;

        @NonNull
        public g h(@NonNull mt.c cVar, @NonNull k kVar) {
            this.f22553a = cVar;
            this.f22558g = kVar;
            if (this.b == null) {
                this.b = pt.a.a();
            }
            if (this.f22554c == null) {
                this.f22554c = new rt.b();
            }
            if (this.f22555d == null) {
                this.f22555d = new d();
            }
            if (this.f22556e == null) {
                this.f22556e = qt.a.a();
            }
            if (this.f22557f == null) {
                this.f22557f = new pt.e();
            }
            return new g(this);
        }
    }

    @NonNull
    public qt.a a() {
        return this.f22550e;
    }

    @NonNull
    public c b() {
        return this.f22549d;
    }

    @NonNull
    public k c() {
        return this.f22552g;
    }

    @NonNull
    public rt.a d() {
        return this.f22548c;
    }

    @NonNull
    public mt.c e() {
        return this.f22547a;
    }

    public g(@NonNull a aVar) {
        this.f22547a = aVar.f22553a;
        this.b = aVar.b;
        this.f22548c = aVar.f22554c;
        this.f22549d = aVar.f22555d;
        this.f22550e = aVar.f22556e;
        this.f22551f = aVar.f22557f;
        this.f22552g = aVar.f22558g;
    }
}
