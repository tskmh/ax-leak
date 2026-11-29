package fb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a1 extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e1 f15751c;

    public a1(e1 e1Var, int i10) {
        super(e1Var.size(), i10);
        this.f15751c = e1Var;
    }

    @Override // fb.v0
    public final Object a(int i10) {
        return this.f15751c.get(i10);
    }
}
