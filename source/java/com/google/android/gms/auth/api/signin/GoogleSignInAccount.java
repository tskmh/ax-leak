package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d9.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import o9.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p9.c;
import v9.h;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@Deprecated
public class GoogleSignInAccount extends p9.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new e();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public static final v9.e f6070s = h.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f6075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f6076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f6077l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f6078m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f6079n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f6080o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f6081p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f6082q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Set f6083r = new HashSet();

    public GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.f6071f = i10;
        this.f6072g = str;
        this.f6073h = str2;
        this.f6074i = str3;
        this.f6075j = str4;
        this.f6076k = uri;
        this.f6077l = str5;
        this.f6078m = j10;
        this.f6079n = str6;
        this.f6080o = list;
        this.f6081p = str7;
        this.f6082q = str8;
    }

    @NonNull
    public static GoogleSignInAccount I3(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l10, @NonNull String str7, @NonNull Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l10.longValue(), s.f(str7), new ArrayList((Collection) s.l(set)), str5, str6);
    }

    public static GoogleSignInAccount J3(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        GoogleSignInAccount googleSignInAccountI3 = I3(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has(NotificationCompat.CATEGORY_EMAIL) ? jSONObject.optString(NotificationCompat.CATEGORY_EMAIL) : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j10), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountI3.f6077l = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountI3;
    }

    public String A3() {
        return this.f6074i;
    }

    public String B3() {
        return this.f6082q;
    }

    public String C3() {
        return this.f6081p;
    }

    public String D3() {
        return this.f6072g;
    }

    public String E3() {
        return this.f6073h;
    }

    public Uri F3() {
        return this.f6076k;
    }

    @NonNull
    public Set<Scope> G3() {
        HashSet hashSet = new HashSet(this.f6080o);
        hashSet.addAll(this.f6083r);
        return hashSet;
    }

    public String H3() {
        return this.f6077l;
    }

    public Account K2() {
        String str = this.f6074i;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    @NonNull
    public final String K3() {
        return this.f6079n;
    }

    @NonNull
    public final String L3() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (D3() != null) {
                jSONObject.put("id", D3());
            }
            if (E3() != null) {
                jSONObject.put("tokenId", E3());
            }
            if (A3() != null) {
                jSONObject.put(NotificationCompat.CATEGORY_EMAIL, A3());
            }
            if (m() != null) {
                jSONObject.put("displayName", m());
            }
            if (C3() != null) {
                jSONObject.put("givenName", C3());
            }
            if (B3() != null) {
                jSONObject.put("familyName", B3());
            }
            Uri uriF3 = F3();
            if (uriF3 != null) {
                jSONObject.put("photoUrl", uriF3.toString());
            }
            if (H3() != null) {
                jSONObject.put("serverAuthCode", H3());
            }
            jSONObject.put("expirationTime", this.f6078m);
            jSONObject.put("obfuscatedIdentifier", this.f6079n);
            JSONArray jSONArray = new JSONArray();
            List list = this.f6080o;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: d9.d
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).A3().compareTo(((Scope) obj2).A3());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.A3());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f6079n.equals(this.f6079n) && googleSignInAccount.G3().equals(G3());
    }

    public int hashCode() {
        return ((this.f6079n.hashCode() + 527) * 31) + G3().hashCode();
    }

    public String m() {
        return this.f6075j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.n(parcel, 1, this.f6071f);
        c.v(parcel, 2, D3(), false);
        c.v(parcel, 3, E3(), false);
        c.v(parcel, 4, A3(), false);
        c.v(parcel, 5, m(), false);
        c.t(parcel, 6, F3(), i10, false);
        c.v(parcel, 7, H3(), false);
        c.r(parcel, 8, this.f6078m);
        c.v(parcel, 9, this.f6079n, false);
        c.z(parcel, 10, this.f6080o, false);
        c.v(parcel, 11, C3(), false);
        c.v(parcel, 12, B3(), false);
        c.b(parcel, iA);
    }
}
