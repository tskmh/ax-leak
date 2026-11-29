package fb;

import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class z3 extends e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15933a;

    public z3(long j10) {
        this.f15933a = j10;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        e4 e4Var = (e4) obj;
        if (zza() != e4Var.zza()) {
            return zza() - e4Var.zza();
        }
        long jAbs = Math.abs(this.f15933a);
        long jAbs2 = Math.abs(((z3) e4Var).f15933a);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && z3.class == obj.getClass() && this.f15933a == ((z3) obj).f15933a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.f15933a)});
    }

    public final long q() {
        return this.f15933a;
    }

    public final String toString() {
        return Long.toString(this.f15933a);
    }

    @Override // fb.e4
    public final int zza() {
        return e4.c(this.f15933a >= 0 ? (byte) 0 : (byte) 32);
    }
}
