package c8;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r<T> implements z7.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f4931a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z7.c f4932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z7.g<T, byte[]> f4933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f4934e;

    public r(o oVar, String str, z7.c cVar, z7.g<T, byte[]> gVar, s sVar) {
        this.f4931a = oVar;
        this.b = str;
        this.f4932c = cVar;
        this.f4933d = gVar;
        this.f4934e = sVar;
    }

    public static /* synthetic */ void b(Exception exc) {
    }

    @Override // z7.h
    public void a(z7.d<T> dVar) {
        c(dVar, new z7.j() { // from class: c8.q
            @Override // z7.j
            public final void a(Exception exc) {
                r.b(exc);
            }
        });
    }

    public void c(z7.d<T> dVar, z7.j jVar) {
        this.f4934e.a(n.a().e(this.f4931a).c(dVar).f(this.b).d(this.f4933d).b(this.f4932c).a(), jVar);
    }
}
