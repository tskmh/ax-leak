package com.google.android.gms.games.internal.player;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.api.Status;
import ea.g0;
import ha.p;
import ka.a;
import ka.h;
import ka.i;
import o9.q;
import p9.c;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public class ProfileSettingsEntity extends p implements g0 {

    @NonNull
    public static final Parcelable.Creator<ProfileSettingsEntity> CREATOR = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Status f6292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final StockProfileImageEntity f6297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f6298l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f6299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f6300n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6301o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f6302p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f6303q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f6304r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f6305s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i f6306t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Boolean f6307u;

    public ProfileSettingsEntity(Status status, String str, boolean z10, boolean z11, boolean z12, StockProfileImageEntity stockProfileImageEntity, boolean z13, boolean z14, int i10, boolean z15, boolean z16, int i11, int i12, boolean z17, i iVar, Boolean bool) {
        this.f6292f = status;
        this.f6293g = str;
        this.f6294h = z10;
        this.f6295i = z11;
        this.f6296j = z12;
        this.f6297k = stockProfileImageEntity;
        this.f6298l = z13;
        this.f6299m = z14;
        this.f6300n = i10;
        this.f6301o = z15;
        this.f6302p = z16;
        this.f6303q = i11;
        this.f6304r = i12;
        this.f6305s = z17;
        this.f6306t = iVar;
        this.f6307u = bool;
    }

    @Override // ea.g0
    public final boolean c() {
        return this.f6299m;
    }

    @Override // ea.g0
    public final boolean d() {
        return this.f6302p;
    }

    @Override // ea.g0
    public final int e() {
        return this.f6300n;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        g0 g0Var = (g0) obj;
        return q.b(this.f6293g, g0Var.zzc()) && q.b(Boolean.valueOf(this.f6294h), Boolean.valueOf(g0Var.zze())) && q.b(Boolean.valueOf(this.f6295i), Boolean.valueOf(g0Var.zza())) && q.b(Boolean.valueOf(this.f6296j), Boolean.valueOf(g0Var.zzb())) && q.b(this.f6292f, g0Var.n()) && q.b(this.f6297k, g0Var.zzd()) && q.b(Boolean.valueOf(this.f6298l), Boolean.valueOf(g0Var.zzf())) && q.b(Boolean.valueOf(this.f6299m), Boolean.valueOf(g0Var.c())) && this.f6300n == g0Var.e() && this.f6301o == g0Var.zzh() && this.f6302p == g0Var.d() && this.f6303q == g0Var.g() && this.f6304r == g0Var.f() && this.f6305s == g0Var.w() && q.b(this.f6307u, g0Var.zzo()) && q.b(this.f6306t, g0Var.zzn());
    }

    @Override // ea.g0
    public final int f() {
        return this.f6304r;
    }

    @Override // ea.g0
    public final int g() {
        return this.f6303q;
    }

    public final int hashCode() {
        return q.c(this.f6293g, Boolean.valueOf(this.f6294h), Boolean.valueOf(this.f6295i), Boolean.valueOf(this.f6296j), this.f6292f, this.f6297k, Boolean.valueOf(this.f6298l), Boolean.valueOf(this.f6299m), Integer.valueOf(this.f6300n), Boolean.valueOf(this.f6301o), Boolean.valueOf(this.f6302p), Integer.valueOf(this.f6303q), Integer.valueOf(this.f6304r), Boolean.valueOf(this.f6305s), this.f6306t, this.f6307u);
    }

    @Override // l9.p
    @NonNull
    public final Status n() {
        return this.f6292f;
    }

    @NonNull
    public final String toString() {
        return q.d(this).a("GamerTag", this.f6293g).a("IsGamerTagExplicitlySet", Boolean.valueOf(this.f6294h)).a("IsProfileVisible", Boolean.valueOf(this.f6295i)).a("IsVisibilityExplicitlySet", Boolean.valueOf(this.f6296j)).a("Status", this.f6292f).a("StockProfileImage", this.f6297k).a("IsProfileDiscoverable", Boolean.valueOf(this.f6298l)).a("AutoSignIn", Boolean.valueOf(this.f6299m)).a("httpErrorCode", Integer.valueOf(this.f6300n)).a("IsSettingsChangesProhibited", Boolean.valueOf(this.f6301o)).a("AllowFriendInvites", Boolean.valueOf(this.f6302p)).a("ProfileVisibility", Integer.valueOf(this.f6303q)).a("global_friends_list_visibility", Integer.valueOf(this.f6304r)).a("always_auto_sign_in", Boolean.valueOf(this.f6305s)).a("profileless_recall_summary", this.f6306t).a("games_streaks_enabled", this.f6307u).toString();
    }

    @Override // ea.g0
    public final boolean w() {
        return this.f6305s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.t(parcel, 1, this.f6292f, i10, false);
        c.v(parcel, 2, this.f6293g, false);
        c.c(parcel, 3, this.f6294h);
        c.c(parcel, 4, this.f6295i);
        c.c(parcel, 5, this.f6296j);
        c.t(parcel, 6, this.f6297k, i10, false);
        c.c(parcel, 7, this.f6298l);
        c.c(parcel, 8, this.f6299m);
        c.n(parcel, 9, this.f6300n);
        c.c(parcel, 10, this.f6301o);
        c.c(parcel, 11, this.f6302p);
        c.n(parcel, 12, this.f6303q);
        c.n(parcel, 13, this.f6304r);
        c.c(parcel, 14, this.f6305s);
        c.t(parcel, 15, this.f6306t, i10, false);
        c.e(parcel, 16, this.f6307u, false);
        c.b(parcel, iA);
    }

    @Override // ea.g0
    public final boolean zza() {
        return this.f6295i;
    }

    @Override // ea.g0
    public final boolean zzb() {
        return this.f6296j;
    }

    @Override // ea.g0
    @NonNull
    public final String zzc() {
        return this.f6293g;
    }

    @Override // ea.g0
    @NonNull
    public final a zzd() {
        return this.f6297k;
    }

    @Override // ea.g0
    public final boolean zze() {
        return this.f6294h;
    }

    @Override // ea.g0
    public final boolean zzf() {
        return this.f6298l;
    }

    @Override // ea.g0
    public final boolean zzh() {
        return this.f6301o;
    }

    @Override // ea.g0
    public final i zzn() {
        return this.f6306t;
    }

    @Override // ea.g0
    public final Boolean zzo() {
        return this.f6307u;
    }
}
