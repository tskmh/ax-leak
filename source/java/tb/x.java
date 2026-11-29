package tb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f32354a;

    public x(y yVar) {
        this.f32354a = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f32354a.b) {
            try {
                y yVar = this.f32354a;
                if (yVar.f32356c != null) {
                    yVar.f32356c.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
