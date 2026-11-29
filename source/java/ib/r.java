package ib;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r extends p9.a {
    public static final Parcelable.Creator<r> CREATOR = new s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f19368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mb.r f19369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PendingIntent f19370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final mb.o f19371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f19372k;

    public r(int i10, p pVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.f19367f = i10;
        this.f19368g = pVar;
        d cVar = null;
        this.f19369h = iBinder == null ? null : mb.q.s2(iBinder);
        this.f19370i = pendingIntent;
        this.f19371j = iBinder2 == null ? null : mb.n.s2(iBinder2);
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            cVar = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new c(iBinder3);
        }
        this.f19372k = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, mb.o] */
    public static r A3(mb.o oVar, d dVar) {
        if (dVar == null) {
            dVar = null;
        }
        return new r(2, null, null, null, oVar, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, mb.r] */
    public static r a(mb.r rVar, d dVar) {
        if (dVar == null) {
            dVar = null;
        }
        return new r(2, null, rVar, null, null, dVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.n(parcel, 1, this.f19367f);
        p9.c.t(parcel, 2, this.f19368g, i10, false);
        mb.r rVar = this.f19369h;
        p9.c.m(parcel, 3, rVar == null ? null : rVar.asBinder(), false);
        p9.c.t(parcel, 4, this.f19370i, i10, false);
        mb.o oVar = this.f19371j;
        p9.c.m(parcel, 5, oVar == null ? null : oVar.asBinder(), false);
        d dVar = this.f19372k;
        p9.c.m(parcel, 6, dVar != null ? dVar.asBinder() : null, false);
        p9.c.b(parcel, iA);
    }
}
