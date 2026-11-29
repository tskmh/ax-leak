package da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class k extends p9.a {

    @NonNull
    public static final Parcelable.Creator<k> CREATOR = new u1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f12089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f12090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c0 f12091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z f12092i;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f12093a;
        public Boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public z f12094c;

        @NonNull
        public k a() {
            b bVar = this.f12093a;
            String string = bVar == null ? null : bVar.toString();
            Boolean bool = this.b;
            z zVar = this.f12094c;
            return new k(string, bool, null, zVar == null ? null : zVar.toString());
        }

        @NonNull
        public a b(b bVar) {
            this.f12093a = bVar;
            return this;
        }

        @NonNull
        public a c(Boolean bool) {
            this.b = bool;
            return this;
        }

        @NonNull
        public a d(z zVar) {
            this.f12094c = zVar;
            return this;
        }
    }

    public k(String str, Boolean bool, String str2, String str3) {
        b bVarA;
        z zVarA = null;
        if (str == null) {
            bVarA = null;
        } else {
            try {
                bVarA = b.a(str);
            } catch (b.a | h1 | z.a e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.f12089f = bVarA;
        this.f12090g = bool;
        this.f12091h = str2 == null ? null : c0.a(str2);
        if (str3 != null) {
            zVarA = z.a(str3);
        }
        this.f12092i = zVarA;
    }

    public String A3() {
        b bVar = this.f12089f;
        if (bVar == null) {
            return null;
        }
        return bVar.toString();
    }

    public Boolean B3() {
        return this.f12090g;
    }

    public z C3() {
        z zVar = this.f12092i;
        if (zVar != null) {
            return zVar;
        }
        Boolean bool = this.f12090g;
        if (bool == null || !bool.booleanValue()) {
            return null;
        }
        return z.RESIDENT_KEY_REQUIRED;
    }

    public String D3() {
        z zVarC3 = C3();
        if (zVarC3 == null) {
            return null;
        }
        return zVarC3.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return o9.q.b(this.f12089f, kVar.f12089f) && o9.q.b(this.f12090g, kVar.f12090g) && o9.q.b(this.f12091h, kVar.f12091h) && o9.q.b(C3(), kVar.C3());
    }

    public int hashCode() {
        return o9.q.c(this.f12089f, this.f12090g, this.f12091h, C3());
    }

    @NonNull
    public final String toString() {
        z zVar = this.f12092i;
        c0 c0Var = this.f12091h;
        return "AuthenticatorSelectionCriteria{\n attachment=" + String.valueOf(this.f12089f) + ", \n requireResidentKey=" + this.f12090g + ", \n requireUserVerification=" + String.valueOf(c0Var) + ", \n residentKeyRequirement=" + String.valueOf(zVar) + "\n }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.v(parcel, 2, A3(), false);
        p9.c.e(parcel, 3, B3(), false);
        c0 c0Var = this.f12091h;
        p9.c.v(parcel, 4, c0Var == null ? null : c0Var.toString(), false);
        p9.c.v(parcel, 5, D3(), false);
        p9.c.b(parcel, iA);
    }
}
