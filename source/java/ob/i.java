package ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class i extends p9.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f27478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f27479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bf f27480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f27481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f27482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f27483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f27484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f27485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i0 f27486n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f27487o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i0 f27488p;

    public i(i iVar) {
        o9.s.l(iVar);
        this.f27478f = iVar.f27478f;
        this.f27479g = iVar.f27479g;
        this.f27480h = iVar.f27480h;
        this.f27481i = iVar.f27481i;
        this.f27482j = iVar.f27482j;
        this.f27483k = iVar.f27483k;
        this.f27484l = iVar.f27484l;
        this.f27485m = iVar.f27485m;
        this.f27486n = iVar.f27486n;
        this.f27487o = iVar.f27487o;
        this.f27488p = iVar.f27488p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.v(parcel, 2, this.f27478f, false);
        p9.c.v(parcel, 3, this.f27479g, false);
        p9.c.t(parcel, 4, this.f27480h, i10, false);
        p9.c.r(parcel, 5, this.f27481i);
        p9.c.c(parcel, 6, this.f27482j);
        p9.c.v(parcel, 7, this.f27483k, false);
        p9.c.t(parcel, 8, this.f27484l, i10, false);
        p9.c.r(parcel, 9, this.f27485m);
        p9.c.t(parcel, 10, this.f27486n, i10, false);
        p9.c.r(parcel, 11, this.f27487o);
        p9.c.t(parcel, 12, this.f27488p, i10, false);
        p9.c.b(parcel, iA);
    }

    public i(String str, String str2, bf bfVar, long j10, boolean z10, String str3, i0 i0Var, long j11, i0 i0Var2, long j12, i0 i0Var3) {
        this.f27478f = str;
        this.f27479g = str2;
        this.f27480h = bfVar;
        this.f27481i = j10;
        this.f27482j = z10;
        this.f27483k = str3;
        this.f27484l = i0Var;
        this.f27485m = j11;
        this.f27486n = i0Var2;
        this.f27487o = j12;
        this.f27488p = i0Var3;
    }
}
