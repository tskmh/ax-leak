package ei;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import bh.b1;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.game.ExperienceSession;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.autovalue.StartGameParams;
import com.roblox.engine.jni.model.PlatformParams;
import com.roblox.platform.util.DeviceUtils;
import ik.s2;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class j0 implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f13753a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f13754c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SurfaceView f13758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f13759h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public mj.k f13761j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ExecutorService f13762k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public w0 f13763l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ExperienceSession f13764m;
    public final String b = "rbx.game";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13755d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13756e = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13757f = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13760i = -1;

    public j0(ExperienceSession experienceSession, m0 m0Var) {
        this.f13764m = experienceSession;
        this.f13763l = experienceSession;
        this.f13753a = m0Var;
    }

    public View A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewStub viewStub;
        ok.q.b("rbx.game", "onCreateView: savedInstanceState = " + bundle + ", surfaceState = " + this.f13760i);
        if (!com.roblox.client.startup.a.m() && bundle != null) {
            ok.q.k("rbx.game", "onCreateView: No Settings with non-null savedInstanceState. No need to create view.");
            this.f13763l.q();
            return null;
        }
        this.f13761j = bi.h.a().K1() ? nj.a0.R(l()) : nj.m.F0(l());
        this.f13759h = (FrameLayout) q().findViewById(bh.n0.f4140e);
        if (b1.k0() && bundle != null && this.f13760i == 2) {
            ok.q.h("rbx.game", "onCreateView: The game is being recreated. Keep the current surface state.");
        } else {
            this.f13760i = 0;
        }
        if (!bi.h.a().O0() || (viewStub = (ViewStub) this.f13759h.findViewById(bh.n0.V)) == null) {
            this.f13754c = (FrameLayout) this.f13759h.findViewById(bh.n0.U);
        } else {
            this.f13754c = (FrameLayout) viewStub.inflate();
        }
        s(null);
        uk.c.p().s(new Consumer() { // from class: ei.b0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f13713a.u((String) obj);
            }
        });
        return null;
    }

    public final void B(final Runnable runnable) {
        o().execute(new Runnable() { // from class: ei.g0
            @Override // java.lang.Runnable
            public final void run() {
                runnable.run();
            }
        });
    }

    public final void C(m0 m0Var) {
        ok.q.h("rbx.game", "startGame");
        Surface surface = this.f13758g.getHolder().getSurface();
        com.roblox.engine.jni.model.a aVar = new com.roblox.engine.jni.model.a(p());
        aVar.f9690d = b1.r0();
        this.f13763l.b(m0Var.f13787c);
        StartGameParams.a aVarU = StartGameParams.builder().w(surface).s(aVar).f(null).r(m0Var.f13787c).x(m0Var.b).c(m0Var.f13788d).q(m0Var.f13789e).h(m0Var.f13790f).k(nk.c.c().n()).y(nk.c.c().k()).e(m0Var.f13791g).v(m0Var.f13792h).d(m0Var.f13793i).o(m0Var.f13786a).t(m0Var.f13794j).p(m0Var.f13795k).m(m0Var.f13798n).n(m0Var.f13799o).l(m0Var.f13800p).u(m0Var.f13801q);
        if (b1.E0()) {
            aVarU.z(q());
        }
        aVarU.j(m0Var.f13796l);
        aVarU.g(m0Var.f13797m);
        if (bi.h.a().F3()) {
            aVarU.i(m0Var.f13802r);
        }
        q().runOnUiThread(new Runnable() { // from class: ei.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f13748a.v();
            }
        });
        NativeGLInterface.nativeAppBridgeV2StartGameWithParam(aVarU.b());
        q().runOnUiThread(new Runnable() { // from class: ei.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f13752a.w();
            }
        });
        this.f13763l.e(m0Var.f13787c);
    }

    public void D() {
        B(new Runnable() { // from class: ei.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f13720a.x();
            }
        });
    }

    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void x() {
        ok.q.h("rbx.game", "stopDataModel: dataModel = GAME, surfaceState = " + this.f13760i + ", graphicsStarted = " + this.f13757f);
        this.f13758g.getHolder().removeCallback(this);
        this.f13760i = -1;
    }

    public final void F() {
        ok.q.h("rbx.game", "surfaceDestroyed: surfaceState = " + this.f13760i + ", graphicsStarted = " + this.f13757f);
        if (this.f13760i != 2) {
            return;
        }
        if (this.f13757f) {
            this.f13757f = false;
            NativeGLInterface.nativeAppBridgeV2PauseGame();
        }
        com.roblox.client.a aVarQ = q();
        if (aVarQ == null || aVarQ.isFinishing()) {
            return;
        }
        ok.q.h("rbx.game", "surfaceDestroyed() activity finishing ignore task scheduler");
        this.f13764m.b0();
    }

    public final void G() {
        ok.q.h("rbx.game", "updateSurface() surfaceState = " + this.f13760i);
        com.roblox.client.a aVarQ = q();
        if (aVarQ == null || aVarQ.isFinishing() || aVarQ.isDestroyed()) {
            ok.q.h("rbx.game", "updateSurface() activity finishing ignore update");
            return;
        }
        int i10 = this.f13760i;
        if (i10 == 0) {
            this.f13760i = 2;
            this.f13757f = true;
            C(this.f13753a);
            return;
        }
        if (i10 == 2) {
            Surface surface = this.f13758g.getHolder().getSurface();
            PlatformParams platformParams = new PlatformParams();
            float fM = m();
            Point screenPhysicalSizeInMillimeters = DeviceUtils.getScreenPhysicalSizeInMillimeters(n().L());
            platformParams.dpiScale = fM;
            platformParams.viewportWidthMm = screenPhysicalSizeInMillimeters.x;
            platformParams.viewportHeightMm = screenPhysicalSizeInMillimeters.y;
            if (this.f13757f) {
                ok.q.h("rbx.game", "updateSurface: nativeUpdateGraphics");
                NativeGLInterface.nativeAppBridgeV2UpdateSurfaceGameWithPlatformParams(surface, platformParams, b1.q0() ? q() : null);
            } else {
                ok.q.h("rbx.game", "updateSurface: nativeStartUpGraphics");
                this.f13757f = true;
                NativeGLInterface.nativeAppBridgeV2ResumeGameWithPlatformParams(surface, platformParams, b1.q0() ? q() : null);
            }
        }
    }

    public void j(final boolean z10) {
        B(new Runnable() { // from class: ei.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f13715a.t(z10);
            }
        });
    }

    public FrameLayout k() {
        return this.f13759h;
    }

    public Context l() {
        return n().L();
    }

    public float m() {
        return DeviceUtils.getScreenDensity(n().L());
    }

    public ExperienceSession n() {
        return this.f13764m;
    }

    public final ExecutorService o() {
        if (this.f13762k == null) {
            this.f13762k = Executors.newSingleThreadExecutor();
        }
        return this.f13762k;
    }

    public final PlatformParams p() {
        String strR = uk.c.p().r();
        ok.q.b("rbx.game", "getPlatformParams: assetFolderPath = " + strR);
        PlatformParams platformParams = new PlatformParams();
        platformParams.assetFolderPath = strR;
        platformParams.isTouchDevice = q().getPackageManager().hasSystemFeature("android.hardware.touchscreen");
        platformParams.isMouseDevice = q().getPackageManager().hasSystemFeature("android.hardware.type.pc");
        platformParams.isKeyboardDevice = q().getPackageManager().hasSystemFeature("android.hardware.type.pc");
        platformParams.dpiScale = m();
        Point screenPhysicalSizeInMillimeters = DeviceUtils.getScreenPhysicalSizeInMillimeters(n().L());
        platformParams.viewportWidthMm = screenPhysicalSizeInMillimeters.x;
        platformParams.viewportHeightMm = screenPhysicalSizeInMillimeters.y;
        return platformParams;
    }

    public com.roblox.client.a q() {
        return (com.roblox.client.a) this.f13764m.K();
    }

    public SurfaceView r() {
        return this.f13758g;
    }

    public final void s(View view) {
        ok.q.b("rbx.game", "initSurfaceView: ...");
        SurfaceView surfaceView = (SurfaceView) q().findViewById(bh.n0.f4153k0);
        this.f13758g = surfaceView;
        surfaceView.setFocusable(true);
        this.f13758g.setFocusableInTouchMode(true);
        this.f13758g.getHolder().addCallback(this);
        if (n().P()) {
            surfaceCreated(null);
            surfaceChanged(null, 0, 0, 0);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        ok.q.h("rbx.game", "surfaceChanged: ...");
        B(new Runnable() { // from class: ei.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f13745a.G();
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ok.q.h("rbx.game", "surfaceCreated: ...");
        B(new Runnable() { // from class: ei.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f13710a.y();
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        try {
            this.f13762k.submit(new Runnable() { // from class: ei.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13717a.z();
                }
            }).get();
        } catch (Exception unused) {
            ok.q.h("rbx.game", "game thread times out");
        }
    }

    public final /* synthetic */ void t(boolean z10) {
        x();
        if (bi.h.a().Y5() && z10 && s2.b()) {
            NativeGLInterface.nativeAppBridgeV2LeaveGameAfterIdle();
        } else {
            NativeGLInterface.nativeAppBridgeV2LeaveGame();
        }
    }

    public final /* synthetic */ void u(String str) {
        this.f13758g.setVisibility(0);
    }

    public final /* synthetic */ void v() {
        FrameLayout frameLayout = this.f13754c;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    public final /* synthetic */ void w() {
        FrameLayout frameLayout;
        if (q().isDestroyed() || (frameLayout = this.f13754c) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public final /* synthetic */ void y() {
        this.f13764m.a0();
    }

    public final /* synthetic */ void z() {
        if (q() == null) {
            return;
        }
        F();
    }
}
