package eb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class f extends v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f13347c;

    public f(i iVar, int i10) {
        super(iVar.size(), i10);
        this.f13347c = iVar;
    }

    @Override // eb.v
    public final Object a(int i10) {
        return this.f13347c.get(i10);
    }
}
