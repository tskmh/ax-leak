package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.Title;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5635a;
    public final JSONObject b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f5643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f5644k;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5645a;
        public final int b;

        public a(JSONObject jSONObject) {
            this.f5645a = jSONObject.getInt("commitmentPaymentsCount");
            this.b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5646a;
        public final long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f5649e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f5650f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final List f5651g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Long f5652h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final a f5653i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final C0118e f5654j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final C0117b f5655k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f5656l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final c f5657m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final d f5658n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final i f5659o;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Integer f5660a;
            public final C0116a b;

            /* JADX INFO: renamed from: com.android.billingclient.api.e$b$a$a, reason: collision with other inner class name */
            public static final class C0116a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f5661a;
                public final long b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f5662c;

                public C0116a(JSONObject jSONObject) {
                    this.f5661a = jSONObject.optString("formattedDiscountAmount");
                    this.b = jSONObject.optLong("discountAmountMicros");
                    this.f5662c = jSONObject.optString("discountAmountCurrencyCode");
                }
            }

            public a(JSONObject jSONObject) {
                this.f5660a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.b = jSONObjectOptJSONObject != null ? new C0116a(jSONObjectOptJSONObject) : null;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.e$b$b, reason: collision with other inner class name */
        public static final class C0117b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f5663a;
            public final int b;

            public C0117b(JSONObject jSONObject) {
                this.f5663a = jSONObject.getInt("maximumQuantity");
                this.b = jSONObject.getInt("remainingQuantity");
            }
        }

        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f5664a;
            public final long b;

            public c(JSONObject jSONObject) {
                this.f5664a = jSONObject.getLong("preorderReleaseTimeMillis");
                this.b = jSONObject.getLong("preorderPresaleEndTimeMillis");
            }
        }

        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f5665a;
            public final String b;

            public d(JSONObject jSONObject) {
                this.f5665a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.b = true == strOptString.isEmpty() ? null : strOptString;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.e$b$e, reason: collision with other inner class name */
        public static final class C0118e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Long f5666a;
            public final Long b;

            public C0118e(JSONObject jSONObject) {
                this.f5666a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }
        }

        public b(JSONObject jSONObject) {
            this.f5646a = jSONObject.optString("formattedPrice");
            this.b = jSONObject.optLong("priceAmountMicros");
            this.f5647c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            this.f5648d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.f5649e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f5650f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f5651g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    this.f5651g.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f5652h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f5653i = jSONObjectOptJSONObject == null ? null : new a(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f5654j = jSONObjectOptJSONObject2 == null ? null : new C0118e(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f5655k = jSONObjectOptJSONObject3 == null ? null : new C0117b(jSONObjectOptJSONObject3);
            this.f5656l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            this.f5657m = jSONObjectOptJSONObject4 == null ? null : new c(jSONObjectOptJSONObject4);
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f5658n = jSONObjectOptJSONObject5 == null ? null : new d(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f5659o = jSONObjectOptJSONObject6 != null ? new i(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new d(jSONArrayOptJSONArray2);
        }

        @NonNull
        public String a() {
            return this.f5646a;
        }

        public String b() {
            return this.f5648d;
        }

        public long c() {
            return this.b;
        }

        @NonNull
        public String d() {
            return this.f5647c;
        }

        public final i e() {
            return this.f5659o;
        }

        public final String f() {
            return this.f5656l;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5667a;
        public final long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5669d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f5670e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f5671f;

        public c(JSONObject jSONObject) {
            this.f5669d = jSONObject.optString("billingPeriod");
            this.f5668c = jSONObject.optString("priceCurrencyCode");
            this.f5667a = jSONObject.optString("formattedPrice");
            this.b = jSONObject.optLong("priceAmountMicros");
            this.f5671f = jSONObject.optInt("recurrenceMode");
            this.f5670e = jSONObject.optInt("billingCycleCount");
        }

        @NonNull
        public String a() {
            return this.f5667a;
        }

        public long b() {
            return this.b;
        }

        @NonNull
        public String c() {
            return this.f5668c;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f5672a;

        public d(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new c(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f5672a = arrayList;
        }

        @NonNull
        public List<c> a() {
            return this.f5672a;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.e$e, reason: collision with other inner class name */
    public static final class C0119e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5673a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5674c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final d f5675d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f5676e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final a f5677f;

        public C0119e(JSONObject jSONObject) throws JSONException {
            this.f5673a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.b = true == strOptString.isEmpty() ? null : strOptString;
            this.f5674c = jSONObject.getString("offerIdToken");
            this.f5675d = new d(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f5677f = jSONObjectOptJSONObject != null ? new a(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString("productId");
                jSONObjectOptJSONObject2.optString(Title.type);
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new c(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f5676e = arrayList;
        }

        public String a() {
            return this.b;
        }

        @NonNull
        public String b() {
            return this.f5674c;
        }

        @NonNull
        public d c() {
            return this.f5675d;
        }
    }

    public e(String str) {
        this.f5635a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f5636c = strOptString;
        String strOptString2 = jSONObject.optString(Payload.TYPE);
        this.f5637d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f5638e = jSONObject.optString(Title.type);
        this.f5639f = jSONObject.optString("name");
        this.f5640g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f5641h = jSONObject.optString("skuDetailsToken");
        this.f5642i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(new C0119e(jSONArrayOptJSONArray.getJSONObject(i10)));
            }
            this.f5643j = arrayList;
        } else {
            this.f5643j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                arrayList2.add(new b(jSONArrayOptJSONArray2.getJSONObject(i11)));
            }
            this.f5644k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f5644k = null;
        } else {
            arrayList2.add(new b(jSONObjectOptJSONObject));
            this.f5644k = arrayList2;
        }
    }

    @NonNull
    public String a() {
        return this.f5640g;
    }

    public b b() {
        List list = this.f5644k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (b) list.get(0);
    }

    public List<b> c() {
        return this.f5644k;
    }

    @NonNull
    public String d() {
        return this.f5636c;
    }

    @NonNull
    public String e() {
        return this.f5637d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return TextUtils.equals(this.f5635a, ((e) obj).f5635a);
        }
        return false;
    }

    public List<C0119e> f() {
        return this.f5643j;
    }

    @NonNull
    public final String g() {
        return this.b.optString("packageName");
    }

    public final String h() {
        return this.f5641h;
    }

    public int hashCode() {
        return this.f5635a.hashCode();
    }

    public final String i(String str) {
        List<b> list;
        if (!TextUtils.isEmpty(str) && (list = this.f5644k) != null && !list.isEmpty()) {
            for (b bVar : list) {
                if (!TextUtils.isEmpty(bVar.f()) && Objects.equals(bVar.b(), str)) {
                    return bVar.f();
                }
            }
        }
        return this.f5642i;
    }

    @NonNull
    public String toString() {
        List list = this.f5643j;
        return "ProductDetails{jsonString='" + this.f5635a + "', parsedJson=" + this.b.toString() + ", productId='" + this.f5636c + "', productType='" + this.f5637d + "', title='" + this.f5638e + "', productDetailsToken='" + this.f5641h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }
}
