package fb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class o0 extends m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15814a;

    public o0(Object obj) {
        this.f15814a = obj;
    }

    @Override // fb.m0
    public final Object a() {
        return this.f15814a;
    }

    @Override // fb.m0
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o0) {
            return this.f15814a.equals(((o0) obj).f15814a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15814a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f15814a.toString() + ")";
    }
}
