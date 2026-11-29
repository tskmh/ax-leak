package z8;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@Deprecated
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f39214a;
    public String b;

    public f() {
        this.f39214a = Boolean.FALSE;
    }

    public final f a(String str) {
        this.b = str;
        return this;
    }

    public f(g gVar) {
        this.f39214a = Boolean.FALSE;
        g.b(gVar);
        this.f39214a = Boolean.valueOf(gVar.b);
        this.b = gVar.f39217c;
    }
}
