package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class jb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ob f27526a;

    public jb(ob obVar) {
        Objects.requireNonNull(obVar);
        this.f27526a = obVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ob obVar = this.f27526a;
        obVar.f27682e = obVar.D();
    }
}
