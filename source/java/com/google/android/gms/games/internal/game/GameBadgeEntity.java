package com.google.android.gms.games.internal.game;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import ja.a;
import ja.b;
import o9.q;
import p9.c;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class GameBadgeEntity extends GamesDowngradeableSafeParcel implements a {

    @NonNull
    public static final Parcelable.Creator<GameBadgeEntity> CREATOR = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f6281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f6282k;

    public GameBadgeEntity(int i10, String str, String str2, Uri uri) {
        this.f6279h = i10;
        this.f6280i = str;
        this.f6281j = str2;
        this.f6282k = uri;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a aVar = (a) obj;
        return q.b(Integer.valueOf(aVar.zza()), this.f6280i) && q.b(aVar.zzb(), this.f6282k);
    }

    public final int hashCode() {
        return q.c(Integer.valueOf(this.f6279h), this.f6280i, this.f6281j, this.f6282k);
    }

    @NonNull
    public final String toString() {
        return q.d(this).a("Type", Integer.valueOf(this.f6279h)).a("Title", this.f6280i).a("Description", this.f6281j).a("IconImageUri", this.f6282k).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        if (B3()) {
            parcel.writeInt(this.f6279h);
            parcel.writeString(this.f6280i);
            parcel.writeString(this.f6281j);
            Uri uri = this.f6282k;
            parcel.writeString(uri == null ? null : uri.toString());
            return;
        }
        int iA = c.a(parcel);
        c.n(parcel, 1, this.f6279h);
        c.v(parcel, 2, this.f6280i, false);
        c.v(parcel, 3, this.f6281j, false);
        c.t(parcel, 4, this.f6282k, i10, false);
        c.b(parcel, iA);
    }

    @Override // ja.a
    public final int zza() {
        return this.f6279h;
    }

    @Override // ja.a
    @NonNull
    public final String zzb() {
        return this.f6281j;
    }
}
