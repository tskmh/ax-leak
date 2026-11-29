package n0;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class k2 extends u1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Surface f25051o;

    public k2(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f25051o = surface;
    }

    @Override // n0.u1
    public pe.x<Surface> o() {
        return r0.n.p(this.f25051o);
    }

    public k2(Surface surface) {
        this.f25051o = surface;
    }
}
