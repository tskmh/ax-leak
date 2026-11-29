package ei;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.view.Surface;
import bh.b1;
import com.roblox.client.RobloxApplication;
import com.roblox.engine.jni.EngineJavaCallback2;
import com.roblox.engine.jni.EngineJavaCallbackWrapper;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.NativeGLJavaInterface;
import com.roblox.engine.jni.autovalue.InitParams;
import com.roblox.engine.jni.autovalue.StartAppParams;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.engine.jni.model.PlatformParams;
import com.roblox.universalapp.logging.LoggingProtocol;
import ik.t2;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import org.fmod.FMOD;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class f implements dl.h.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13725f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f13727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AsyncTaskC0265f f13728i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f13730k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13721a = "rbx.appshell";
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13722c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13723d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13724e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13726g = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Vector<wk.b> f13729j = new Vector<>();

    public class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f13731a;

        public a(h hVar) {
            this.f13731a = hVar;
        }

        @Override // ei.f.h
        public void a(int i10) {
            LoggingProtocol.g("update_setting_to_app_bridge_end");
            if (i10 == 0) {
                this.f13731a.a(0);
            } else {
                this.f13731a.a(1);
            }
        }
    }

    public class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f13732a;

        public b(h hVar) {
            this.f13732a = hVar;
        }

        @Override // ei.f.h
        public void a(int i10) {
            if (i10 == 0) {
                f.this.f13722c = true;
            }
            h hVar = this.f13732a;
            if (hVar != null) {
                hVar.a(i10);
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f13733a;

        public c(d dVar) {
            this.f13733a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeGLInterface.initMaquettesSDK(this.f13733a.f13734a);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Activity f13734a;
        public PlatformParams b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public DeviceParams f13735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f13736d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f13737e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f13738f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f13739g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f13740h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13741i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f13742j;

        public DeviceParams a() {
            return this.f13735c;
        }

        public PlatformParams b() {
            return this.b;
        }
    }

    public class e extends EngineJavaCallbackWrapper {
        public e(EngineJavaCallback2 engineJavaCallback2) {
            super(engineJavaCallback2);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
        public void f(String str, String str2) {
            if (str.equals("APP_READY")) {
                f.this.q(str2);
            }
            super.f(str, str2);
        }
    }

    /* JADX INFO: renamed from: ei.f$f, reason: collision with other inner class name */
    public static class AsyncTaskC0265f extends AsyncTask<Void, Void, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f13743a;
        public final String b = "rbx.appshell";

        public AsyncTaskC0265f(h hVar) {
            this.f13743a = hVar;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(Void... voidArr) {
            String strO;
            com.roblox.client.startup.b.C0157b c0157bU = com.roblox.client.startup.a.u();
            String strD = c0157bU.d();
            String strE = c0157bU.e();
            if (strD == null || strD.isEmpty()) {
                return 1;
            }
            if (wh.b.a()) {
                strO = com.roblox.client.startup.a.o();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("overridePayload = ");
                sb2.append(strO);
                ok.q.b("rbx.appshell", sb2.toString() != null ? strO : "no overrides");
            } else {
                strO = new ek.a(RobloxApplication.f()).a();
            }
            return bi.h.a().c6() ? Integer.valueOf(NativeGLInterface.nativeInitClientSettingsSigned(strD, strE, strO, b1.M())) : Integer.valueOf(NativeGLInterface.nativeInitClientSettings(strD, strO, b1.M()));
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            if (num.intValue() == 0) {
                NativeGLInterface.nativePostClientSettingsLoadedInitialization3(t2.a(RobloxApplication.f()));
                ok.q.h("rbx.appshell", "GetClientSettingsTask onPostExecute initialized TaskScheduler");
            }
            h hVar = this.f13743a;
            if (hVar != null) {
                hVar.a(num.intValue());
            }
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f13744a = new f();
    }

    public interface h {
        void a(int i10);
    }

    public static /* synthetic */ void b(pe.e0 e0Var, String str) {
        LoggingProtocol.g("asset_unpack_end");
        e0Var.D(null);
    }

    public static /* synthetic */ void d(pe.e0 e0Var, String str) {
        LoggingProtocol.g("asset_unpack_end");
        e0Var.D(null);
    }

    public static f j() {
        return g.f13744a;
    }

    public void A(wk.c cVar) {
        if (this.b || (this.f13723d && bi.h.a().n2())) {
            NativeGLInterface.nativeAppBridgeV2SendAppEventOnGameLoaded(cVar.f35923a, cVar.b, cVar.f35924c);
        } else {
            ok.q.k("rbx.appshell", "ASMA.sendAppEventOnGameLoaded: The manager is not yet setup. Ignore.");
        }
    }

    public void B(boolean z10) {
        A(new wk.a(z10));
    }

    public void C(wk.b bVar) {
        if (bVar == null) {
            return;
        }
        this.f13729j.add(bVar);
        if (l()) {
            u(this.f13729j);
        }
    }

    public void D(EngineJavaCallback2 engineJavaCallback2) {
        e eVar = new e(engineJavaCallback2);
        this.f13730k = eVar;
        NativeGLJavaInterface.setImplementation(eVar);
    }

    public void E() {
        this.f13725f = true;
    }

    public void F(Context context) {
        ok.q.b("rbx.appshell", "ASMA.setup() " + this.b);
        if (this.b) {
            b1.T0();
            return;
        }
        this.b = true;
        boolean zK2 = bi.h.a().K2();
        if (zK2) {
            LoggingProtocol.g("update_native_settings_begin");
        }
        b1.W0();
        if (zK2) {
            LoggingProtocol.g("update_native_settings_end");
        }
        if (zK2) {
            LoggingProtocol.g("fmod_init_begin");
        }
        FMOD.init(context);
        if (zK2) {
            LoggingProtocol.g("fmod_init_end");
        }
        if (zK2) {
            LoggingProtocol.g("game_global_init_begin");
        }
        NativeGLInterface.nativeGameGlobalInit();
        if (zK2) {
            LoggingProtocol.g("game_global_init_end");
        }
        b1.V0();
        NativeGLInterface.nativeUpdateAdapterInit();
    }

    public void G(Surface surface) {
        if (this.f13723d) {
            this.f13726g = true;
            z();
            d dVarI = i();
            StartAppParams.a aVarH = StartAppParams.builder().i(surface).g(dVarI.b).b(dVarI.f13736d).c(dVarI.f13737e).d(dVarI.f13738f).e(dVarI.f13739g).j(dVarI.f13740h).f(dVarI.f13741i).h(dVarI.f13742j);
            if (b1.E0()) {
                aVarH.k(dVarI.f13734a);
            }
            NativeGLInterface.nativeAppBridgeV2StartAppWithParams(aVarH.a());
            if (b1.E0()) {
                Executors.newSingleThreadExecutor().execute(new c(dVarI));
            }
        }
    }

    public void H() {
        ok.q.b("rbx.appshell", "ASMA.stop");
        if (this.f13723d && this.f13726g) {
            this.f13726g = false;
            NativeGLInterface.nativeAppBridgeV2PauseApp();
            if (bh.z.h().f().i()) {
                return;
            }
            NativeGLInterface.setTaskSchedulerBackgroundMode(true, "ASMA.stop");
        }
    }

    public void I(Surface surface, float f10, int i10, int i11) {
        ok.q.b("rbx.appshell", "ASMA.updateWindowHandle");
        if (this.f13723d) {
            PlatformParams platformParams = new PlatformParams();
            platformParams.dpiScale = f10;
            platformParams.viewportWidthMm = i10;
            platformParams.viewportHeightMm = i11;
            NativeGLInterface.nativeAppBridgeV2UpdateSurfaceAppWithPlatformParams(surface, platformParams);
        }
    }

    @Override // dl.h.d
    public void a() {
        ok.q.h("rbx.appshell", "onCookieChanged.");
        if (bi.h.a().V1()) {
            b1.C0();
        }
        b1.T0();
    }

    public void f() {
        synchronized (this) {
            g();
        }
    }

    public final void g() {
        if (this.f13723d) {
            ok.q.h("rbx.appshell", "ASMA.destroy() ....");
            NativeGLInterface.nativeAppBridgeV2DestroyApp();
        }
        v();
    }

    public final void h() {
        e eVar = this.f13730k;
        if (eVar != null) {
            NativeGLJavaInterface.setImplementation(eVar);
        }
    }

    public d i() {
        return this.f13727h;
    }

    public void k(d dVar) {
        ok.q.h("rbx.appshell", "ASMA.initializeDataModel: hasSettings:" + this.f13722c + ", isInitialized:" + this.f13723d + ", CrashWhenAppBridgeNotStarted:" + bi.h.a().u3() + ", appBridgeStarted:" + this.f13725f);
        if (!this.f13722c || this.f13723d) {
            return;
        }
        h();
        ok.q.b("rbx.appshell", "ASMA.initializeDataModel()");
        this.f13727h = dVar;
        this.f13723d = true;
        String strG = b1.g();
        InitParams.a aVarH = InitParams.builder().i(dVar.b).d(dVar.f13735c).b(strG).j(b1.a1()).f(b1.r0()).h(0L);
        if (bi.h.a().k1()) {
            aVarH.c(ok.h.a());
        }
        aVarH.g(b1.q0());
        aVarH.e(b1.t0());
        if (dVar.b.assetFolderPath == null) {
            ok.q.e("rbx.appshell", "Asset folder path is null");
        } else {
            ok.q.h("rbx.appshell", "Asset folder path: " + dVar.b.assetFolderPath);
        }
        if (dVar.b.assetFolderPath == null) {
            throw new RuntimeException("Asset folder path is null");
        }
        if (bi.h.a().u3() && !this.f13725f) {
            throw new RuntimeException("AppBridge is not yet started");
        }
        NativeGLInterface.nativeAppBridgeV2InitWithParams(aVarH.a());
    }

    public boolean l() {
        return this.f13724e;
    }

    public boolean m() {
        return this.f13723d;
    }

    public final /* synthetic */ Object n(Context context, h hVar) {
        s(context, hVar, true);
        return null;
    }

    public void o(final Context context, final h hVar) {
        ok.q.h("rbx.appshell", "ASMA.loadAllAppSettings()");
        LoggingProtocol.g("asset_unpack_begin");
        final pe.e0 e0VarH = pe.e0.H();
        if (bi.h.a().C2()) {
            uk.c.p().q().thenAccept(new Consumer() { // from class: ei.c
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    f.d(e0VarH, (String) obj);
                }
            });
        } else {
            uk.c.p().s(new Consumer() { // from class: ei.d
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    f.b(e0VarH, (String) obj);
                }
            });
        }
        pe.s.o(com.roblox.client.startup.a.i(context), e0VarH).a(new Callable() { // from class: ei.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f13718a.n(context, hVar);
            }
        }, pe.a0.a());
    }

    public void p(h hVar) {
        ok.q.b("rbx.appshell", "ASMA.loadSettings() " + this.f13722c);
        if (this.f13722c) {
            ok.q.b("rbx.appshell", "ASMA.loadSettings() ... skipping because Init already does it!");
            if (hVar != null) {
                hVar.a(0);
                return;
            }
            return;
        }
        w();
        AsyncTaskC0265f asyncTaskC0265f = new AsyncTaskC0265f(new b(hVar));
        this.f13728i = asyncTaskC0265f;
        asyncTaskC0265f.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void q(String str) {
        ok.q.b("rbx.appshell", "ASMA.onAppReady() " + str);
        this.f13724e = true;
        u(this.f13729j);
    }

    public void r() {
        NativeGLInterface.nativeHandleBackPressed();
    }

    public final void s(Context context, h hVar, boolean z10) {
        if (bi.h.a().K2()) {
            LoggingProtocol.g("settings_join_resolved");
        }
        if (!z10) {
            hVar.a(1);
            return;
        }
        F(context);
        LoggingProtocol.g("update_setting_to_app_bridge_start");
        p(new a(hVar));
    }

    public void t() {
        ok.q.b("rbx.appshell", "ASMA.pause");
        if (this.f13723d) {
            ok.q.h("rbx.appshell", "ASMA.pause(): Do nothing in AppBridge refactor!");
            if (bh.z.h().f().i()) {
                return;
            }
            NativeGLInterface.setTaskSchedulerBackgroundMode(true, "ASMA.pause");
        }
    }

    public final void u(Vector<wk.b> vector) {
        while (!vector.isEmpty()) {
            wk.b bVarRemove = vector.remove(0);
            ok.q.b("rbx.appshell", "publishPendingReadyEvents() " + bVarRemove.f35923a + ", " + bVarRemove.b + ", " + bVarRemove.f35924c + ", " + bVarRemove.f35922d);
            NativeGLInterface.nativeAppBridgeV2SendAppEventOnAppReady(bVarRemove.f35923a, bVarRemove.b, bVarRemove.f35924c, bVarRemove.f35922d);
        }
    }

    public void v() {
        ok.q.b("rbx.appshell", "ASMA.reset()");
        this.b = false;
        this.f13723d = false;
        this.f13724e = false;
        this.f13727h = null;
        NativeGLJavaInterface.replaceImplementation(e.class, new EngineJavaCallback2());
        w();
        qm.a.a().c();
    }

    public final void w() {
        AsyncTaskC0265f asyncTaskC0265f = this.f13728i;
        if (asyncTaskC0265f != null && !asyncTaskC0265f.isCancelled()) {
            ok.q.h("rbx.appshell", "ASMA.resetTask: Cancel the current (running) task...");
            asyncTaskC0265f.cancel(true);
        }
        this.f13728i = null;
    }

    public void x(Context context, Surface surface) {
        y(context, surface, null);
    }

    public void y(Context context, Surface surface, Activity activity) {
        ok.q.h("rbx.appshell", "ASMA.restart");
        f();
        k(b1.E0() ? p.b(context, activity) : p.a(context));
        G(surface);
    }

    public void z() {
        h();
        NativeGLInterface.setTaskSchedulerBackgroundMode(false, "ASMA.start");
    }
}
