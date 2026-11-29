package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class kb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f27552a;
    public final /* synthetic */ ob b;

    public kb(ob obVar, long j10) {
        this.f27552a = j10;
        Objects.requireNonNull(obVar);
        this.b = obVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ob obVar = this.b;
        obVar.f27674a.M().k(this.f27552a);
        obVar.f27682e = null;
    }
}
