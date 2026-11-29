package ce;

import android.os.RemoteException;
import de.r1;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class u extends r1 {
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ tb.k f5014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f5015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a0 a0Var, tb.k kVar, List list, tb.k kVar2) {
        super(kVar);
        this.f5015d = a0Var;
        this.b = list;
        this.f5014c = kVar2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, de.k0] */
    @Override // de.r1
    public final void c() {
        try {
            this.f5015d.b.e().u1(this.f5015d.f4955a, a0.i(this.b), a0.j(), new v(this.f5015d, this.f5014c));
        } catch (RemoteException e10) {
            a0.f4953c.c(e10, "deferredInstall(%s)", this.b);
            this.f5014c.d(new RuntimeException(e10));
        }
    }
}
