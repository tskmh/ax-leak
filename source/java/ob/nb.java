package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class nb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ob f27659a;

    public nb(ob obVar) {
        Objects.requireNonNull(obVar);
        this.f27659a = obVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27659a.E(null);
    }
}
