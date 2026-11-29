package zd;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class p extends j {
    public final /* synthetic */ IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f39261c;

    public p(r rVar, IBinder iBinder) {
        this.b = iBinder;
        this.f39261c = rVar;
    }

    @Override // zd.j
    public final void a() {
        this.f39261c.f39262a.f39275m = e.s2(this.b);
        t.q(this.f39261c.f39262a);
        this.f39261c.f39262a.f39269g = false;
        Iterator it = this.f39261c.f39262a.f39266d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f39261c.f39262a.f39266d.clear();
    }
}
