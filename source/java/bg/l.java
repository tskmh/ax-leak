package bg;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class l implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tb.k<String> f4014a;

    public l(tb.k<String> kVar) {
        this.f4014a = kVar;
    }

    @Override // bg.o
    public boolean a(Exception exc) {
        return false;
    }

    @Override // bg.o
    public boolean b(dg.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f4014a.e(dVar.d());
        return true;
    }
}
