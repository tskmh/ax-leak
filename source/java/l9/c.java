package l9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c extends p9.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = v.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f22020i = B3().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public static final c f22021j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f22022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22024h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f22025a;
        public boolean b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f22026c;

        @NonNull
        public c a() {
            c cVar = new c(this.f22025a, this.b);
            cVar.C3(this.f22026c);
            return cVar;
        }

        @NonNull
        public a b(f fVar) {
            this.f22025a = fVar;
            return this;
        }

        public final /* synthetic */ a c(boolean z10) {
            this.f22026c = z10;
            return this;
        }
    }

    static {
        a aVarB3 = B3();
        aVarB3.c(true);
        f22021j = aVarB3.a();
    }

    public c(f fVar, boolean z10) {
        this.f22022f = fVar;
        this.f22023g = z10;
    }

    @NonNull
    public static final c A3() {
        return f22020i;
    }

    @NonNull
    public static a B3() {
        return new a();
    }

    @NonNull
    public static final c a(@NonNull f fVar) {
        a aVarB3 = B3();
        aVarB3.b(fVar);
        return aVarB3.a();
    }

    public final /* synthetic */ void C3(boolean z10) {
        this.f22024h = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o9.q.b(this.f22022f, cVar.f22022f) && this.f22024h == cVar.f22024h && this.f22023g == cVar.f22023g;
    }

    public final int hashCode() {
        return o9.q.c(this.f22022f, Boolean.valueOf(this.f22024h), Boolean.valueOf(this.f22023g));
    }

    @NonNull
    public final String toString() {
        String strValueOf = String.valueOf(this.f22022f);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 31);
        sb2.append("ApiMetadata(complianceOptions=");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        if (this.f22024h) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iA = p9.c.a(parcel);
        p9.c.t(parcel, 1, this.f22022f, i10, false);
        p9.c.c(parcel, 2, this.f22023g);
        p9.c.b(parcel, iA);
    }
}
