package da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import fb.m3;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class w extends p9.a {

    @NonNull
    public static final Parcelable.Creator<w> CREATOR = new y0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final m3 f12177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final String f12178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final String f12180i;

    public w(m3 m3Var, String str, String str2, String str3) {
        this.f12177f = (m3) o9.s.l(m3Var);
        this.f12178g = (String) o9.s.l(str);
        this.f12179h = str2;
        this.f12180i = (String) o9.s.l(str3);
    }

    public String A3() {
        return this.f12179h;
    }

    @NonNull
    public byte[] B3() {
        return this.f12177f.n();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return o9.q.b(this.f12177f, wVar.f12177f) && o9.q.b(this.f12178g, wVar.f12178g) && o9.q.b(this.f12179h, wVar.f12179h) && o9.q.b(this.f12180i, wVar.f12180i);
    }

    @NonNull
    public String getName() {
        return this.f12178g;
    }

    public int hashCode() {
        return o9.q.c(this.f12177f, this.f12178g, this.f12179h, this.f12180i);
    }

    @NonNull
    public String m() {
        return this.f12180i;
    }

    @NonNull
    public final String toString() {
        return "PublicKeyCredentialUserEntity{\n id=" + v9.c.b(this.f12177f.n()) + ", \n name='" + this.f12178g + "', \n icon='" + this.f12179h + "', \n displayName='" + this.f12180i + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.g(parcel, 2, B3(), false);
        p9.c.v(parcel, 3, getName(), false);
        p9.c.v(parcel, 4, A3(), false);
        p9.c.v(parcel, 5, m(), false);
        p9.c.b(parcel, iA);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w(@NonNull byte[] bArr, @NonNull String str, String str2, @NonNull String str3) {
        byte[] bArr2 = (byte[]) o9.s.l(bArr);
        m3 m3Var = m3.b;
        this(m3.m(bArr2, 0, bArr2.length), str, str2, str3);
    }
}
