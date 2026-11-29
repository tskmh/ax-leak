package com.google.android.gms.games.internal.experience;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.GameEntity;
import ea.e;
import ha.p;
import ia.a;
import ia.b;
import o9.q;
import p9.c;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class ExperienceEventEntity extends p implements a {

    @NonNull
    public static final Parcelable.Creator<ExperienceEventEntity> CREATOR = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final GameEntity f6269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f6272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f6273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f6274l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f6275m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f6276n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f6277o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6278p;

    public ExperienceEventEntity(String str, GameEntity gameEntity, String str2, String str3, String str4, Uri uri, long j10, long j11, long j12, int i10, int i11) {
        this.f6268f = str;
        this.f6269g = gameEntity;
        this.f6270h = str2;
        this.f6271i = str3;
        this.f6272j = str4;
        this.f6273k = uri;
        this.f6274l = j10;
        this.f6275m = j11;
        this.f6276n = j12;
        this.f6277o = i10;
        this.f6278p = i11;
    }

    @Override // ia.a
    public final long c() {
        return this.f6275m;
    }

    @Override // ia.a
    public final int d() {
        return this.f6277o;
    }

    @Override // ia.a
    public final int e() {
        return this.f6278p;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a aVar = (a) obj;
        return q.b(aVar.zza(), this.f6268f) && q.b(aVar.zzb(), this.f6269g) && q.b(aVar.zzc(), this.f6270h) && q.b(aVar.zzd(), this.f6271i) && q.b(aVar.getIconImageUrl(), getIconImageUrl()) && q.b(aVar.zze(), this.f6273k) && q.b(Long.valueOf(aVar.zzf()), Long.valueOf(this.f6274l)) && q.b(Long.valueOf(aVar.c()), Long.valueOf(this.f6275m)) && q.b(Long.valueOf(aVar.zzh()), Long.valueOf(this.f6276n)) && q.b(Integer.valueOf(aVar.d()), Integer.valueOf(this.f6277o)) && q.b(Integer.valueOf(aVar.e()), Integer.valueOf(this.f6278p));
    }

    @Override // ia.a
    @NonNull
    public String getIconImageUrl() {
        return this.f6272j;
    }

    public final int hashCode() {
        return q.c(this.f6268f, this.f6269g, this.f6270h, this.f6271i, getIconImageUrl(), this.f6273k, Long.valueOf(this.f6274l), Long.valueOf(this.f6275m), Long.valueOf(this.f6276n), Integer.valueOf(this.f6277o), Integer.valueOf(this.f6278p));
    }

    @NonNull
    public final String toString() {
        return q.d(this).a("ExperienceId", this.f6268f).a("Game", this.f6269g).a("DisplayTitle", this.f6270h).a("DisplayDescription", this.f6271i).a("IconImageUrl", getIconImageUrl()).a("IconImageUri", this.f6273k).a("CreatedTimestamp", Long.valueOf(this.f6274l)).a("XpEarned", Long.valueOf(this.f6275m)).a("CurrentXp", Long.valueOf(this.f6276n)).a("Type", Integer.valueOf(this.f6277o)).a("NewLevel", Integer.valueOf(this.f6278p)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String str = this.f6268f;
        int iA = c.a(parcel);
        c.v(parcel, 1, str, false);
        c.t(parcel, 2, this.f6269g, i10, false);
        c.v(parcel, 3, this.f6270h, false);
        c.v(parcel, 4, this.f6271i, false);
        c.v(parcel, 5, getIconImageUrl(), false);
        c.t(parcel, 6, this.f6273k, i10, false);
        c.r(parcel, 7, this.f6274l);
        c.r(parcel, 8, this.f6275m);
        c.r(parcel, 9, this.f6276n);
        c.n(parcel, 10, this.f6277o);
        c.n(parcel, 11, this.f6278p);
        c.b(parcel, iA);
    }

    @Override // ia.a
    @NonNull
    public final String zza() {
        return this.f6268f;
    }

    @Override // ia.a
    @NonNull
    public final e zzb() {
        return this.f6269g;
    }

    @Override // ia.a
    @NonNull
    public final String zzc() {
        return this.f6270h;
    }

    @Override // ia.a
    @NonNull
    public final String zzd() {
        return this.f6271i;
    }

    @Override // ia.a
    @NonNull
    public final Uri zze() {
        return this.f6273k;
    }

    @Override // ia.a
    public final long zzf() {
        return this.f6274l;
    }

    @Override // ia.a
    public final long zzh() {
        return this.f6276n;
    }
}
