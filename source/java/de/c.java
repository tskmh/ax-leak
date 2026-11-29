package de;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class c extends r1 {
    public final /* synthetic */ IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f12225c;

    public c(f fVar, IBinder iBinder) {
        this.f12225c = fVar;
        this.b = iBinder;
    }

    @Override // de.r1
    public final void c() {
        this.f12225c.f12227a.f12242m = j0.s2(this.b);
        g.q(this.f12225c.f12227a);
        this.f12225c.f12227a.f12236g = false;
        Iterator it = this.f12225c.f12227a.f12233d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f12225c.f12227a.f12233d.clear();
    }
}
