package f9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o9.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class e extends p9.a {

    @NonNull
    public static final Parcelable.Creator<e> CREATOR = new j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final Bundle f15740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f15741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f15742h;

    public static class a extends p9.a {

        @NonNull
        public static final Parcelable.Creator<a> CREATOR = new g();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f15743f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f15744g;

        public a(byte[] bArr, String str) {
            this.f15743f = bArr;
            this.f15744g = str;
        }

        @NonNull
        public byte[] A3() {
            return this.f15743f;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            return Arrays.equals(this.f15743f, ((a) obj).f15743f);
        }

        public int hashCode() {
            return q.c(Integer.valueOf(Arrays.hashCode(this.f15743f)));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            int iA = p9.c.a(parcel);
            p9.c.g(parcel, 1, A3(), false);
            p9.c.v(parcel, 2, this.f15744g, false);
            p9.c.b(parcel, iA);
        }

        @NonNull
        public final String zza() {
            return this.f15744g;
        }
    }

    public e(Bundle bundle, List list) {
        this.f15740f = bundle;
        this.f15741g = list;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            map.put(aVar.zza(), aVar);
        }
        this.f15742h = map;
    }

    @NonNull
    public Map<String, a> A3() {
        return Collections.unmodifiableMap(this.f15742h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        Bundle bundle = this.f15740f;
        int iA = p9.c.a(parcel);
        p9.c.f(parcel, 1, bundle, false);
        p9.c.z(parcel, 2, this.f15741g, false);
        p9.c.b(parcel, iA);
    }
}
