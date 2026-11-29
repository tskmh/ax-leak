package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class h2 extends p9.a {
    public static final Parcelable.Creator<h2> CREATOR = new i2();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f6542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f6544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f6545j;

    public h2(long j10, long j11, boolean z10, Bundle bundle, String str) {
        this.f6541f = j10;
        this.f6542g = j11;
        this.f6543h = z10;
        this.f6544i = bundle;
        this.f6545j = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        long j10 = this.f6541f;
        int iA = p9.c.a(parcel);
        p9.c.r(parcel, 1, j10);
        p9.c.r(parcel, 2, this.f6542g);
        p9.c.c(parcel, 3, this.f6543h);
        p9.c.f(parcel, 7, this.f6544i, false);
        p9.c.v(parcel, 8, this.f6545j, false);
        p9.c.b(parcel, iA);
    }
}
