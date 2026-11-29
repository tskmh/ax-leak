package je;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class o<T> extends k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f20758a;

    public o(T t8) {
        this.f20758a = t8;
    }

    @Override // je.k
    public T b() {
        return this.f20758a;
    }

    @Override // je.k
    public boolean c() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f20758a.equals(((o) obj).f20758a);
        }
        return false;
    }

    public int hashCode() {
        return this.f20758a.hashCode() + 1502476572;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f20758a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13);
        sb2.append("Optional.of(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
