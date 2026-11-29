package ib;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class p extends p9.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LocationRequest f19356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<o9.e> f19357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f19359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f19360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f19361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f19362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f19363m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19364n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f19365o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f19366p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final List<o9.e> f19355q = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<p> CREATOR = new q();

    public p(LocationRequest locationRequest, List<o9.e> list, String str, boolean z10, boolean z11, boolean z12, String str2, boolean z13, boolean z14, String str3, long j10) {
        this.f19356f = locationRequest;
        this.f19357g = list;
        this.f19358h = str;
        this.f19359i = z10;
        this.f19360j = z11;
        this.f19361k = z12;
        this.f19362l = str2;
        this.f19363m = z13;
        this.f19364n = z14;
        this.f19365o = str3;
        this.f19366p = j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (o9.q.b(this.f19356f, pVar.f19356f) && o9.q.b(this.f19357g, pVar.f19357g) && o9.q.b(this.f19358h, pVar.f19358h) && this.f19359i == pVar.f19359i && this.f19360j == pVar.f19360j && this.f19361k == pVar.f19361k && o9.q.b(this.f19362l, pVar.f19362l) && this.f19363m == pVar.f19363m && this.f19364n == pVar.f19364n && o9.q.b(this.f19365o, pVar.f19365o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f19356f.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f19356f);
        if (this.f19358h != null) {
            sb2.append(" tag=");
            sb2.append(this.f19358h);
        }
        if (this.f19362l != null) {
            sb2.append(" moduleId=");
            sb2.append(this.f19362l);
        }
        if (this.f19365o != null) {
            sb2.append(" contextAttributionTag=");
            sb2.append(this.f19365o);
        }
        sb2.append(" hideAppOps=");
        sb2.append(this.f19359i);
        sb2.append(" clients=");
        sb2.append(this.f19357g);
        sb2.append(" forceCoarseLocation=");
        sb2.append(this.f19360j);
        if (this.f19361k) {
            sb2.append(" exemptFromBackgroundThrottle");
        }
        if (this.f19363m) {
            sb2.append(" locationSettingsIgnored");
        }
        if (this.f19364n) {
            sb2.append(" inaccurateLocationsDelayed");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.t(parcel, 1, this.f19356f, i10, false);
        p9.c.z(parcel, 5, this.f19357g, false);
        p9.c.v(parcel, 6, this.f19358h, false);
        p9.c.c(parcel, 7, this.f19359i);
        p9.c.c(parcel, 8, this.f19360j);
        p9.c.c(parcel, 9, this.f19361k);
        p9.c.v(parcel, 10, this.f19362l, false);
        p9.c.c(parcel, 11, this.f19363m);
        p9.c.c(parcel, 12, this.f19364n);
        p9.c.v(parcel, 13, this.f19365o, false);
        p9.c.r(parcel, 14, this.f19366p);
        p9.c.b(parcel, iA);
    }
}
