package m9;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class x implements l9.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f23120a;
    public final /* synthetic */ z b;

    public x(z zVar, BasePendingResult basePendingResult) {
        this.b = zVar;
        this.f23120a = basePendingResult;
    }

    @Override // l9.k.a
    public final void a(Status status) {
        this.b.f23127a.remove(this.f23120a);
    }
}
