package ob;

import android.content.ComponentName;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class lc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentName f27599a;
    public final /* synthetic */ sc b;

    public lc(sc scVar, ComponentName componentName) {
        this.f27599a = componentName;
        Objects.requireNonNull(scVar);
        this.b = scVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f27835c.K(this.f27599a);
    }
}
