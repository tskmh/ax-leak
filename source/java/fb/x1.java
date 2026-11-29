package fb;

import java.io.Serializable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class x1 extends s1 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1 f15925a;

    public x1(s1 s1Var) {
        this.f15925a = s1Var;
    }

    @Override // fb.s1
    public final s1 a() {
        return this.f15925a;
    }

    @Override // fb.s1, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f15925a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x1) {
            return this.f15925a.equals(((x1) obj).f15925a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f15925a.hashCode();
    }

    public final String toString() {
        return this.f15925a.toString().concat(".reverse()");
    }
}
