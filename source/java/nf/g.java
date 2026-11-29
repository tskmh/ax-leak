package nf;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import wa.f0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class g extends p9.a {
    public static final Parcelable.Creator<g> CREATOR = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Thing[] f25544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String[] f25545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String[] f25546i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0 f25547j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f25548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f25549l;

    public g(int i10, Thing[] thingArr, String[] strArr, String[] strArr2, f0 f0Var, String str, String str2) {
        if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 6 && i10 != 7) {
            i10 = 0;
        }
        this.f25543f = i10;
        this.f25544g = thingArr;
        this.f25545h = strArr;
        this.f25546i = strArr2;
        this.f25547j = f0Var;
        this.f25548k = str;
        this.f25549l = str2;
    }

    public static g A3() {
        return new g(4, null, null, null, null, null, null);
    }

    public static g B3(Thing... thingArr) {
        return new g(1, thingArr, null, null, null, null, null);
    }

    public static g a(String... strArr) {
        return new g(3, null, strArr, null, null, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.n(parcel, 1, this.f25543f);
        p9.c.y(parcel, 2, this.f25544g, i10, false);
        p9.c.w(parcel, 3, this.f25545h, false);
        p9.c.w(parcel, 5, this.f25546i, false);
        p9.c.t(parcel, 6, this.f25547j, i10, false);
        p9.c.v(parcel, 7, this.f25548k, false);
        p9.c.v(parcel, 8, this.f25549l, false);
        p9.c.b(parcel, iA);
    }
}
