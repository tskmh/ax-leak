package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class cc extends z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yc f27202e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(yc ycVar, q8 q8Var) {
        super(q8Var);
        Objects.requireNonNull(ycVar);
        this.f27202e = ycVar;
    }

    @Override // ob.z
    public final void a() {
        this.f27202e.f27674a.a().r().a("Tasks have been queued for a long time");
    }
}
