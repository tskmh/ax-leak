package mb;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class z extends p9.a {
    public static final Parcelable.Creator<z> CREATOR = new a0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f23152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f23153i;

    public z(int i10, int i11, long j10, long j11) {
        this.f23150f = i10;
        this.f23151g = i11;
        this.f23152h = j10;
        this.f23153i = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f23150f == zVar.f23150f && this.f23151g == zVar.f23151g && this.f23152h == zVar.f23152h && this.f23153i == zVar.f23153i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return o9.q.c(Integer.valueOf(this.f23151g), Integer.valueOf(this.f23150f), Long.valueOf(this.f23153i), Long.valueOf(this.f23152h));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f23150f + " Cell status: " + this.f23151g + " elapsed time NS: " + this.f23153i + " system time ms: " + this.f23152h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.n(parcel, 1, this.f23150f);
        p9.c.n(parcel, 2, this.f23151g);
        p9.c.r(parcel, 3, this.f23152h);
        p9.c.r(parcel, 4, this.f23153i);
        p9.c.b(parcel, iA);
    }
}
