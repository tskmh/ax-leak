package gb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e extends ha.p {
    public static final Parcelable.Creator<e> CREATOR = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f17646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f17647g;

    public e(Bundle bundle, IBinder iBinder) {
        this.f17646f = bundle;
        this.f17647g = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Bundle bundle = this.f17646f;
        int iA = p9.c.a(parcel);
        p9.c.f(parcel, 1, bundle, false);
        p9.c.m(parcel, 2, this.f17647g, false);
        p9.c.b(parcel, iA);
    }

    public e(d dVar) {
        this.f17646f = dVar.a();
        this.f17647g = dVar.f17638a;
    }
}
