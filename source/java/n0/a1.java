package n0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a1 implements n3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0.c2 f24920d;

    public class a implements g0.c2 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f24921d;

        public a(long j10) {
            this.f24921d = j10;
        }

        @Override // g0.c2
        public long a() {
            return this.f24921d;
        }

        @Override // g0.c2
        public g0.c2.c e(g0.c2.b bVar) {
            return bVar.n() == 1 ? g0.c2.c.f16783d : g0.c2.c.f16784e;
        }
    }

    public static final class b implements n3 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g0.c2 f24923d;

        public b(long j10) {
            this.f24923d = new a1(j10);
        }

        @Override // g0.c2
        public long a() {
            return this.f24923d.a();
        }

        @Override // n0.n3
        public g0.c2 b(long j10) {
            return new b(j10);
        }

        @Override // g0.c2
        public g0.c2.c e(g0.c2.b bVar) {
            if (this.f24923d.e(bVar).d()) {
                return g0.c2.c.f16784e;
            }
            Throwable thO = bVar.o();
            if (thO instanceof j1.b) {
                g0.r1.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((j1.b) thO).a() > 0) {
                    return g0.c2.c.f16786g;
                }
            }
            return g0.c2.c.f16783d;
        }
    }

    public a1(long j10) {
        this.f24920d = new b4(j10, new a(j10));
    }

    @Override // g0.c2
    public long a() {
        return this.f24920d.a();
    }

    @Override // n0.n3
    public g0.c2 b(long j10) {
        return new a1(j10);
    }

    @Override // g0.c2
    public g0.c2.c e(g0.c2.b bVar) {
        return this.f24920d.e(bVar);
    }
}
