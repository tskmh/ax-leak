package gb;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f17629a = new AtomicReference();

    public final void a() {
        b bVar = (b) this.f17629a.get();
        if (bVar != null) {
            bVar.b();
        }
    }
}
