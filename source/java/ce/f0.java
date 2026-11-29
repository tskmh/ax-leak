package ce;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f4966a;

    public /* synthetic */ f0(x xVar) {
    }

    public final f0 a(j jVar) {
        this.f4966a = jVar;
        return this;
    }

    public final s0 b() {
        j jVar = this.f4966a;
        if (jVar != null) {
            return new h0(jVar, null);
        }
        throw new IllegalStateException(String.valueOf(j.class.getCanonicalName()).concat(" must be set"));
    }
}
