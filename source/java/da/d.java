package da;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class d extends p9.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new l1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f12041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y1 f12042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0 f12043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e2 f12044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h0 f12045j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f12046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a2 f12047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m0 f12048m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p f12049n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q0 f12050o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a1 f12051p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o0 f12052q;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f12053a;
        public b0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public y1 f12054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e2 f12055d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public h0 f12056e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public j0 f12057f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a2 f12058g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public m0 f12059h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public p f12060i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public q0 f12061j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public a1 f12062k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public o0 f12063l;

        @NonNull
        public d a() {
            return new d(this.f12053a, this.f12054c, this.b, this.f12055d, this.f12056e, this.f12057f, this.f12058g, this.f12059h, this.f12060i, this.f12061j, this.f12062k, this.f12063l);
        }

        @NonNull
        public a b(o oVar) {
            this.f12053a = oVar;
            return this;
        }

        @NonNull
        public a c(p pVar) {
            this.f12060i = pVar;
            return this;
        }

        @NonNull
        public a d(b0 b0Var) {
            this.b = b0Var;
            return this;
        }

        public final a e(y1 y1Var) {
            this.f12054c = y1Var;
            return this;
        }

        public final a f(a2 a2Var) {
            this.f12058g = a2Var;
            return this;
        }

        public final a g(e2 e2Var) {
            this.f12055d = e2Var;
            return this;
        }

        public final a h(h0 h0Var) {
            this.f12056e = h0Var;
            return this;
        }

        public final a i(j0 j0Var) {
            this.f12057f = j0Var;
            return this;
        }

        public final a j(m0 m0Var) {
            this.f12059h = m0Var;
            return this;
        }

        public final a k(q0 q0Var) {
            this.f12061j = q0Var;
            return this;
        }

        public final a l(a1 a1Var) {
            this.f12062k = a1Var;
            return this;
        }
    }

    public d(o oVar, y1 y1Var, b0 b0Var, e2 e2Var, h0 h0Var, j0 j0Var, a2 a2Var, m0 m0Var, p pVar, q0 q0Var, a1 a1Var, o0 o0Var) {
        this.f12041f = oVar;
        this.f12043h = b0Var;
        this.f12042g = y1Var;
        this.f12044i = e2Var;
        this.f12045j = h0Var;
        this.f12046k = j0Var;
        this.f12047l = a2Var;
        this.f12048m = m0Var;
        this.f12049n = pVar;
        this.f12050o = q0Var;
        this.f12051p = a1Var;
        this.f12052q = o0Var;
    }

    @NonNull
    public static d C3(@NonNull JSONObject jSONObject) throws JSONException {
        a aVar = new a();
        if (jSONObject.has("fidoAppIdExtension")) {
            aVar.b(new o(jSONObject.getJSONObject("fidoAppIdExtension").getString("appid")));
        }
        if (jSONObject.has("appid")) {
            aVar.b(new o(jSONObject.getString("appid")));
        }
        if (jSONObject.has("prf")) {
            if (jSONObject.has("prfAlreadyHashed")) {
                throw new JSONException("both prf and prfAlreadyHashed extensions found");
            }
            aVar.k(q0.a(jSONObject.getJSONObject("prf"), false));
        } else if (jSONObject.has("prfAlreadyHashed")) {
            aVar.k(q0.a(jSONObject.getJSONObject("prfAlreadyHashed"), true));
        }
        if (jSONObject.has("cableAuthenticationExtension")) {
            JSONArray jSONArray = jSONObject.getJSONArray("cableAuthenticationExtension");
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                arrayList.add(new w1(jSONObject2.getLong("version"), Base64.decode(jSONObject2.getString("clientEid"), 11), Base64.decode(jSONObject2.getString("authenticatorEid"), 11), Base64.decode(jSONObject2.getString("sessionPreKey"), 11)));
            }
            aVar.e(new y1(arrayList));
        }
        if (jSONObject.has("userVerificationMethodExtension")) {
            aVar.d(new b0(jSONObject.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")));
        }
        if (jSONObject.has("google_multiAssertionExtension")) {
            aVar.g(new e2(jSONObject.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")));
        }
        if (jSONObject.has("google_sessionIdExtension")) {
            aVar.h(new h0(jSONObject.getJSONObject("google_sessionIdExtension").getInt("sessionId")));
        }
        if (jSONObject.has("google_silentVerificationExtension")) {
            aVar.i(new j0(jSONObject.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")));
        }
        if (jSONObject.has("devicePublicKeyExtension")) {
            aVar.f(new a2(jSONObject.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey")));
        }
        if (jSONObject.has("google_tunnelServerIdExtension")) {
            aVar.j(new m0(jSONObject.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")));
        }
        if (jSONObject.has("google_thirdPartyPaymentExtension")) {
            aVar.c(new p(jSONObject.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")));
        }
        if (jSONObject.has("txAuthSimple")) {
            aVar.l(new a1(jSONObject.getString("txAuthSimple")));
        }
        return aVar.a();
    }

    public o A3() {
        return this.f12041f;
    }

    public b0 B3() {
        return this.f12043h;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o9.q.b(this.f12041f, dVar.f12041f) && o9.q.b(this.f12042g, dVar.f12042g) && o9.q.b(this.f12043h, dVar.f12043h) && o9.q.b(this.f12044i, dVar.f12044i) && o9.q.b(this.f12045j, dVar.f12045j) && o9.q.b(this.f12046k, dVar.f12046k) && o9.q.b(this.f12047l, dVar.f12047l) && o9.q.b(this.f12048m, dVar.f12048m) && o9.q.b(this.f12049n, dVar.f12049n) && o9.q.b(this.f12050o, dVar.f12050o) && o9.q.b(this.f12051p, dVar.f12051p) && o9.q.b(this.f12052q, dVar.f12052q);
    }

    public int hashCode() {
        return o9.q.c(this.f12041f, this.f12042g, this.f12043h, this.f12044i, this.f12045j, this.f12046k, this.f12047l, this.f12048m, this.f12049n, this.f12050o, this.f12051p, this.f12052q);
    }

    @NonNull
    public final String toString() {
        a1 a1Var = this.f12051p;
        q0 q0Var = this.f12050o;
        p pVar = this.f12049n;
        m0 m0Var = this.f12048m;
        a2 a2Var = this.f12047l;
        j0 j0Var = this.f12046k;
        h0 h0Var = this.f12045j;
        e2 e2Var = this.f12044i;
        b0 b0Var = this.f12043h;
        y1 y1Var = this.f12042g;
        return "AuthenticationExtensions{\n fidoAppIdExtension=" + String.valueOf(this.f12041f) + ", \n cableAuthenticationExtension=" + String.valueOf(y1Var) + ", \n userVerificationMethodExtension=" + String.valueOf(b0Var) + ", \n googleMultiAssertionExtension=" + String.valueOf(e2Var) + ", \n googleSessionIdExtension=" + String.valueOf(h0Var) + ", \n googleSilentVerificationExtension=" + String.valueOf(j0Var) + ", \n devicePublicKeyExtension=" + String.valueOf(a2Var) + ", \n googleTunnelServerIdExtension=" + String.valueOf(m0Var) + ", \n googleThirdPartyPaymentExtension=" + String.valueOf(pVar) + ", \n prfExtension=" + String.valueOf(q0Var) + ", \n simpleTransactionAuthorizationExtension=" + String.valueOf(a1Var) + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = p9.c.a(parcel);
        p9.c.t(parcel, 2, A3(), i10, false);
        p9.c.t(parcel, 3, this.f12042g, i10, false);
        p9.c.t(parcel, 4, B3(), i10, false);
        p9.c.t(parcel, 5, this.f12044i, i10, false);
        p9.c.t(parcel, 6, this.f12045j, i10, false);
        p9.c.t(parcel, 7, this.f12046k, i10, false);
        p9.c.t(parcel, 8, this.f12047l, i10, false);
        p9.c.t(parcel, 9, this.f12048m, i10, false);
        p9.c.t(parcel, 10, this.f12049n, i10, false);
        p9.c.t(parcel, 11, this.f12050o, i10, false);
        p9.c.t(parcel, 12, this.f12051p, i10, false);
        p9.c.t(parcel, 13, this.f12052q, i10, false);
        p9.c.b(parcel, iA);
    }
}
