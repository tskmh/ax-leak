package z;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class r5 extends n5 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ScheduledExecutorService f38635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f38636p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List<n0.u1> f38637q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public pe.x<List<Void>> f38638r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d0.i f38639s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d0.h f38640t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d0.s f38641u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final d0.u f38642v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AtomicBoolean f38643w;

    public r5(n0.k3 k3Var, n0.k3 k3Var2, o3 o3Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(o3Var, executor, scheduledExecutorService, handler);
        this.f38636p = new Object();
        this.f38643w = new AtomicBoolean(false);
        this.f38639s = new d0.i(k3Var, k3Var2);
        this.f38641u = new d0.s(k3Var.a(CaptureSessionStuckQuirk.class) || k3Var.a(IncorrectCaptureStateQuirk.class));
        this.f38640t = new d0.h(k3Var2);
        this.f38642v = new d0.u(k3Var2);
        this.f38635o = scheduledExecutorService;
    }

    public static /* synthetic */ pe.x H(r5 r5Var, CameraDevice cameraDevice, b0.o oVar, List list, List list2) {
        if (r5Var.f38642v.a()) {
            r5Var.J();
        }
        r5Var.K("start openCaptureSession");
        return super.h(cameraDevice, oVar, list);
    }

    public static /* synthetic */ void I(r5 r5Var) {
        r5Var.K("Session call super.close()");
        super.close();
    }

    public final void J() {
        Iterator<h5> it = this.b.d().iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    public void K(String str) {
        g0.r1.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // z.n5, z.h5
    public void c() {
        super.c();
        this.f38641u.g();
    }

    @Override // z.n5, z.h5
    public void close() {
        if (!this.f38643w.compareAndSet(false, true)) {
            K("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f38642v.a()) {
            try {
                K("Call abortCaptures() before closing session.");
                e();
            } catch (Exception e10) {
                K("Exception when calling abortCaptures()" + e10);
            }
        }
        K("Session call close()");
        this.f38641u.e().a(new Runnable() { // from class: z.p5
            @Override // java.lang.Runnable
            public final void run() {
                r5.I(this.f38591a);
            }
        }, getExecutor());
    }

    @Override // z.n5, z.h5
    public void d(int i10) {
        super.d(i10);
        if (i10 == 5) {
            synchronized (this.f38636p) {
                try {
                    if (E() && this.f38637q != null) {
                        K("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator<n0.u1> it = this.f38637q.iterator();
                        while (it.hasNext()) {
                            it.next().d();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // z.n5, z.h5
    public int g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.g(captureRequest, this.f38641u.d(captureCallback));
    }

    @Override // z.n5, z.h5.a
    public pe.x<Void> h(final CameraDevice cameraDevice, final b0.o oVar, final List<n0.u1> list) {
        pe.x<Void> xVarS;
        synchronized (this.f38636p) {
            try {
                List<h5> listD = this.b.d();
                ArrayList arrayList = new ArrayList();
                Iterator<h5> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().o());
                }
                pe.x<List<Void>> xVarW = r0.n.w(arrayList);
                this.f38638r = xVarW;
                xVarS = r0.n.s(r0.d.c(xVarW).g(new r0.a() { // from class: z.q5
                    @Override // r0.a
                    public final pe.x apply(Object obj) {
                        return r5.H(this.f38621a, cameraDevice, oVar, list, (List) obj);
                    }
                }, getExecutor()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xVarS;
    }

    @Override // z.n5, z.h5.a
    public pe.x<List<Surface>> j(List<n0.u1> list, long j10) {
        pe.x<List<Surface>> xVarJ;
        synchronized (this.f38636p) {
            this.f38637q = list;
            xVarJ = super.j(list, j10);
        }
        return xVarJ;
    }

    @Override // z.n5, z.h5
    public int m(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.m(list, this.f38641u.d(captureCallback));
    }

    @Override // z.h5
    public pe.x<Void> o() {
        return r0.n.r(1500L, this.f38635o, this.f38641u.e());
    }

    @Override // z.n5, z.h5.c
    public void r(h5 h5Var) {
        synchronized (this.f38636p) {
            this.f38639s.a(this.f38637q);
        }
        K("onClosed()");
        super.r(h5Var);
    }

    @Override // z.n5, z.h5.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f38636p) {
            try {
                if (E()) {
                    this.f38639s.a(this.f38637q);
                } else {
                    pe.x<List<Void>> xVar = this.f38638r;
                    if (xVar != null) {
                        xVar.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zStop;
    }

    @Override // z.n5, z.h5.c
    public void t(h5 h5Var) {
        K("Session onConfigured()");
        this.f38640t.c(h5Var, this.b.e(), this.b.d(), new d0.h.a() { // from class: z.o5
            @Override // d0.h.a
            public final void a(h5 h5Var2) {
                super/*z.n5*/.t(h5Var2);
            }
        });
    }
}
