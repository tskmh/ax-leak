package s9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import o9.s;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class h extends p9.a {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f31292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f31293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f31294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f31295k;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f31296a;
        public final long b;

        public a(long j10, long j11) {
            s.o(j11);
            this.f31296a = j10;
            this.b = j11;
        }
    }

    public h(int i10, int i11, Long l10, Long l11, int i12) {
        this.f31290f = i10;
        this.f31291g = i11;
        this.f31292h = l10;
        this.f31293i = l11;
        this.f31294j = i12;
        this.f31295k = (l10 == null || l11 == null || l11.longValue() == 0) ? null : new a(l10.longValue(), l11.longValue());
    }

    public int A3() {
        return this.f31294j;
    }

    public int B3() {
        return this.f31291g;
    }

    public int C3() {
        return this.f31290f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.n(parcel, 1, C3());
        p9.c.n(parcel, 2, B3());
        p9.c.s(parcel, 3, this.f31292h, false);
        p9.c.s(parcel, 4, this.f31293i, false);
        p9.c.n(parcel, 5, A3());
        p9.c.b(parcel, iA);
    }
}
