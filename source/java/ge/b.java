package ge;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b extends u0 {
    public final /* synthetic */ IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f17730c;

    public b(e eVar, IBinder iBinder) {
        this.b = iBinder;
        this.f17730c = eVar;
    }

    @Override // ge.u0
    public final void b() {
        this.f17730c.f17731a.f17745n = (IInterface) this.f17730c.f17731a.f17740i.a(this.b);
        f.r(this.f17730c.f17731a);
        this.f17730c.f17731a.f17738g = false;
        Iterator it = this.f17730c.f17731a.f17735d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f17730c.f17731a.f17735d.clear();
    }
}
