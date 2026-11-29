package nf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import o9.q;
import wa.u;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class j extends p9.a {
    public static final Parcelable.Creator<j> CREATOR = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f25551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f25553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f25554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f25555j;

    public j(boolean z10, int i10, String str, Bundle bundle, Bundle bundle2) {
        this.f25551f = z10;
        this.f25552g = i10;
        this.f25553h = str;
        this.f25554i = bundle == null ? new Bundle() : bundle;
        this.f25555j = bundle2;
        ClassLoader classLoader = j.class.getClassLoader();
        u.a(classLoader);
        bundle2.setClassLoader(classLoader);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return q.b(Boolean.valueOf(this.f25551f), Boolean.valueOf(jVar.f25551f)) && q.b(Integer.valueOf(this.f25552g), Integer.valueOf(jVar.f25552g)) && q.b(this.f25553h, jVar.f25553h) && Thing.E3(this.f25554i, jVar.f25554i) && Thing.E3(this.f25555j, jVar.f25555j);
    }

    public final int hashCode() {
        return q.c(Boolean.valueOf(this.f25551f), Integer.valueOf(this.f25552g), this.f25553h, Integer.valueOf(Thing.C3(this.f25554i)), Integer.valueOf(Thing.C3(this.f25555j)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("worksOffline: ");
        sb2.append(this.f25551f);
        sb2.append(", score: ");
        sb2.append(this.f25552g);
        if (!this.f25553h.isEmpty()) {
            sb2.append(", accountEmail: ");
            sb2.append(this.f25553h);
        }
        Bundle bundle = this.f25554i;
        if (bundle != null && !bundle.isEmpty()) {
            sb2.append(", Properties { ");
            Thing.D3(this.f25554i, sb2);
            sb2.append("}");
        }
        if (!this.f25555j.isEmpty()) {
            sb2.append(", embeddingProperties { ");
            Thing.D3(this.f25555j, sb2);
            sb2.append("}");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.c(parcel, 1, this.f25551f);
        p9.c.n(parcel, 2, this.f25552g);
        p9.c.v(parcel, 3, this.f25553h, false);
        p9.c.f(parcel, 4, this.f25554i, false);
        p9.c.f(parcel, 5, this.f25555j, false);
        p9.c.b(parcel, iA);
    }
}
