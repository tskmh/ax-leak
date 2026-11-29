package da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class u extends p9.a {

    @NonNull
    public static final Parcelable.Creator<u> CREATOR = new w0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final String f12172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final String f12173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12174h;

    public u(@NonNull String str, @NonNull String str2, String str3) {
        this.f12172f = (String) o9.s.l(str);
        this.f12173g = (String) o9.s.l(str2);
        this.f12174h = str3;
    }

    public String A3() {
        return this.f12174h;
    }

    @NonNull
    public String B3() {
        return this.f12172f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return o9.q.b(this.f12172f, uVar.f12172f) && o9.q.b(this.f12173g, uVar.f12173g) && o9.q.b(this.f12174h, uVar.f12174h);
    }

    @NonNull
    public String getName() {
        return this.f12173g;
    }

    public int hashCode() {
        return o9.q.c(this.f12172f, this.f12173g, this.f12174h);
    }

    @NonNull
    public final String toString() {
        return "PublicKeyCredentialRpEntity{\n id='" + this.f12172f + "', \n name='" + this.f12173g + "', \n icon='" + this.f12174h + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.v(parcel, 2, B3(), false);
        p9.c.v(parcel, 3, getName(), false);
        p9.c.v(parcel, 4, A3(), false);
        p9.c.b(parcel, iA);
    }
}
