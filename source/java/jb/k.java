package jb;

import android.os.IBinder;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class k extends e {
    public final /* synthetic */ IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f20292c;

    public k(m mVar, IBinder iBinder) {
        this.b = iBinder;
        Objects.requireNonNull(mVar);
        this.f20292c = mVar;
    }

    @Override // jb.e
    public final void b() {
        sd.a aVarS2 = sd.a.AbstractBinderC0621a.s2(this.b);
        o oVar = this.f20292c.f20293a;
        oVar.f20306m = aVarS2;
        o.r(oVar);
        oVar.f20300g = false;
        Iterator it = oVar.f20297d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        oVar.f20297d.clear();
    }
}
