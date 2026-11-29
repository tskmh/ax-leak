package d2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11750m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f11734e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f11734e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // d2.f
    public void d(int i10) {
        if (this.f11739j) {
            return;
        }
        this.f11739j = true;
        this.f11736g = i10;
        for (d dVar : this.f11740k) {
            dVar.a(dVar);
        }
    }
}
