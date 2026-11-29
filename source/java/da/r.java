package da;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class r extends y {

    @NonNull
    public static final Parcelable.Creator<r> CREATOR = new s0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final u f12143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final w f12144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final byte[] f12145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final List f12146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Double f12147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f12148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f12149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f12150m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a0 f12151n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f12152o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d f12153p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f12154q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ResultReceiver f12155r;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u f12156a;
        public w b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f12157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f12158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Double f12159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List f12160f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public k f12161g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Integer f12162h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public a0 f12163i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public c f12164j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public d f12165k;

        @NonNull
        public r a() {
            u uVar = this.f12156a;
            w wVar = this.b;
            byte[] bArr = this.f12157c;
            List list = this.f12158d;
            Double d10 = this.f12159e;
            List list2 = this.f12160f;
            k kVar = this.f12161g;
            Integer num = this.f12162h;
            a0 a0Var = this.f12163i;
            c cVar = this.f12164j;
            return new r(uVar, wVar, bArr, list, d10, list2, kVar, num, a0Var, cVar == null ? null : cVar.toString(), this.f12165k, null, null);
        }

        @NonNull
        public a b(c cVar) {
            this.f12164j = cVar;
            return this;
        }

        @NonNull
        public a c(d dVar) {
            this.f12165k = dVar;
            return this;
        }

        @NonNull
        public a d(k kVar) {
            this.f12161g = kVar;
            return this;
        }

        @NonNull
        public a e(@NonNull byte[] bArr) {
            this.f12157c = (byte[]) o9.s.l(bArr);
            return this;
        }

        @NonNull
        public a f(List<s> list) {
            this.f12160f = list;
            return this;
        }

        @NonNull
        public a g(@NonNull List<t> list) {
            this.f12158d = (List) o9.s.l(list);
            return this;
        }

        @NonNull
        public a h(@NonNull u uVar) {
            this.f12156a = (u) o9.s.l(uVar);
            return this;
        }

        @NonNull
        public a i(Double d10) {
            this.f12159e = d10;
            return this;
        }

        @NonNull
        public a j(@NonNull w wVar) {
            this.b = (w) o9.s.l(wVar);
            return this;
        }
    }

    public r(@NonNull u uVar, @NonNull w wVar, @NonNull byte[] bArr, @NonNull List list, Double d10, List list2, k kVar, Integer num, a0 a0Var, String str, d dVar, String str2, ResultReceiver resultReceiver) {
        this.f12155r = resultReceiver;
        if (str2 != null) {
            try {
                r rVarM3 = M3(new JSONObject(str2));
                this.f12143f = rVarM3.f12143f;
                this.f12144g = rVarM3.f12144g;
                this.f12145h = rVarM3.f12145h;
                this.f12146i = rVarM3.f12146i;
                this.f12147j = rVarM3.f12147j;
                this.f12148k = rVarM3.f12148k;
                this.f12149l = rVarM3.f12149l;
                this.f12150m = rVarM3.f12150m;
                this.f12151n = rVarM3.f12151n;
                this.f12152o = rVarM3.f12152o;
                this.f12153p = rVarM3.f12153p;
                this.f12154q = str2;
                return;
            } catch (JSONException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.f12143f = (u) o9.s.l(uVar);
        this.f12144g = (w) o9.s.l(wVar);
        this.f12145h = (byte[]) o9.s.l(bArr);
        this.f12146i = (List) o9.s.l(list);
        this.f12147j = d10;
        this.f12148k = list2;
        this.f12149l = kVar;
        this.f12150m = num;
        this.f12151n = a0Var;
        if (str != null) {
            try {
                this.f12152o = c.a(str);
            } catch (c.a e11) {
                throw new IllegalArgumentException(e11);
            }
        } else {
            this.f12152o = null;
        }
        this.f12153p = dVar;
        this.f12154q = null;
    }

    @NonNull
    public static r M3(@NonNull JSONObject jSONObject) throws JSONException {
        fb.m0 m0VarC;
        a aVar = new a();
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        Parcelable.Creator<u> creator = u.CREATOR;
        aVar.h(new u(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null));
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        Parcelable.Creator<w> creator2 = w.CREATOR;
        aVar.j(new w(v9.c.a(jSONObject3.getString("id")), jSONObject3.getString("name"), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName")));
        aVar.e(v9.c.a(jSONObject.getString("challenge")));
        JSONArray jSONArray = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i10);
            try {
                m0VarC = fb.m0.d(new t(jSONObject4.getString(Payload.TYPE), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                m0VarC = fb.m0.c();
            }
            if (m0VarC.b()) {
                arrayList.add(m0VarC.a());
            }
        }
        aVar.g(arrayList);
        if (jSONObject.has("timeout")) {
            aVar.i(Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d));
        }
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("excludeCredentials");
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                arrayList2.add(s.D3(jSONArray2.getJSONObject(i11)));
            }
            aVar.f(arrayList2);
        }
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject5 = jSONObject.getJSONObject("authenticatorSelection");
            Parcelable.Creator<k> creator3 = k.CREATOR;
            aVar.d(new k(jSONObject5.has("authenticatorAttachment") ? jSONObject5.optString("authenticatorAttachment") : null, jSONObject5.has("requireResidentKey") ? Boolean.valueOf(jSONObject5.optBoolean("requireResidentKey")) : null, jSONObject5.has("userVerification") ? jSONObject5.optString("userVerification") : null, jSONObject5.has("residentKey") ? jSONObject5.optString("residentKey") : null));
        }
        if (jSONObject.has("extensions")) {
            aVar.c(d.C3(jSONObject.getJSONObject("extensions")));
        }
        if (jSONObject.has("attestation")) {
            try {
                aVar.b(c.a(jSONObject.getString("attestation")));
            } catch (c.a e10) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e10);
                aVar.b(c.NONE);
            }
        }
        return aVar.a();
    }

    public String A3() {
        c cVar = this.f12152o;
        if (cVar == null) {
            return null;
        }
        return cVar.toString();
    }

    public d B3() {
        return this.f12153p;
    }

    public k C3() {
        return this.f12149l;
    }

    @NonNull
    public byte[] D3() {
        return this.f12145h;
    }

    public List<s> E3() {
        return this.f12148k;
    }

    public String F3() {
        return this.f12154q;
    }

    @NonNull
    public List<t> G3() {
        return this.f12146i;
    }

    public Integer H3() {
        return this.f12150m;
    }

    @NonNull
    public u I3() {
        return this.f12143f;
    }

    public Double J3() {
        return this.f12147j;
    }

    public a0 K3() {
        return this.f12151n;
    }

    @NonNull
    public w L3() {
        return this.f12144g;
    }

    public boolean equals(@NonNull Object obj) {
        List list;
        List list2;
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return o9.q.b(this.f12143f, rVar.f12143f) && o9.q.b(this.f12144g, rVar.f12144g) && Arrays.equals(this.f12145h, rVar.f12145h) && o9.q.b(this.f12147j, rVar.f12147j) && this.f12146i.containsAll(rVar.f12146i) && rVar.f12146i.containsAll(this.f12146i) && (((list = this.f12148k) == null && rVar.f12148k == null) || (list != null && (list2 = rVar.f12148k) != null && list.containsAll(list2) && rVar.f12148k.containsAll(this.f12148k))) && o9.q.b(this.f12149l, rVar.f12149l) && o9.q.b(this.f12150m, rVar.f12150m) && o9.q.b(this.f12151n, rVar.f12151n) && o9.q.b(this.f12152o, rVar.f12152o) && o9.q.b(this.f12153p, rVar.f12153p) && o9.q.b(this.f12154q, rVar.f12154q);
    }

    public int hashCode() {
        return o9.q.c(this.f12143f, this.f12144g, Integer.valueOf(Arrays.hashCode(this.f12145h)), this.f12146i, this.f12147j, this.f12148k, this.f12149l, this.f12150m, this.f12151n, this.f12152o, this.f12153p, this.f12154q);
    }

    @NonNull
    public final String toString() {
        d dVar = this.f12153p;
        c cVar = this.f12152o;
        a0 a0Var = this.f12151n;
        k kVar = this.f12149l;
        List list = this.f12148k;
        List list2 = this.f12146i;
        byte[] bArr = this.f12145h;
        w wVar = this.f12144g;
        return "PublicKeyCredentialCreationOptions{\n rp=" + String.valueOf(this.f12143f) + ", \n user=" + String.valueOf(wVar) + ", \n challenge=" + v9.c.b(bArr) + ", \n parameters=" + String.valueOf(list2) + ", \n timeoutSeconds=" + this.f12147j + ", \n excludeList=" + String.valueOf(list) + ", \n authenticatorSelection=" + String.valueOf(kVar) + ", \n requestId=" + this.f12150m + ", \n tokenBinding=" + String.valueOf(a0Var) + ", \n attestationConveyancePreference=" + String.valueOf(cVar) + ", \n authenticationExtensions=" + String.valueOf(dVar) + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.t(parcel, 2, I3(), i10, false);
        p9.c.t(parcel, 3, L3(), i10, false);
        p9.c.g(parcel, 4, D3(), false);
        p9.c.z(parcel, 5, G3(), false);
        p9.c.j(parcel, 6, J3(), false);
        p9.c.z(parcel, 7, E3(), false);
        p9.c.t(parcel, 8, C3(), i10, false);
        p9.c.q(parcel, 9, H3(), false);
        p9.c.t(parcel, 10, K3(), i10, false);
        p9.c.v(parcel, 11, A3(), false);
        p9.c.t(parcel, 12, B3(), i10, false);
        p9.c.v(parcel, 13, F3(), false);
        p9.c.t(parcel, 14, this.f12155r, i10, false);
        p9.c.b(parcel, iA);
    }

    public r(@NonNull String str) {
        try {
            r rVarM3 = M3(new JSONObject(str));
            this.f12143f = rVarM3.f12143f;
            this.f12144g = rVarM3.f12144g;
            this.f12145h = rVarM3.f12145h;
            this.f12146i = rVarM3.f12146i;
            this.f12147j = rVarM3.f12147j;
            this.f12148k = rVarM3.f12148k;
            this.f12149l = rVarM3.f12149l;
            this.f12150m = rVarM3.f12150m;
            this.f12151n = rVarM3.f12151n;
            this.f12152o = rVarM3.f12152o;
            this.f12153p = rVarM3.f12153p;
            this.f12154q = str;
        } catch (JSONException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
