package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class xd extends z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yd f28006e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(yd ydVar, q8 q8Var) {
        super(q8Var);
        Objects.requireNonNull(ydVar);
        this.f28006e = ydVar;
    }

    @Override // ob.z
    public final void a() {
        yd ydVar = this.f28006e;
        ydVar.n();
        ydVar.f27674a.a().w().a("Starting upload from DelayedRunnable");
        ydVar.b.r();
    }
}
