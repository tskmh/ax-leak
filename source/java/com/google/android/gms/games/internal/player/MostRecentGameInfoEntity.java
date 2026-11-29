package com.google.android.gms.games.internal.player;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import ha.p;
import ka.b;
import ka.c;
import o9.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class MostRecentGameInfoEntity extends p implements b {

    @NonNull
    public static final Parcelable.Creator<MostRecentGameInfoEntity> CREATOR = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Uri f6289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Uri f6290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f6291k;

    public MostRecentGameInfoEntity(b bVar) {
        this.f6286f = bVar.zza();
        this.f6287g = bVar.zzb();
        this.f6288h = bVar.zzc();
        this.f6289i = bVar.zzd();
        this.f6290j = bVar.zze();
        this.f6291k = bVar.zzf();
    }

    public static boolean A3(b bVar, Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (bVar == obj) {
            return true;
        }
        b bVar2 = (b) obj;
        return q.b(bVar2.zza(), bVar.zza()) && q.b(bVar2.zzb(), bVar.zzb()) && q.b(Long.valueOf(bVar2.zzc()), Long.valueOf(bVar.zzc())) && q.b(bVar2.zzd(), bVar.zzd()) && q.b(bVar2.zze(), bVar.zze()) && q.b(bVar2.zzf(), bVar.zzf());
    }

    public static String B3(b bVar) {
        return q.d(bVar).a("GameId", bVar.zza()).a("GameName", bVar.zzb()).a("ActivityTimestampMillis", Long.valueOf(bVar.zzc())).a("GameIconUri", bVar.zzd()).a("GameHiResUri", bVar.zze()).a("GameFeaturedUri", bVar.zzf()).toString();
    }

    public static int a(b bVar) {
        return q.c(bVar.zza(), bVar.zzb(), Long.valueOf(bVar.zzc()), bVar.zzd(), bVar.zze(), bVar.zzf());
    }

    public final boolean equals(Object obj) {
        return A3(this, obj);
    }

    public final int hashCode() {
        return a(this);
    }

    @NonNull
    public final String toString() {
        return B3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        c.a(this, parcel, i10);
    }

    @Override // ka.b
    @NonNull
    public final String zza() {
        return this.f6286f;
    }

    @Override // ka.b
    @NonNull
    public final String zzb() {
        return this.f6287g;
    }

    @Override // ka.b
    public final long zzc() {
        return this.f6288h;
    }

    @Override // ka.b
    @NonNull
    public final Uri zzd() {
        return this.f6289i;
    }

    @Override // ka.b
    @NonNull
    public final Uri zze() {
        return this.f6290j;
    }

    @Override // ka.b
    @NonNull
    public final Uri zzf() {
        return this.f6291k;
    }

    public MostRecentGameInfoEntity(String str, String str2, long j10, Uri uri, Uri uri2, Uri uri3) {
        this.f6286f = str;
        this.f6287g = str2;
        this.f6288h = j10;
        this.f6289i = uri;
        this.f6290j = uri2;
        this.f6291k = uri3;
    }
}
