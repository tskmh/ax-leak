package gb;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d2 extends p9.a {
    public static final Parcelable.Creator<d2> CREATOR = new e2();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k2 f17645g;

    public d2(int i10, k2 k2Var) {
        this.f17644f = i10;
        this.f17645g = k2Var;
    }

    public static d2 A3(int i10) {
        return new d2(i10, null);
    }

    public static d2 B3(int i10, k2 k2Var) {
        return new d2(i10, k2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return this.f17644f == d2Var.f17644f && o9.q.b(this.f17645g, d2Var.f17645g);
    }

    public final int hashCode() {
        return o9.q.c(Integer.valueOf(this.f17644f), this.f17645g);
    }

    public final String toString() {
        return o9.q.d(this).a("signInType", Integer.valueOf(this.f17644f)).a("previousStepResolutionResult", this.f17645g).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.n(parcel, 1, this.f17644f);
        p9.c.t(parcel, 2, this.f17645g, i10, false);
        p9.c.b(parcel, iA);
    }

    public final int zzc() {
        return this.f17644f;
    }

    public final boolean zzd() {
        return this.f17645g == null;
    }
}
