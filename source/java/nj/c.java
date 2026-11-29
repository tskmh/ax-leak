package nj;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25697a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<String> f25699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25700e;

    public c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f25697a = jSONObject.getString("providerProductId");
            this.b = jSONObject.getString("providerProductType");
            this.f25698c = jSONObject.getString("chargeRequestId");
            this.f25699d = e(jSONObject.optString("offerId", null));
            this.f25700e = !this.f25697a.isEmpty() && (this.b.equalsIgnoreCase("subs") || this.b.equalsIgnoreCase("inapp")) && !this.f25698c.isEmpty();
        } catch (Exception unused) {
            this.f25700e = false;
            this.f25699d = Collections.EMPTY_LIST;
        }
    }

    public String a() {
        return this.f25698c;
    }

    public boolean b() {
        return this.f25700e;
    }

    public boolean c() {
        return this.b.equals("subs");
    }

    public List<String> d() {
        return this.f25699d;
    }

    public final List<String> e(String str) {
        if (str == null || str.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        String[] strArrSplit = str.split(",");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            String strTrim = str2.trim();
            if (!strTrim.isEmpty()) {
                arrayList.add(strTrim);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public String f() {
        return this.f25697a;
    }

    public String g() {
        return this.b;
    }

    @NonNull
    public String toString() {
        return "{ providerProductId: " + this.f25697a + ", providerProductType: " + this.b + ", chargeRequestId: " + this.f25698c + ", offerIds: " + this.f25699d + " }";
    }
}
