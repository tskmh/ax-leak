package ce;

import android.os.RemoteException;
import de.j1;
import de.r1;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class s extends r1 {
    public final /* synthetic */ Collection b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Collection f5008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f5009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb.k f5010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f5011f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a0 a0Var, tb.k kVar, Collection collection, Collection collection2, j1 j1Var, tb.k kVar2) {
        super(kVar);
        this.f5011f = a0Var;
        this.b = collection;
        this.f5008c = collection2;
        this.f5009d = j1Var;
        this.f5010e = kVar2;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [android.os.IInterface, de.k0] */
    @Override // de.r1
    public final void c() {
        ArrayList arrayListI = a0.i(this.b);
        arrayListI.addAll(a0.h(this.f5008c));
        try {
            this.f5009d.b(2);
            this.f5011f.b.e().l0(this.f5011f.f4955a, arrayListI, a0.b(this.f5009d), new y(this.f5011f, this.f5010e));
        } catch (RemoteException e10) {
            a0.f4953c.c(e10, "startInstall(%s,%s)", this.b, this.f5008c);
            this.f5010e.d(new RuntimeException(e10));
        }
    }
}
