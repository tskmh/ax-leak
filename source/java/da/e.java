package da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class e extends p9.a {

    @NonNull
    public static final Parcelable.Creator<e> CREATOR = new k1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f12065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n1 f12066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f12067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p1 f12068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f12069j;

    public e(d0 d0Var, n1 n1Var, f fVar, p1 p1Var, String str) {
        this.f12065f = d0Var;
        this.f12066g = n1Var;
        this.f12067h = fVar;
        this.f12068i = p1Var;
        this.f12069j = str;
    }

    public f A3() {
        return this.f12067h;
    }

    public d0 B3() {
        return this.f12065f;
    }

    @NonNull
    public final JSONObject C3() {
        try {
            JSONObject jSONObject = new JSONObject();
            f fVar = this.f12067h;
            if (fVar != null) {
                jSONObject.put("credProps", fVar.B3());
            }
            d0 d0Var = this.f12065f;
            if (d0Var != null) {
                jSONObject.put("uvm", d0Var.B3());
            }
            p1 p1Var = this.f12068i;
            if (p1Var != null) {
                jSONObject.put("prf", p1Var.A3());
            }
            String str = this.f12069j;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o9.q.b(this.f12065f, eVar.f12065f) && o9.q.b(this.f12066g, eVar.f12066g) && o9.q.b(this.f12067h, eVar.f12067h) && o9.q.b(this.f12068i, eVar.f12068i) && o9.q.b(this.f12069j, eVar.f12069j);
    }

    public int hashCode() {
        return o9.q.c(this.f12065f, this.f12066g, this.f12067h, this.f12068i, this.f12069j);
    }

    @NonNull
    public final String toString() {
        return "AuthenticationExtensionsClientOutputs{" + C3().toString() + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.t(parcel, 1, B3(), i10, false);
        p9.c.t(parcel, 2, this.f12066g, i10, false);
        p9.c.t(parcel, 3, A3(), i10, false);
        p9.c.t(parcel, 4, this.f12068i, i10, false);
        p9.c.v(parcel, 5, this.f12069j, false);
        p9.c.b(parcel, iA);
    }
}
