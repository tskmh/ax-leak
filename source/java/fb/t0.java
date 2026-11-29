package fb;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class t0 implements Serializable, q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15898a;

    public t0(Object obj) {
        this.f15898a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t0) {
            return l0.a(this.f15898a, ((t0) obj).f15898a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15898a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f15898a.toString() + ")";
    }

    @Override // fb.q0
    public final Object zza() {
        return this.f15898a;
    }
}
