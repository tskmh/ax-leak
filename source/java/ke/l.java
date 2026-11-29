package ke;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class l<T> extends m0<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator<T> f21418a;

    public l(Comparator<T> comparator) {
        this.f21418a = (Comparator) je.n.l(comparator);
    }

    @Override // ke.m0, java.util.Comparator
    public int compare(T t8, T t10) {
        return this.f21418a.compare(t8, t10);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            return this.f21418a.equals(((l) obj).f21418a);
        }
        return false;
    }

    public int hashCode() {
        return this.f21418a.hashCode();
    }

    public String toString() {
        return this.f21418a.toString();
    }
}
