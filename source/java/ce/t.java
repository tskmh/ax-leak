package ce;

import android.os.RemoteException;
import de.r1;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class t extends r1 {
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ tb.k f5012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f5013d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var, tb.k kVar, List list, tb.k kVar2) {
        super(kVar);
        this.f5013d = a0Var;
        this.b = list;
        this.f5012c = kVar2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, de.k0] */
    @Override // de.r1
    public final void c() {
        try {
            this.f5013d.b.e().V0(this.f5013d.f4955a, a0.i(this.b), a0.j(), new w(this.f5013d, this.f5012c));
        } catch (RemoteException e10) {
            a0.f4953c.c(e10, "deferredUninstall(%s)", this.b);
            this.f5012c.d(new RuntimeException(e10));
        }
    }
}
