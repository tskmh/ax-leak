package m9;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f23066a;
    public final k9.d b;

    public /* synthetic */ l0(b bVar, k9.d dVar, k0 k0Var) {
        this.f23066a = bVar;
        this.b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof l0)) {
            l0 l0Var = (l0) obj;
            if (o9.q.b(this.f23066a, l0Var.f23066a) && o9.q.b(this.b, l0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return o9.q.c(this.f23066a, this.b);
    }

    public final String toString() {
        return o9.q.d(this).a("key", this.f23066a).a("feature", this.b).toString();
    }
}
