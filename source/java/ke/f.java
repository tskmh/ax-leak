package ke;

import java.io.Serializable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class f<F, T> extends m0<F> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final je.f<F, ? extends T> f21387a;
    public final m0<T> b;

    public f(je.f<F, ? extends T> fVar, m0<T> m0Var) {
        this.f21387a = (je.f) je.n.l(fVar);
        this.b = (m0) je.n.l(m0Var);
    }

    @Override // ke.m0, java.util.Comparator
    public int compare(F f10, F f11) {
        return this.b.compare(this.f21387a.apply(f10), this.f21387a.apply(f11));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f21387a.equals(fVar.f21387a) && this.b.equals(fVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return je.j.b(this.f21387a, this.b);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.f21387a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append(".onResultOf(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
