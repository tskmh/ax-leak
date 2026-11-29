package m9;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e0 implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f23018a;

    public e0(f fVar) {
        this.f23018a = fVar;
    }

    @Override // m9.c.a
    public final void a(boolean z10) {
        f fVar = this.f23018a;
        fVar.f23035s.sendMessage(fVar.f23035s.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
