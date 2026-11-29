package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.mlkit.common.MlKitException;
import mb.t;
import o9.q;
import p9.a;
import p9.c;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class LocationRequest extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new t();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7388j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7389k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7391m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7392n;

    @Deprecated
    public LocationRequest() {
        this.f7384f = MlKitException.MODEL_HASH_MISMATCH;
        this.f7385g = 3600000L;
        this.f7386h = 600000L;
        this.f7387i = false;
        this.f7388j = Long.MAX_VALUE;
        this.f7389k = Integer.MAX_VALUE;
        this.f7390l = 0.0f;
        this.f7391m = 0L;
        this.f7392n = false;
    }

    public long A3() {
        long j10 = this.f7391m;
        long j11 = this.f7385g;
        return j10 < j11 ? j11 : j10;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f7384f == locationRequest.f7384f && this.f7385g == locationRequest.f7385g && this.f7386h == locationRequest.f7386h && this.f7387i == locationRequest.f7387i && this.f7388j == locationRequest.f7388j && this.f7389k == locationRequest.f7389k && this.f7390l == locationRequest.f7390l && A3() == locationRequest.A3() && this.f7392n == locationRequest.f7392n) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return q.c(Integer.valueOf(this.f7384f), Long.valueOf(this.f7385g), Float.valueOf(this.f7390l), Long.valueOf(this.f7391m));
    }

    @NonNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request[");
        int i10 = this.f7384f;
        if (i10 == 100) {
            str = "PRIORITY_HIGH_ACCURACY";
        } else if (i10 == 102) {
            str = "PRIORITY_BALANCED_POWER_ACCURACY";
        } else if (i10 != 104) {
            str = i10 != 105 ? "???" : "PRIORITY_NO_POWER";
        } else {
            str = "PRIORITY_LOW_POWER";
        }
        sb2.append(str);
        if (this.f7384f != 105) {
            sb2.append(" requested=");
            sb2.append(this.f7385g);
            sb2.append("ms");
        }
        sb2.append(" fastest=");
        sb2.append(this.f7386h);
        sb2.append("ms");
        if (this.f7391m > this.f7385g) {
            sb2.append(" maxWait=");
            sb2.append(this.f7391m);
            sb2.append("ms");
        }
        if (this.f7390l > 0.0f) {
            sb2.append(" smallestDisplacement=");
            sb2.append(this.f7390l);
            sb2.append("m");
        }
        long j10 = this.f7388j;
        if (j10 != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j10 - jElapsedRealtime);
            sb2.append("ms");
        }
        if (this.f7389k != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(this.f7389k);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.n(parcel, 1, this.f7384f);
        c.r(parcel, 2, this.f7385g);
        c.r(parcel, 3, this.f7386h);
        c.c(parcel, 4, this.f7387i);
        c.r(parcel, 5, this.f7388j);
        c.n(parcel, 6, this.f7389k);
        c.k(parcel, 7, this.f7390l);
        c.r(parcel, 8, this.f7391m);
        c.c(parcel, 9, this.f7392n);
        c.b(parcel, iA);
    }

    public LocationRequest(int i10, long j10, long j11, boolean z10, long j12, int i11, float f10, long j13, boolean z11) {
        this.f7384f = i10;
        this.f7385g = j10;
        this.f7386h = j11;
        this.f7387i = z10;
        this.f7388j = j12;
        this.f7389k = i11;
        this.f7390l = f10;
        this.f7391m = j13;
        this.f7392n = z11;
    }
}
