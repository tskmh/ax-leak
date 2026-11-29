package w7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35675a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35678e;

    public p(String str) {
        this.f35675a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString(Payload.TYPE);
        this.f35676c = strOptString;
        this.f35677d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f35678e = jSONObject.optString("serializedDocid");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return TextUtils.equals(this.f35675a, ((p) obj).f35675a);
        }
        return false;
    }

    public int hashCode() {
        return this.f35675a.hashCode();
    }

    @NonNull
    public String toString() {
        return "UnfetchedProduct{productId='" + this.b + "', productType='" + this.f35676c + "', statusCode=" + this.f35677d + "}";
    }
}
