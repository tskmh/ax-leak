package xa;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f36674a;

    public /* synthetic */ j(l lVar, i iVar) {
        this.f36674a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jA = this.f36674a.a();
        if (jA == -1 || v9.h.d().a() <= jA) {
            return;
        }
        l.e(this.f36674a.f36676a);
    }
}
