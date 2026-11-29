package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import mb.s;
import mb.z;
import o9.q;
import p9.a;
import p9.c;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class LocationAvailability extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public int f7379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public int f7380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public z[] f7383j;

    public LocationAvailability(int i10, int i11, int i12, long j10, z[] zVarArr) {
        this.f7382i = i10;
        this.f7379f = i11;
        this.f7380g = i12;
        this.f7381h = j10;
        this.f7383j = zVarArr;
    }

    public boolean A3() {
        return this.f7382i < 1000;
    }

    public boolean equals(@NonNull Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f7379f == locationAvailability.f7379f && this.f7380g == locationAvailability.f7380g && this.f7381h == locationAvailability.f7381h && this.f7382i == locationAvailability.f7382i && Arrays.equals(this.f7383j, locationAvailability.f7383j)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return q.c(Integer.valueOf(this.f7382i), Integer.valueOf(this.f7379f), Integer.valueOf(this.f7380g), Long.valueOf(this.f7381h), this.f7383j);
    }

    @NonNull
    public String toString() {
        boolean zA3 = A3();
        StringBuilder sb2 = new StringBuilder(48);
        sb2.append("LocationAvailability[isLocationAvailable: ");
        sb2.append(zA3);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.n(parcel, 1, this.f7379f);
        c.n(parcel, 2, this.f7380g);
        c.r(parcel, 3, this.f7381h);
        c.n(parcel, 4, this.f7382i);
        c.y(parcel, 5, this.f7383j, i10, false);
        c.b(parcel, iA);
    }
}
