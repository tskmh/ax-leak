package fb;

import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class x3 extends e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m3 f15926a;

    public x3(m3 m3Var) {
        this.f15926a = m3Var;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        e4 e4Var = (e4) obj;
        if (e4.c((byte) 64) != e4Var.zza()) {
            return e4.c((byte) 64) - e4Var.zza();
        }
        x3 x3Var = (x3) e4Var;
        m3 m3Var = this.f15926a;
        int iD = m3Var.d();
        m3 m3Var2 = x3Var.f15926a;
        if (iD != m3Var2.d()) {
            return m3Var.d() - m3Var2.d();
        }
        return b3.a().compare(m3Var.n(), x3Var.f15926a.n());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x3.class == obj.getClass()) {
            return this.f15926a.equals(((x3) obj).f15926a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(e4.c((byte) 64)), this.f15926a});
    }

    public final m3 q() {
        return this.f15926a;
    }

    public final String toString() {
        u2 u2VarC = u2.d().c();
        byte[] bArrN = this.f15926a.n();
        return "h'" + u2VarC.e(bArrN, 0, bArrN.length) + "'";
    }

    @Override // fb.e4
    public final int zza() {
        return e4.c((byte) 64);
    }
}
