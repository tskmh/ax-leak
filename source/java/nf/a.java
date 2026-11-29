package nf;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a extends p9.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f25539g = new a(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f25540h = new a(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f25541i = new a(3);
    public static final Parcelable.Creator<a> CREATOR = new b();

    public a(int i10) {
        this.f25542f = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.n(parcel, 1, this.f25542f);
        p9.c.b(parcel, iA);
    }
}
