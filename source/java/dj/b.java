package dj;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import backtraceio.library.models.json.BacktraceReport;
import bh.b1;
import bh.u;
import bh.u0;
import bh.v;
import com.roblox.engine.jni.NativeSettingsInterface;
import com.roblox.engine.jni.user.NativeUserJavaInterface;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.universalapp.logging.LoggingProtocol;
import dl.j;
import ik.k0;
import ik.r2;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import ob.ze;
import ok.q;
import ok.z;
import rj.r;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f12503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f12504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f12505f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f12506g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f12507a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12508c;

    public class a implements fj.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f12509a;
        public final /* synthetic */ com.roblox.client.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Bundle f12510c;

        /* JADX INFO: renamed from: dj.b$a$a, reason: collision with other inner class name */
        public class C0225a implements yi.h.c {
            public C0225a() {
            }

            @Override // yi.h.c
            public void a(boolean z10) {
                q.b("rbx.AppManager", "handleLogout: ... Get-Locale API finished.");
                com.roblox.client.a aVar = a.this.b;
                if (aVar != null && !aVar.isFinishing()) {
                    a.this.b.T1();
                }
                e.c().f(2, a.this.f12510c);
                b.f12503d = false;
            }
        }

        public a(Activity activity, com.roblox.client.a aVar, Bundle bundle) {
            this.f12509a = activity;
            this.b = aVar;
            this.f12510c = bundle;
        }

        @Override // fj.c.b
        public void a() {
            q.b("rbx.AppManager", "handleLogout: ... Logout API finished.");
            new yi.h().a(this.f12509a, new C0225a());
        }
    }

    /* JADX INFO: renamed from: dj.b$b, reason: collision with other inner class name */
    public static /* synthetic */ class C0226b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12513a;

        static {
            int[] iArr = new int[d.values().length];
            f12513a = iArr;
            try {
                iArr[d.LOGOUT_BY_USER_IN_NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12513a[d.LOGOUT_BY_USER_IN_LUA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12513a[d.LOGOUT_BY_401_ERROR_IN_NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12513a[d.LOGOUT_BY_401_ERROR_IN_WEB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12513a[d.LOGOUT_BY_401_ERROR_IN_LUA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f12514a = new b();
    }

    public enum d {
        LOGOUT_BY_USER_IN_NATIVE,
        LOGOUT_BY_USER_IN_LUA,
        LOGOUT_BY_401_ERROR_IN_NATIVE,
        LOGOUT_BY_401_ERROR_IN_WEB,
        LOGOUT_BY_401_ERROR_IN_LUA
    }

    public static /* synthetic */ void a(Context context, String str) {
        u.c(context);
        NativeSettingsInterface.nativeSetDefaultAppPolicyFile("content/guac/defaultConfigs/GuacDefaultPolicy-" + b1.t() + ".json");
    }

    public static boolean e() {
        if (!f12504e) {
            return false;
        }
        f12504e = false;
        return true;
    }

    public static b f() {
        return c.f12514a;
    }

    public static d g(Bundle bundle) {
        d dVar;
        if (bundle != null && (dVar = (d) bundle.getSerializable("logout_type")) != null) {
            return dVar;
        }
        q.e("rbx.AppManager", "getLogoutTypeFromBundle: Logic error: Cannot find LogoutType enum in bundle!");
        return d.LOGOUT_BY_USER_IN_NATIVE;
    }

    public static boolean m() {
        return f12506g;
    }

    public static void p() {
        f12504e = true;
    }

    public void c(Context context) {
        SharedPreferences sharedPreferencesA = z.a(context, "DeviceInstallPreferences");
        boolean z10 = sharedPreferencesA.getBoolean("AppFirstLaunch", true);
        this.b = z10;
        if (z10) {
            q.h("rbx.AppManager", "First App launch!");
            g.b().f();
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putBoolean("AppFirstLaunch", false);
            editorEdit.putLong("AppFirstLaunchTime", System.currentTimeMillis());
            editorEdit.apply();
        }
    }

    public final void d(d dVar) {
        int i10 = C0226b.f12513a[dVar.ordinal()];
        if (i10 == 1) {
            u0.j("manual", "manual");
            return;
        }
        if (i10 == 2) {
            u0.j("manual", "luaapp");
            return;
        }
        if (i10 == 3) {
            u0.j("failedSessionCheck", "native");
            return;
        }
        if (i10 == 4) {
            u0.j("failedSessionCheck", "webview");
            return;
        }
        if (i10 == 5) {
            u0.j("failedSessionCheck", "luaapp");
            return;
        }
        q.k("rbx.AppManager", "fireLogoutEvent: Unknown logoutType:" + dVar);
    }

    public void h() {
        f12506g = true;
    }

    public void i(Activity activity, d dVar) {
        q.h("rbx.AppManager", "handleLogout: logoutType = " + dVar + ", activity = " + activity.getLocalClassName());
        if (bi.h.a().V1() && (dVar == d.LOGOUT_BY_401_ERROR_IN_NATIVE || dVar == d.LOGOUT_BY_401_ERROR_IN_WEB || dVar == d.LOGOUT_BY_401_ERROR_IN_LUA)) {
            o(dVar);
        }
        f12503d = true;
        d(dVar);
        Bundle bundle = new Bundle();
        bundle.putSerializable("logout_type", dVar);
        if (bi.h.a().B5()) {
            ok.c.g().c();
            b1.Y0();
        }
        bh.z.h().d().b();
        com.roblox.client.ossearch.b.g(activity);
        if (dVar == d.LOGOUT_BY_USER_IN_NATIVE) {
            com.roblox.client.a aVar = activity instanceof com.roblox.client.a ? (com.roblox.client.a) activity : null;
            if (aVar != null) {
                aVar.d2(aVar);
            }
            k0.s(activity).C(activity, true, new a(activity, aVar, bundle));
        } else {
            k0.s(activity).C(activity, false, null);
            e.c().f(2, bundle);
            f12503d = false;
        }
        if (bi.h.a().W3()) {
            activity.getWindow().setFlags(8192, 8192);
        }
        f12506g = false;
    }

    public void j(Activity activity) {
        q.h("rbx.AppManager", "handleSwitchAccount activity = " + activity.getLocalClassName());
        f12503d = true;
        u0.z();
        Bundle bundle = new Bundle();
        bundle.putSerializable("logout_type", d.LOGOUT_BY_USER_IN_LUA);
        if (bi.h.a().B5()) {
            ok.c.g().c();
            b1.Y0();
        }
        bh.z.h().d().b();
        com.roblox.client.ossearch.b.g(activity);
        k0.s(activity).C(activity, false, null);
        e.c().f(2, bundle);
        f12503d = false;
        f12506g = false;
    }

    public void k(@NonNull Context context) {
        synchronized (b.class) {
            try {
                q.h("rbx.AppManager", "initialize: Start...");
                if (this.f12507a) {
                    n();
                    q.h("rbx.AppManager", "initialize: Already initialized.");
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    l(context);
                    f12506g = false;
                    this.f12507a = true;
                    n();
                    q.h("rbx.AppManager", "initialize: Completed OK. elapsedTime(ms) = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void l(@NonNull final Context context) {
        z.e(context.getApplicationContext());
        b1.g0(context);
        NativeSettingsInterface.nativeSetBaseUrl(b1.g(), b1.h());
        NativeSettingsInterface.nativeSetRobloxChannel(b1.W());
        if (bi.h.a().V1()) {
            dl.e.a aVarE = dl.e.e();
            if (aVarE == dl.e.a.NEW_FLOW_MIGRATED) {
                LoggingProtocol.g("cookie_migrated");
                q.h("rbx.AppManager", "VersionB: cookies migrated from WebView to native storage.");
            } else if (aVarE == dl.e.a.NEW_FLOW_LOADED) {
                LoggingProtocol.g("cookie_loaded");
                q.h("rbx.AppManager", "VersionB: cookies loaded from native storage.");
            }
        }
        NativeUserJavaInterface.setImplementation(new vi.c());
        r2.b(context);
        cl.g.i(bh.z.h().l());
        bh.z.h().p();
        h.e();
        v.g().d(null);
        gh.a.e().g(context);
        wh.d.b();
        yi.b.f().q(Locale.getDefault());
        r.k().x(context);
        uk.d.c(new ek.b());
        ow.a.b(context.getApplicationContext());
        uk.c.p().s(new Consumer() { // from class: dj.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                b.a(context, (String) obj);
            }
        });
        uk.c.p().x();
    }

    public final void n() {
        String strA1 = b1.a1();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ROBLOX\n| User-Agent = ");
        sb2.append(strA1);
        sb2.append("\n| Build = ");
        sb2.append(ok.h.a());
        sb2.append(", ID = ");
        sb2.append(b1.K());
        sb2.append("\n| Version = ");
        sb2.append("2.748.1527");
        sb2.append(", Code = ");
        sb2.append(22294);
        sb2.append("\n| BaseUrl = ");
        sb2.append(b1.H());
        sb2.append("\n| OS Ver. = ");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append(", Lvl = ");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append("\n| Arch = ");
        sb2.append(v.g().i().toString());
        sb2.append("\n| Is domain set = ");
        sb2.append(cl.g.c() != null);
        q.h("rbx.AppManager", sb2.toString());
    }

    public void o(d dVar) {
        boolean z10;
        boolean z11;
        if (bi.h.a().V1()) {
            try {
                boolean zF = h.e().f();
                boolean zH = h.h();
                boolean zU = b1.u();
                String strD = j.e().d(b1.g());
                boolean z12 = strD != null && strD.contains(".ROBLOSECURITY=_");
                String strJ = dl.e.j();
                String strName = dl.e.e().name();
                long jI = dl.e.i();
                long jCurrentTimeMillis = jI > 0 ? (System.currentTimeMillis() - jI) / 1000 : -1L;
                String strH = dl.e.h();
                long jG = dl.e.g();
                long jCurrentTimeMillis2 = jG > 0 ? (System.currentTimeMillis() - jG) / 1000 : -1L;
                String strF = dl.e.f();
                boolean z13 = z12;
                fn.c.d(new fn.c.a("cookie_versionb_did_logout", ze.a(new Object[]{TelemetryBackend.COUNTER})).j(2026, 10, 13).d(), new fn.c.b().b("logout_type", dVar.name()).b("was_logged_in", String.valueOf(zF)).b("has_cached_user", String.valueOf(zH)).b("shell_has_roblosecurity", String.valueOf(z13)).b("engine_has_roblosecurity", String.valueOf(zU)).b("webview_state", strJ).b("migration_result", strName).b("native_cookie_age_bucket", dl.e.a(jI)).b("native_cookie_write_source", strH).b("native_cookie_delete_age_bucket", dl.e.a(jG)).b("native_cookie_delete_source", strF).l());
                boolean z14 = Math.random() * 100.0d < ((double) bi.h.a().O4());
                k6.a aVarG = eh.f.h().g();
                if (!z14 || aVarG == null) {
                    z10 = true;
                    z11 = false;
                } else {
                    z10 = true;
                    z11 = false;
                    if (f12505f.compareAndSet(false, true)) {
                        HashMap map = new HashMap();
                        map.put("logout_type", dVar.name());
                        map.put("was_logged_in", String.valueOf(zF));
                        map.put("has_cached_user", String.valueOf(zH));
                        map.put("shell_has_roblosecurity", String.valueOf(z13));
                        map.put("cookie_webview_state", strJ);
                        map.put("cookie_migration_result", strName);
                        map.put("engine_has_roblosecurity", String.valueOf(zU));
                        map.put("native_cookie_age_seconds", String.valueOf(jCurrentTimeMillis));
                        map.put("native_cookie_write_source", strH);
                        map.put("native_cookie_delete_age_seconds", String.valueOf(jCurrentTimeMillis2));
                        map.put("native_cookie_delete_source", strF);
                        aVarG.send(new BacktraceReport("involuntary_logout:" + dVar.name(), map));
                        q.h("rbx.AppManager", "reportInvoluntaryLogout: sent Backtrace report for " + dVar.name());
                        return;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("reportInvoluntaryLogout: counter only (inUploadSample=");
                sb2.append(z14);
                sb2.append(", clientReady=");
                sb2.append(aVarG != null ? z10 : z11);
                sb2.append(", alreadyUploadedThisProcess=");
                sb2.append(f12505f.get());
                sb2.append(")");
                q.h("rbx.AppManager", sb2.toString());
            } catch (Throwable th2) {
                q.k("rbx.AppManager", "reportInvoluntaryLogout: failed: " + th2);
            }
        }
    }

    public void q(boolean z10) {
        this.f12508c = z10;
    }

    public b() {
        this.f12507a = false;
        q.h("rbx.AppManager", "[AppManager]: Constructor called.");
    }
}
