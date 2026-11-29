package com.roblox.client.appsflyer;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import bh.b1;
import bh.u0;
import bi.h;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.sdk_base.referrer.Payload;
import com.appsflyer.share.AFInAppEventParameterName;
import com.appsflyer.share.AFInAppEventType;
import com.appsflyer.share.AppsFlyerConsent;
import com.appsflyer.share.AppsFlyerConversionListener;
import com.appsflyer.share.SessionReadyListener;
import com.appsflyer.share.deeplink.DeepLinkListener;
import com.appsflyer.share.deeplink.DeepLinkResult;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.messagebus.MessageBusHelper;
import dj.g;
import eh.a0;
import eh.z;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;
import mi.k;
import mv.f;
import mv.f0;
import mv.h0;
import mv.i0;
import ob.ze;
import ok.b0;
import ok.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a extends dj.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f8851r = Pattern.compile("[A-Za-z0-9_-]+");
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8852c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8853d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8854e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8855f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8856g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8857h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8858i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8859j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f8860k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f8861l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8862m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f8863n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f8864o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile String f8865p = "Unresolved";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8866q = false;

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.a$a, reason: collision with other inner class name */
    public class C0141a implements AppsFlyerConversionListener {
        public C0141a() {
        }

        @Override // com.appsflyer.share.AppsFlyerConversionListener
        public void onConversionDataFail(String str) {
        }

        @Override // com.appsflyer.share.AppsFlyerConversionListener
        public void onConversionDataSuccess(Map<String, Object> map) {
            a.this.U(map);
        }
    }

    public class b implements DeepLinkListener {
        public b() {
        }

        @Override // com.appsflyer.share.deeplink.DeepLinkListener
        public void onDeepLinking(DeepLinkResult deepLinkResult) {
            a.this.W(deepLinkResult);
        }
    }

    public class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f8869a;

        public c(Context context) {
            this.f8869a = context;
        }

        @Override // mv.f
        public void onFailure(@NonNull mv.e eVar, @NonNull IOException iOException) {
            a.this.n0(this.f8869a, null);
        }

        @Override // mv.f
        public void onResponse(@NonNull mv.e eVar, @NonNull h0 h0Var) {
            a.this.n0(this.f8869a, a.x0(h0Var));
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f8870a;
        public final boolean b;

        public d(boolean z10, boolean z11) {
            this.f8870a = z10;
            this.b = z11;
        }

        public boolean a() {
            return this.f8870a && !this.b;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8871a = new a();
    }

    public a() {
        q.h("AppsFlyerManager", "[AppsFlyerManager]: Constructor called.");
    }

    public static Boolean C(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("consented")) {
            return null;
        }
        return Boolean.valueOf(jSONObject.optBoolean("consented"));
    }

    public static String F(Boolean bool) {
        if (bool == null) {
            return "Unresolved";
        }
        return bool.booleanValue() ? "Flagged" : "NotFlagged";
    }

    public static f0 G() {
        return new f0.a().t(b1.e()).e().b();
    }

    public static void J0(Context context, String str, long j10) {
        SharedPreferences.Editor editorEdit = R(context).edit();
        editorEdit.putLong(str, j10);
        editorEdit.apply();
    }

    public static String L0(Map<String, Object> map) {
        String strQ0 = Q0(map, "af_ad");
        return Y0(map) ? N(strQ0, Q0(map, "adgroup")) : strQ0;
    }

    public static String M0(Map<String, Object> map) {
        return N(Q0(map, "af_adset"), Q0(map, "adset"));
    }

    public static String N(String... strArr) {
        for (String str : strArr) {
            if (str != null && !str.isEmpty()) {
                return str;
            }
        }
        return null;
    }

    public static String N0(String str, String str2, String str3, String str4) {
        return N(str, str2, str3, str4);
    }

    public static String O0(Map<String, Object> map) {
        return N0(W0(map, "af_ad"), W0(map, "af_adset"), W0(map, "adgroup"), W0(map, "adset"));
    }

    public static a P() {
        return e.f8871a;
    }

    public static String P0(Map<String, Object> map) {
        return N(Q0(map, "af_c_id"), Q0(map, Payload.CAMPAIGN_ID));
    }

    public static long Q(Context context, String str, long j10) {
        return R(context).getLong(str, j10);
    }

    public static String Q0(Map<String, Object> map, String str) {
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        return b0.b(obj);
    }

    public static SharedPreferences R(Context context) {
        return context.getSharedPreferences("APPS_FLYER_SHARED_PREFS", 0);
    }

    public static String S(long j10) {
        return "signupReportedTimeInSeconds_" + j10;
    }

    public static String W0(Map<String, Object> map, String str) {
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static String X0(Object obj) {
        if (obj == null) {
            return BuildConfig.FLAVOR;
        }
        String string = obj.toString();
        try {
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", locale);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", locale);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat2.format(simpleDateFormat.parse(string));
        } catch (Exception unused) {
            return string;
        }
    }

    public static boolean Y(long j10, long j11, long j12) {
        return j10 != 0 && j11 - j10 <= j12;
    }

    public static boolean Y0(Map<String, Object> map) {
        return (map.containsKey("af_ad") || map.containsKey("af_adset")) ? false : true;
    }

    public static String i0(String str, String str2) {
        if (str == null || str2 == null || !str.contains("://navigation/crossdevice") || !f8851r.matcher(str2).matches() || str.indexOf(35) >= 0) {
            return str;
        }
        int iIndexOf = str.indexOf(63);
        String str3 = BuildConfig.FLAVOR;
        String strSubstring = iIndexOf < 0 ? BuildConfig.FLAVOR : str.substring(iIndexOf + 1);
        if (strSubstring.startsWith("code=") || strSubstring.contains("&code=")) {
            return str;
        }
        if (iIndexOf < 0) {
            str3 = "?";
        } else if (!strSubstring.isEmpty() && !strSubstring.endsWith("&")) {
            str3 = "&";
        }
        return str + str3 + "code=" + str2;
    }

    public static String k0() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date());
    }

    public static boolean o(boolean z10, Boolean bool) {
        return z10 || !Boolean.FALSE.equals(bool);
    }

    public static JSONObject p0(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static d q0(String str, boolean z10) {
        boolean zBooleanValue;
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Object objOpt = jSONObject.opt("isAdConsentRequired");
                if (!(objOpt instanceof Boolean)) {
                    return null;
                }
                if (z10 && jSONObject.has("isAttributionBlocked")) {
                    Object obj = jSONObject.get("isAttributionBlocked");
                    if (!(obj instanceof Boolean)) {
                        return null;
                    }
                    zBooleanValue = ((Boolean) obj).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return new d(((Boolean) objOpt).booleanValue(), zBooleanValue);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public static String v0(String str, String str2) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(63)) < 0) {
            return null;
        }
        int iIndexOf2 = str.indexOf(35, iIndexOf);
        int i10 = iIndexOf + 1;
        if (iIndexOf2 < 0) {
            iIndexOf2 = str.length();
        }
        for (String str3 : str.substring(i10, iIndexOf2).split("&")) {
            int iIndexOf3 = str3.indexOf(61);
            if (iIndexOf3 > 0 && str3.substring(0, iIndexOf3).equals(str2)) {
                try {
                    return URLDecoder.decode(str3.substring(iIndexOf3 + 1), "UTF-8");
                } catch (UnsupportedEncodingException | IllegalArgumentException unused) {
                    return null;
                }
            }
        }
        return null;
    }

    public static d x0(h0 h0Var) {
        try {
            i0 body = h0Var.getBody();
            try {
                if (!h0Var.getIsSuccessful() || body == null) {
                    if (body != null) {
                        body.close();
                    }
                    return null;
                }
                d dVarQ0 = q0(body.h(), h.a().J1());
                body.close();
                return dVarQ0;
            } catch (Throwable th2) {
                if (body != null) {
                    try {
                        body.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException unused) {
            return null;
        }
        return null;
    }

    public final void A(Context context) {
        synchronized (this.f8853d) {
            R(context).edit().remove("delayedStartConsentTs").remove("delayedStartConsentApplySharingFilter").remove("delayedStartConsentDma").apply();
        }
    }

    public final void A0(Context context) {
        boolean Z = Z();
        q.h("AppsFlyerManager", "Login retention: enabled=" + Z);
        if (Z) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long jConvert = timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
            long j10 = nk.c.c().j();
            long jQ = Q(context, S(j10), 0L);
            if (jQ > 0) {
                long jConvert2 = TimeUnit.DAYS.convert(jConvert - jQ, timeUnit);
                if (jConvert2 < 1 || jConvert2 > 3) {
                    return;
                }
                Locale locale = Locale.ENGLISH;
                String str = String.format(locale, "af_retention_d%d", Long.valueOf(jConvert2));
                String str2 = String.format(locale, "Android-AppsFlyer-AppRetention-D%d", Long.valueOf(jConvert2));
                String str3 = String.format(locale, "appRetentionReportedD%d", Long.valueOf(jConvert2));
                String str4 = str3 + "_" + j10;
                if (O(context, str4, false)) {
                    return;
                }
                I0(context, str4, true);
                if (!h.a().a6()) {
                    AppsFlyerLib.getInstance().logEvent(this.b, str, null);
                }
                E0(str3, null);
                D0(str2);
            }
        }
    }

    public final long B() {
        return ((long) h.a().D4()) * 1000;
    }

    public final void B0(String str) {
        if (h.a().P0()) {
            synchronized (this.f8853d) {
                try {
                    if (this.f8866q) {
                        return;
                    }
                    this.f8866q = true;
                    C0(String.format(Locale.ROOT, str, this.f8865p));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void C0(String str) {
        fn.c.b(new fn.c.a(str, ze.a(new Object[]{TelemetryBackend.COUNTER})).j(2026, 7, 30).d());
    }

    public final void D(String str) {
        AppsFlyerLib.getInstance().start();
        if (str != null) {
            C0(str);
            B0(this.f8864o ? "Android-AppsFlyer-StartOutcome-Filtered-%s" : "Android-AppsFlyer-StartOutcome-Unfiltered-%s");
        }
        r0();
    }

    public final void D0(String str) {
        g.b().q(str);
    }

    public final void E(Context context) {
        I0(context, "enableTracking", true);
        V(true);
    }

    public final void E0(String str, List<NameValuePair> list) {
        u0.i(str, "appsFlyer", list);
    }

    public final d F0() {
        try {
            h0 h0VarJ = k.a().b().a(G()).j();
            try {
                d dVarX0 = x0(h0VarJ);
                if (h0VarJ != null) {
                    h0VarJ.close();
                }
                return dVarX0;
            } catch (Throwable th2) {
                if (h0VarJ != null) {
                    try {
                        h0VarJ.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public final void G0(Context context) {
        d dVarW0;
        d dVarW1;
        if (!h.a().J1()) {
            synchronized (this.f8853d) {
                try {
                    dVarW0 = w0(context);
                    if (dVarW0 != null && dVarW0.a()) {
                        f0(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (dVarW0 == null) {
                J(context);
                return;
            } else {
                C0("Android-AppsFlyer-Eligibility-CacheHit");
                s(context, dVarW0.f8870a, true);
                return;
            }
        }
        synchronized (this.f8853d) {
            try {
                dVarW1 = w0(context);
                if (dVarW1 != null) {
                    if (dVarW1.a()) {
                        f0(context);
                    }
                    this.f8854e = false;
                    if (dVarW1.b) {
                        this.f8855f = true;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (dVarW1 == null) {
            J(context);
        } else {
            C0("Android-AppsFlyer-Eligibility-CacheHit");
            r(context, dVarW1);
        }
    }

    public final long H() {
        return ((long) h.a().Q5()) * 1000;
    }

    public final void H0() {
        JSONObject jSONObjectJ;
        if (this.f12520a == null) {
            return;
        }
        synchronized (this.f8853d) {
            try {
                if (this.f8857h) {
                    return;
                }
                this.f8857h = true;
                String dataString = this.f12520a.getDataString();
                String strN = N(v0(dataString, "deep_link_value"), v0(dataString, "af_dp"));
                if (strN == null) {
                    return;
                }
                if (h.a().t2() && h.a().W5()) {
                    strN = i0(strN, v0(dataString, "code"));
                }
                if (h.a().h1()) {
                    jSONObjectJ = ym.g.G().j(strN, "android_appsflyer_udl", false);
                } else {
                    ym.g.G().h(strN, "android_appsflyer_udl", false);
                    jSONObjectJ = null;
                }
                if (h.a().W5()) {
                    strN = i0(strN, v0(dataString, "code"));
                    if (jSONObjectJ != null) {
                        ym.g.G().L(jSONObjectJ, strN);
                    }
                }
                ym.g.G().n(strN, null, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void I() {
        if (!h.a().B5() || nk.c.c().n()) {
            return;
        }
        AppsFlyerLib.getInstance().setDisableAdvertisingIdentifiers(false);
    }

    public final void I0(Context context, String str, boolean z10) {
        SharedPreferences.Editor editorEdit = R(context).edit();
        editorEdit.putBoolean(str, z10);
        editorEdit.apply();
    }

    public final void J(Context context) {
        k.a().b().a(G()).b0(new c(context));
    }

    public void K(Context context) {
        V0(context, null);
    }

    public final void K0(Context context, long j10) {
        Context applicationContext = context.getApplicationContext();
        long jCurrentTimeMillis = j10 - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            K(applicationContext);
        } else {
            ConsentBackstopWorker.INSTANCE.b(applicationContext, jCurrentTimeMillis);
        }
    }

    public void L() {
        if (this.b == null) {
            return;
        }
        synchronized (this.f8853d) {
            try {
                if (this.f8852c) {
                    return;
                }
                long j10 = R(this.b).getLong("delayedStartBackstopDeadline", 0L);
                if (j10 == 0 || System.currentTimeMillis() < j10) {
                    return;
                }
                M(this.b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void M(Context context) {
        synchronized (this.f8853d) {
            try {
                if (this.f8852c) {
                    return;
                }
                boolean z10 = R(context).getBoolean("delayedStartBackstopEligibilityResolved", true);
                if (z10) {
                    C0("Android-AppsFlyer-Eligibility-Recheck-Skipped");
                    K(context);
                    return;
                }
                C0("Android-AppsFlyer-Eligibility-Recheck-Attempted");
                d dVarF0 = F0();
                if (dVarF0 != null) {
                    synchronized (this.f8853d) {
                        try {
                            boolean z11 = this.f8854e;
                            this.f8854e = false;
                            if (dVarF0.b) {
                                this.f8855f = true;
                                w(context, dVarF0);
                            } else if (z11) {
                                j0(context, dVarF0.f8870a);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                if (dVarF0 == null || !dVarF0.b) {
                    m0(context, dVarF0 == null ? null : Boolean.valueOf(dVarF0.f8870a));
                } else {
                    C0("Android-AppsFlyer-Eligibility-Recheck-Blocked");
                    p(context);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final boolean O(Context context, String str, boolean z10) {
        return R(context).getBoolean(str, z10);
    }

    public void R0(Context context, boolean z10) {
        I0(context, "disableDeeplinkTracking", !z10);
        z.C(context);
        synchronized (this.f8853d) {
            try {
                if (this.f8852c) {
                    if (z10 && AppsFlyerLib.getInstance().isStopped()) {
                        s0(context, null, false);
                    } else if (!z10 && !AppsFlyerLib.getInstance().isStopped()) {
                        AppsFlyerLib.getInstance().stop(true, context);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean S0() {
        synchronized (this.f8853d) {
            try {
                if (!this.f8856g) {
                    return false;
                }
                if (!h.a().w0()) {
                    return false;
                }
                C0("Android-AppsFlyer-DeferredRoute-Skip-ConsentHeld");
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void T(Map<String, String> map) {
        JSONObject jSONObjectJ;
        String strI0 = map.get("af_dp");
        if (strI0 != null) {
            if (h.a().t2() && h.a().W5()) {
                strI0 = i0(strI0, map.get("code"));
            }
            if (h.a().h1()) {
                jSONObjectJ = ym.g.G().j(strI0, "android_appsflyer_re_engagement", false);
            } else {
                ym.g.G().h(strI0, "android_appsflyer_re_engagement", false);
                jSONObjectJ = null;
            }
            String str = map.get("link");
            String strN0 = N0(map.get("af_ad"), map.get("af_adset"), map.get("adgroup"), map.get("adset"));
            if (h.a().W5()) {
                strI0 = i0(strI0, map.get("code"));
                if (jSONObjectJ != null) {
                    ym.g.G().L(jSONObjectJ, strI0);
                }
            }
            if (str != null) {
                ym.g.G().n(strI0, str, strN0);
            } else {
                q.e("AppsFlyerManager", "Received null attribution URL. This should never happen.");
                ym.g.G().n(strI0, null, strN0);
            }
        }
    }

    public final void T0(Context context, String str) {
        synchronized (this.f8853d) {
            if (!this.f8852c && !b0()) {
                boolean zC0 = c0(context);
                this.f8852c = true;
                s0(context, str, zC0);
            }
        }
    }

    public void U(Map<String, Object> map) {
        String strO0;
        JSONObject jSONObjectJ;
        q.h("AppsFlyerManager", "media-source: " + ((String) map.get("media_source")));
        boolean zEquals = Boolean.TRUE.equals(map.get("is_first_launch"));
        if (zEquals) {
            t0(map);
        }
        if (zEquals && map.containsKey("af_dp")) {
            if (!S0() && y("Android-AppsFlyer-DeferredRoute-Skip-Gcd")) {
                boolean zW5 = h.a().W5();
                HashMap map2 = new HashMap();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    map2.put(entry.getKey(), (value == null && zW5 && "code".equals(entry.getKey())) ? null : String.valueOf(value));
                }
                String str = map2.get("af_dp");
                if (str != null) {
                    if (h.a().h1()) {
                        ym.g.G().j(str, "android_appsflyer_gcd", false);
                    } else {
                        ym.g.G().h(str, "android_appsflyer_gcd", true);
                    }
                }
                T(map2);
                return;
            }
            return;
        }
        if (!zEquals || !(map.get("deep_link_value") instanceof String) || ((String) map.get("deep_link_value")).isEmpty()) {
            if (!zEquals || !h.a().S() || (strO0 = O0(map)) == null || S0()) {
                return;
            }
            u0(strO0);
            return;
        }
        String strI0 = (String) map.get("deep_link_value");
        if (!S0() && y("Android-AppsFlyer-DeferredRoute-Skip-Gcd")) {
            if (h.a().t2() && h.a().W5()) {
                Object obj = map.get("code");
                strI0 = i0(strI0, obj instanceof String ? (String) obj : null);
            }
            if (h.a().h1()) {
                jSONObjectJ = ym.g.G().j(strI0, "android_appsflyer_gcd", false);
            } else {
                ym.g.G().h(strI0, "android_appsflyer_gcd", true);
                jSONObjectJ = null;
            }
            String strO1 = O0(map);
            if (h.a().W5()) {
                Object obj2 = map.get("code");
                strI0 = i0(strI0, obj2 instanceof String ? (String) obj2 : null);
                if (jSONObjectJ != null) {
                    ym.g.G().L(jSONObjectJ, strI0);
                }
            }
            ym.g.G().n(strI0, null, strO1);
        }
    }

    public final void U0(Context context) {
        if (!c0(context)) {
            T0(context, "Android-AppsFlyer-Start-AtInit");
        } else {
            B0("Android-AppsFlyer-StartOutcome-Skip-OptedOut-%s");
            r0();
        }
    }

    public final void V(boolean z10) {
        if (z10) {
            AppsFlyerLib.getInstance().anonymizeUser(false);
        }
    }

    public final void V0(Context context, Boolean bool) {
        boolean zO;
        synchronized (this.f8853d) {
            try {
                if (!this.f8852c && !b0() && !X(context)) {
                    if (bool != null) {
                        boolean z10 = R(context).getBoolean("delayedStartBackstopEligibilityResolved", true);
                        if (!z10) {
                            x(context, bool.booleanValue());
                        }
                        zO = o(z10, bool);
                    } else {
                        zO = true;
                    }
                    if (zO) {
                        AppsFlyerLib.getInstance().setSharingFilterForPartners("all");
                        if (h.a().P0()) {
                            this.f8864o = true;
                        }
                        v(context, true, null);
                    }
                    if (zO) {
                        z.y(context);
                    } else {
                        j0(context, false);
                    }
                    boolean zC0 = c0(context);
                    this.f8852c = true;
                    s0(context, zO ? "Android-AppsFlyer-Start-Backstop" : "Android-AppsFlyer-Start-BackstopGeoResolved", zC0);
                    z(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void W(DeepLinkResult deepLinkResult) {
        String deepLinkValue;
        JSONObject jSONObjectJ;
        if (deepLinkResult.getStatus() != DeepLinkResult.Status.FOUND || deepLinkResult.getDeepLink() == null || (deepLinkValue = deepLinkResult.getDeepLink().getDeepLinkValue()) == null || deepLinkValue.isEmpty()) {
            return;
        }
        Boolean boolIsDeferred = deepLinkResult.getDeepLink().isDeferred();
        if (!Boolean.TRUE.equals(boolIsDeferred) || (!S0() && y("Android-AppsFlyer-DeferredRoute-Skip-Udl"))) {
            if (h.a().t2() && h.a().W5()) {
                deepLinkValue = i0(deepLinkValue, deepLinkResult.getDeepLink().getStringValue("code"));
            }
            if (h.a().h1()) {
                jSONObjectJ = ym.g.G().j(deepLinkValue, "android_appsflyer_udl", false);
            } else {
                if (boolIsDeferred != null) {
                    ym.g.G().h(deepLinkValue, "android_appsflyer_udl", boolIsDeferred.booleanValue());
                } else {
                    ym.g.G().g(deepLinkValue, "android_appsflyer_udl");
                }
                jSONObjectJ = null;
            }
            String strN0 = N0(deepLinkResult.getDeepLink().getStringValue("af_ad"), deepLinkResult.getDeepLink().getStringValue("af_adset"), deepLinkResult.getDeepLink().getStringValue("adgroup"), deepLinkResult.getDeepLink().getStringValue("adset"));
            if (h.a().W5()) {
                deepLinkValue = i0(deepLinkValue, deepLinkResult.getDeepLink().getStringValue("code"));
                if (jSONObjectJ != null) {
                    ym.g.G().L(jSONObjectJ, deepLinkValue);
                }
            }
            ym.g.G().n(deepLinkValue, null, strN0);
        }
    }

    public final boolean X(Context context) {
        d dVarW0 = w0(context);
        return dVarW0 != null && dVarW0.b;
    }

    public final boolean Z() {
        return (nk.c.c().n() || wh.b.a()) ? false : true;
    }

    @Override // dj.d
    public void a(Context context) {
        boolean zA = wh.b.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("init: initEnabled=");
        sb2.append(!zA);
        q.h("AppsFlyerManager", sb2.toString());
        if (zA) {
            return;
        }
        AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
        appsFlyerLib.setMinTimeBetweenSessions(90);
        appsFlyerLib.setOneLinkCustomDomain("roblox.onelink.me", "ro.blox.com", "go.roblox.com");
        V(O(context, "enableTracking", true));
        C0141a c0141a = new C0141a();
        appsFlyerLib.setCollectAndroidID(false);
        if (h.a().B5()) {
            appsFlyerLib.setDisableAdvertisingIdentifiers(true);
        }
        appsFlyerLib.init("Quwp4RGsFwE6rVnyTFm6jQ", c0141a, context);
        appsFlyerLib.registerSessionReadyListener(new SessionReadyListener() { // from class: hh.a
            @Override // com.appsflyer.share.SessionReadyListener
            public final void onSessionReady() {
                this.f18287a.o0();
            }
        });
        appsFlyerLib.subscribeForDeepLink(new b());
        boolean zJ1 = h.a().J1();
        synchronized (this.f8853d) {
            if (zJ1) {
                try {
                    this.f8854e = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.b = context;
        }
        z.G(new BooleanSupplier() { // from class: hh.b
            @Override // java.util.function.BooleanSupplier
            public final boolean getAsBoolean() {
                return this.f18288a.d0();
            }
        });
        ym.g.G().x(new ym.g.h() { // from class: hh.c
            @Override // ym.g.h
            public final void a(JSONObject jSONObject) {
                this.f18289a.l0(jSONObject);
            }
        });
        G0(context);
        if (h.a().n4()) {
            ym.g.G().y(new ym.g.i() { // from class: hh.d
                @Override // ym.g.i
                public final void a(boolean z10) {
                    this.f18290a.e0(z10);
                }
            });
        }
        ym.g.G().F(appsFlyerLib.getAppsFlyerUID(context));
    }

    public final boolean a0() {
        boolean zB0;
        synchronized (this.f8853d) {
            zB0 = b0();
        }
        return zB0;
    }

    @Override // dj.d
    public void b() {
        if (h.a().B5()) {
            AppsFlyerLib.getInstance().setDisableAdvertisingIdentifiers(true);
        }
        Context context = this.b;
        if (context == null) {
            return;
        }
        synchronized (this.f8853d) {
            try {
                if (z.r()) {
                    A(context);
                }
                z.B(context);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b0() {
        return this.f8854e || this.f8855f;
    }

    @Override // dj.d
    public void c(Context context) {
        boolean Z = Z();
        q.h("AppsFlyerManager", "first play: enabled=" + Z);
        if (Z) {
            String str = "firstPlayReported_" + nk.c.c().j();
            if (O(context, str, false)) {
                return;
            }
            I0(context, str, true);
            if (!h.a().R3()) {
                AppsFlyerLib.getInstance().logEvent(this.b, AFInAppEventType.LEVEL_ACHIEVED, null);
            }
            E0("firstPlayReported", null);
            D0("Android-AppsFlyer-FirstPlay");
        }
    }

    public final boolean c0(Context context) {
        return h.a().K4() && O(context, "disableDeeplinkTracking", false);
    }

    @Override // dj.d
    public void d(Context context) {
        boolean Z = Z();
        q.h("AppsFlyerManager", "login: enabled=" + Z);
        if (!Z) {
            n(context);
            return;
        }
        I();
        E0("loginReported", null);
        D0("Android-AppsFlyer-Login");
        A0(context);
        E(context);
    }

    public final /* synthetic */ boolean d0() {
        return c0(this.b);
    }

    @Override // dj.d
    public void e(Context context, long j10) {
        boolean Z = Z();
        q.h("AppsFlyerManager", "playtime: enabled=" + Z);
        if (Z) {
            String str = "experiencePlaytimeReported_" + nk.c.c().j();
            if (O(context, str, false) || j10 < TimeUnit.MILLISECONDS.convert(15L, TimeUnit.MINUTES)) {
                return;
            }
            if (!h.a().N5()) {
                AppsFlyerLib.getInstance().logEvent(this.b, String.format(Locale.ENGLISH, "af_experience_playtime_%dmin", 15), null);
            }
            E0("experiencePlaytimeReported", null);
            D0("Android-AppsFlyer-ExperiencePlaytime");
            I0(context, str, true);
        }
    }

    public final /* synthetic */ void e0(boolean z10) {
        R0(this.b, z10);
    }

    @Override // dj.d
    public void f(@NonNull String str, String str2, String str3, long j10, boolean z10) {
        boolean Z = Z();
        q.h("AppsFlyerManager", "Purchase. enabled=" + Z + ". Price: " + str2 + ".");
        if (Z) {
            z0(str, str2, str3);
        }
    }

    public final void f0(Context context) {
        SharedPreferences sharedPreferencesR = R(context);
        if (sharedPreferencesR.getLong("delayedStartBackstopDeadline", 0L) != 0) {
            sharedPreferencesR.edit().putBoolean("delayedStartBackstopEligibilityResolved", true).apply();
        }
    }

    @Override // dj.d
    public void g(Context context) {
        boolean Z = Z();
        q.h("AppsFlyerManager", "signup: enabled=" + Z);
        if (!Z) {
            n(context);
            return;
        }
        I();
        E0("signUpReported", null);
        D0("Android-AppsFlyer-Registration");
        J0(context, S(nk.c.c().j()), TimeUnit.SECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS));
        E(context);
    }

    public final boolean g0(Context context) {
        SharedPreferences sharedPreferencesR = R(context);
        if (!Y(sharedPreferencesR.getLong("delayedStartConsentTs", 0L), System.currentTimeMillis(), H())) {
            return false;
        }
        boolean z10 = sharedPreferencesR.getBoolean("delayedStartConsentApplySharingFilter", true);
        JSONObject jSONObjectP0 = p0(sharedPreferencesR.getString("delayedStartConsentDma", null));
        j0(context, true);
        synchronized (this.f8853d) {
            try {
                if (this.f8852c) {
                    return true;
                }
                if (b0()) {
                    return false;
                }
                q(AppsFlyerLib.getInstance(), jSONObjectP0, z10);
                boolean zC0 = c0(context);
                this.f8852c = true;
                z(context);
                s0(context, "Android-AppsFlyer-Start-CachedConsent", zC0);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean h0(Context context) {
        if (!z.r() || h.a().i2() || c0(context) || !eh.b0.e(y0(context))) {
            return false;
        }
        JSONObject jSONObjectP0 = p0(R(context).getString("delayedStartConsentDma", null));
        synchronized (this.f8853d) {
            if (!this.f8852c && !b0()) {
                q(AppsFlyerLib.getInstance(), jSONObjectP0, true);
                boolean zC0 = c0(context);
                this.f8852c = true;
                z(context);
                s0(context, "Android-AppsFlyer-Start-CachedConsent", zC0);
                return true;
            }
            return false;
        }
    }

    @Override // dj.d
    public void i(String str) {
        AppsFlyerLib.getInstance().setCustomerUserId(str);
    }

    public final void j0(Context context, boolean z10) {
        if (a0()) {
            return;
        }
        z.A(context, z10, y0(context));
    }

    public void l0(JSONObject jSONObject) {
        boolean zC0;
        boolean z10;
        AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
        synchronized (this.f8853d) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dmaConsent");
                boolean zOptBoolean = jSONObject.optBoolean("applySharingFilter", true);
                Boolean boolValueOf = jSONObject.isNull("applySharingFilter") ? null : Boolean.valueOf(zOptBoolean);
                Boolean boolC = C(jSONObjectOptJSONObject);
                q(appsFlyerLib, jSONObjectOptJSONObject, zOptBoolean);
                v(this.b, zOptBoolean, jSONObjectOptJSONObject);
                zC0 = false;
                z10 = this.f8852c || b0();
                if (!this.f8855f) {
                    z.z(this.b, boolValueOf, boolC);
                }
                if (!z10) {
                    zC0 = c0(this.b);
                    this.f8852c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            return;
        }
        z(this.b);
        s0(this.b, "Android-AppsFlyer-Start-Attribution", zC0);
    }

    public void m0(Context context, Boolean bool) {
        if (bool != null && h.a().P0()) {
            this.f8865p = F(bool);
        }
        if (bool == null) {
            C0("Android-AppsFlyer-Eligibility-Recheck-Unresolved");
        } else {
            C0(bool.booleanValue() ? "Android-AppsFlyer-Eligibility-Recheck-Flagged" : "Android-AppsFlyer-Eligibility-Recheck-NotFlagged");
        }
        if (Boolean.TRUE.equals(bool) && h.a().J1() && g0(context)) {
            return;
        }
        V0(context, bool);
    }

    public final void n(Context context) {
        AppsFlyerLib.getInstance().anonymizeUser(true);
        I0(context, "enableTracking", false);
    }

    public final void n0(Context context, d dVar) {
        if (dVar == null) {
            C0("Android-AppsFlyer-Eligibility-Unresolved");
            s(context, true, false);
            if (a0()) {
                H0();
                return;
            }
            return;
        }
        synchronized (this.f8853d) {
            try {
                this.f8854e = false;
                this.f8855f |= dVar.b;
                w(context, dVar);
                if (dVar.a()) {
                    f0(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (dVar.b) {
            C0("Android-AppsFlyer-Eligibility-Blocked");
        } else {
            C0(dVar.f8870a ? "Android-AppsFlyer-Eligibility-Flagged" : "Android-AppsFlyer-Eligibility-NotFlagged");
        }
        r(context, dVar);
    }

    public void o0() {
        synchronized (this.f8853d) {
            try {
                this.f8861l = true;
                if (this.f8862m) {
                    String str = this.f8863n;
                    this.f8862m = false;
                    this.f8863n = null;
                    D(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void p(Context context) {
        synchronized (this.f8853d) {
            this.f8855f = true;
        }
        z.x(context);
        if (R(context).getLong("delayedStartBackstopDeadline", 0L) != 0) {
            z(context);
        }
        H0();
    }

    public final void q(AppsFlyerLib appsFlyerLib, JSONObject jSONObject, boolean z10) {
        if (jSONObject != null) {
            Boolean boolValueOf = jSONObject.has("consented") ? Boolean.valueOf(jSONObject.optBoolean("consented")) : null;
            appsFlyerLib.setConsentData(new AppsFlyerConsent(jSONObject.has("isSubjectToGdpr") ? Boolean.valueOf(jSONObject.optBoolean("isSubjectToGdpr")) : null, boolValueOf, boolValueOf, boolValueOf));
        }
        if (z10) {
            appsFlyerLib.setSharingFilterForPartners("all");
            C0("Android-AppsFlyer-Sharing-Filter-Applied");
        } else {
            appsFlyerLib.setSharingFilterForPartners(BuildConfig.FLAVOR);
            C0("Android-AppsFlyer-Sharing-Filter-Cleared");
        }
        if (h.a().P0()) {
            this.f8864o = z10;
        }
    }

    public final void r(Context context, d dVar) {
        if (dVar.b) {
            p(context);
        } else {
            s(context, dVar.f8870a, true);
        }
    }

    public final void r0() {
        if (this.f12520a == null) {
            return;
        }
        synchronized (this.f8853d) {
            try {
                if (this.f8857h) {
                    return;
                }
                this.f8857h = true;
                String dataString = this.f12520a.getDataString();
                if (dataString != null) {
                    AppsFlyerLib.getInstance().performDeepLinking(dataString, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void s(Context context, boolean z10, boolean z11) {
        if (h.a().P0()) {
            this.f8865p = F(z11 ? Boolean.valueOf(z10) : null);
        }
        if (z10) {
            if (g0(context)) {
                return;
            }
            j0(context, true);
            t(context, z11);
            return;
        }
        j0(context, false);
        if (!h0(context)) {
            U0(context);
        }
        if (R(context).getLong("delayedStartBackstopDeadline", 0L) != 0) {
            z(context);
        }
    }

    public final void s0(Context context, String str, boolean z10) {
        if (z10) {
            AppsFlyerLib.getInstance().stop(true, context);
            if (str != null) {
                B0("Android-AppsFlyer-StartOutcome-Skip-OptedOut-%s");
                return;
            }
            return;
        }
        synchronized (this.f8853d) {
            try {
                if (this.f8861l) {
                    D(str);
                } else {
                    this.f8862m = true;
                    this.f8863n = str;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void t(Context context, boolean z10) {
        synchronized (this.f8853d) {
            try {
                if (this.f8852c) {
                    return;
                }
                SharedPreferences sharedPreferencesR = R(context);
                long jCurrentTimeMillis = sharedPreferencesR.getLong("delayedStartBackstopDeadline", 0L);
                if (jCurrentTimeMillis == 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() + B();
                    sharedPreferencesR.edit().putLong("delayedStartBackstopDeadline", jCurrentTimeMillis).putBoolean("delayedStartBackstopEligibilityResolved", z10).apply();
                } else if (z10) {
                    sharedPreferencesR.edit().putBoolean("delayedStartBackstopEligibilityResolved", true).apply();
                }
                if (jCurrentTimeMillis > System.currentTimeMillis()) {
                    this.f8856g = true;
                }
                K0(context, jCurrentTimeMillis);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void t0(Map<String, Object> map) {
        boolean zEquals = "Organic".equals(map.get("af_status"));
        long j10 = b1.f4040u;
        if (j10 == 0) {
            D0("Android-AppsFlyer-AttributionContext-Skip-BtidNotReady");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("body", u(j10, map).toString());
            MessageBus.getInstance().publish(MessageBusHelper.INSTANCE.getMessageId("Linking", "recordAttributionContext"), jSONObject);
            D0(zEquals ? "Android-AppsFlyer-AttributionContext-Published-Organic" : "Android-AppsFlyer-AttributionContext-Published");
        } catch (Exception e10) {
            q.e("AppsFlyerManager", "Failed to publish recordAttributionContext: " + e10.getMessage());
            D0("Android-AppsFlyer-AttributionContext-Skip-JsonError");
        }
    }

    public JSONObject u(long j10, Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("btid", String.valueOf(j10));
        jSONObject.put("afAd", b0.b(L0(map)));
        jSONObject.put("afAdset", b0.b(M0(map)));
        jSONObject.put("mediaSource", b0.b(map.get("media_source")));
        jSONObject.put("country", b0.b(map.get("country_code")));
        jSONObject.put("campaign", b0.b(map.get("campaign")));
        jSONObject.put("campaignId", b0.b(P0(map)));
        jSONObject.put("isRetargeting", Boolean.parseBoolean(String.valueOf(map.get("is_retargeting"))));
        jSONObject.put("retargetingConversionType", b0.b(map.get("retargeting_conversion_type")));
        jSONObject.put("siteId", b0.b(map.get("af_siteid")));
        jSONObject.put("channel", b0.b(map.get(AFInAppEventParameterName.AF_CHANNEL)));
        jSONObject.put("appsflyerId", b0.b(AppsFlyerLib.getInstance().getAppsFlyerUID(this.b)));
        jSONObject.put("deepLinkValue", b0.b(map.get("deep_link_value")));
        jSONObject.put("afDp", b0.b(map.get("af_dp")));
        jSONObject.put("installTime", X0(map.get("install_time")));
        jSONObject.put("platform", "ANDROID");
        jSONObject.put("requestId", UUID.randomUUID().toString());
        jSONObject.put("clientTime", k0());
        return jSONObject;
    }

    public void u0(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        synchronized (this.f8860k) {
            try {
                if (this.f8859j) {
                    C0("Android-AppsFlyer-DDR-Publish-Skip-Duplicate");
                    return;
                }
                this.f8859j = true;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("attributionAdName", str);
                    MessageBus.getInstance().publish(MessageBusHelper.INSTANCE.getMessageId("Linking", "resolveAttributionAdName"), jSONObject);
                } catch (JSONException e10) {
                    q.e("AppsFlyerManager", "Failed to publish resolveAttributionAdName: " + e10.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void v(Context context, boolean z10, JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = R(context).edit();
        editorEdit.putBoolean("delayedStartConsentApplySharingFilter", z10);
        if (jSONObject != null) {
            editorEdit.putString("delayedStartConsentDma", jSONObject.toString());
        } else {
            editorEdit.remove("delayedStartConsentDma");
        }
        editorEdit.putLong("delayedStartConsentTs", System.currentTimeMillis());
        editorEdit.putLong("delayedStartFreshnessTtlMs", H());
        editorEdit.apply();
    }

    public final void w(Context context, d dVar) {
        R(context).edit().putBoolean("delayedStartFlagged", dVar.f8870a).putBoolean("delayedStartEligibilityBlockAware", h.a().J1()).putBoolean("delayedStartAttributionBlocked", dVar.b).putLong("delayedStartEligibilityTs", System.currentTimeMillis()).putLong("delayedStartFreshnessTtlMs", H()).apply();
    }

    public final d w0(Context context) {
        SharedPreferences sharedPreferencesR = R(context);
        long j10 = sharedPreferencesR.getLong("delayedStartEligibilityTs", 0L);
        d dVar = null;
        if (j10 != 0 && System.currentTimeMillis() - j10 <= H()) {
            boolean zO = O(context, "delayedStartFlagged", true);
            boolean zJ1 = h.a().J1();
            if (zJ1 && !sharedPreferencesR.getBoolean("delayedStartEligibilityBlockAware", false)) {
                return null;
            }
            dVar = new d(zO, zJ1 && sharedPreferencesR.getBoolean("delayedStartAttributionBlocked", false));
        }
        return dVar;
    }

    public final void x(Context context, boolean z10) {
        w(context, new d(z10, false));
    }

    public boolean y(String str) {
        synchronized (this.f8860k) {
            try {
                if (this.f8858i) {
                    C0(str);
                    return false;
                }
                this.f8858i = true;
                C0("Android-AppsFlyer-DeferredRoute");
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final a0 y0(Context context) {
        return eh.a.d(R(context), System.currentTimeMillis(), H());
    }

    public final void z(Context context) {
        synchronized (this.f8853d) {
            R(context).edit().remove("delayedStartBackstopDeadline").remove("delayedStartBackstopEligibilityResolved").apply();
        }
        ConsentBackstopWorker.INSTANCE.a(context);
    }

    public final void z0(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NameValuePair("productId", str));
        arrayList.add(new NameValuePair("price", str2));
        arrayList.add(new NameValuePair("currencyCode", str3));
        E0("purchaseReported", arrayList);
        D0("Android-AppsFlyer-Purchase");
    }
}
