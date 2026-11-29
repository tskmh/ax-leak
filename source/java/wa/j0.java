package wa;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class j0 extends m9.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tb.k f35752a;
    public final /* synthetic */ l0 b;

    public j0(l0 l0Var, tb.k kVar) {
        this.b = l0Var;
        this.f35752a = kVar;
    }

    @Override // m9.g
    public final void j1(Status status) {
        if (this.f35752a.e(null)) {
            if (status.F3()) {
                this.b.f35758d.b.c(null);
            } else {
                this.b.f35758d.b.b(d.a(status, "Indexing error, please try again."));
            }
        }
    }
}
