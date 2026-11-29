package f8;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b {
    public static final b b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f15712a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f15713a = null;

        public b a() {
            return new b(this.f15713a);
        }

        public a b(e eVar) {
            this.f15713a = eVar;
            return this;
        }
    }

    public b(e eVar) {
        this.f15712a = eVar;
    }

    public static a b() {
        return new a();
    }

    @wf.d(tag = 1)
    public e a() {
        return this.f15712a;
    }
}
