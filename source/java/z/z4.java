package z;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class z4 implements l3 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static List<n0.u1> f38822p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f38823q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0.q3 f38824a;
    public final z0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f38825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f38826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k3 f38827e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n0.o3 f38829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r2 f38830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n0.o3 f38831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f38832j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f38834l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f38837o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<n0.u1> f38828f = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile List<n0.l1> f38833k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f0.l f38835m = new f0.l.a().c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f0.l f38836n = new f0.l.a().c();

    public class a implements r0.c<Void> {
        public a() {
        }

        @Override // r0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }

        @Override // r0.c
        public void onFailure(Throwable th2) {
            g0.r1.d("ProcessingCaptureSession", "open session failed ", th2);
            z4.this.close();
            z4.this.f(false);
        }
    }

    public static class b implements n0.q3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<n0.u> f38839a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n0.e0 f38840c;

        public /* synthetic */ b(int i10, List list, a aVar) {
            this(i10, list);
        }

        public b(int i10, List<n0.u> list) {
            this.f38840c = null;
            this.b = i10;
            this.f38839a = list;
        }
    }

    public enum c {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    public static class d implements n0.q3.a {
    }

    public z4(n0.q3 q3Var, z0 z0Var, b0.e eVar, Executor executor, ScheduledExecutorService scheduledExecutorService, f0.i iVar) {
        this.f38837o = 0;
        this.f38827e = new k3(eVar, c0.e.b(CaptureSessionShouldUseMrirQuirk.class) != null, iVar);
        this.f38824a = q3Var;
        this.b = z0Var;
        this.f38825c = executor;
        this.f38826d = scheduledExecutorService;
        this.f38832j = c.UNINITIALIZED;
        this.f38834l = new d();
        int i10 = f38823q;
        f38823q = i10 + 1;
        this.f38837o = i10;
        g0.r1.a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f38837o + ")");
    }

    public static /* synthetic */ Void j(z4 z4Var, Void r10) {
        z4Var.y(z4Var.f38827e);
        return null;
    }

    public static /* synthetic */ void l(z4 z4Var, n0.u1 u1Var) {
        n0.x1.c(z4Var.f38828f);
        if (u1Var != null) {
            u1Var.e();
        }
    }

    public static /* synthetic */ pe.x m(final z4 z4Var, n0.o3 o3Var, CameraDevice cameraDevice, h5.a aVar, List list) {
        n0.d3 d3VarA;
        z4Var.getClass();
        g0.r1.a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + z4Var.f38837o + ")");
        if (z4Var.f38832j == c.DE_INITIALIZED) {
            return r0.n.n(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        final n0.u1 u1VarF = null;
        if (list.contains(null)) {
            return r0.n.n(new n0.u1.a("Surface closed", o3Var.p().get(list.indexOf(null))));
        }
        n0.d3 d3VarA2 = null;
        n0.d3 d3VarA3 = null;
        n0.d3 d3VarA4 = null;
        for (int i10 = 0; i10 < o3Var.p().size(); i10++) {
            n0.u1 u1Var = o3Var.p().get(i10);
            if (t(u1Var) || u(u1Var)) {
                d3VarA2 = n0.d3.a(u1Var.j().get(), u1Var.h(), u1Var.i());
            } else if (s(u1Var)) {
                d3VarA3 = n0.d3.a(u1Var.j().get(), u1Var.h(), u1Var.i());
            } else if (r(u1Var)) {
                d3VarA4 = n0.d3.a(u1Var.j().get(), u1Var.h(), u1Var.i());
            }
        }
        if (o3Var.j() != null) {
            u1VarF = o3Var.j().f();
            d3VarA = n0.d3.a(u1VarF.j().get(), u1VarF.h(), u1VarF.i());
        } else {
            d3VarA = null;
        }
        z4Var.f38832j = c.SESSION_INITIALIZED;
        try {
            ArrayList arrayList = new ArrayList(z4Var.f38828f);
            if (u1VarF != null) {
                arrayList.add(u1VarF);
            }
            n0.x1.d(arrayList);
            g0.r1.l("ProcessingCaptureSession", "== initSession (id=" + z4Var.f38837o + ")");
            try {
                n0.o3 o3VarI = z4Var.f38824a.i(z4Var.b, n0.e3.a(d3VarA2, d3VarA3, d3VarA4, d3VarA));
                z4Var.f38831i = o3VarI;
                o3VarI.p().get(0).k().a(new Runnable() { // from class: z.u4
                    @Override // java.lang.Runnable
                    public final void run() {
                        z4.l(this.f38731a, u1VarF);
                    }
                }, q0.c.b());
                for (final n0.u1 u1Var2 : z4Var.f38831i.p()) {
                    f38822p.add(u1Var2);
                    u1Var2.k().a(new Runnable() { // from class: z.v4
                        @Override // java.lang.Runnable
                        public final void run() {
                            z4.f38822p.remove(u1Var2);
                        }
                    }, z4Var.f38825c);
                }
                n0.o3.h hVar = new n0.o3.h();
                hVar.b(o3Var);
                hVar.d();
                hVar.b(z4Var.f38831i);
                x2.g.b(hVar.g(), "Cannot transform the SessionConfig");
                pe.x<Void> xVarA = z4Var.f38827e.a(hVar.c(), (CameraDevice) x2.g.g(cameraDevice), aVar);
                r0.n.j(xVarA, z4Var.new a(), z4Var.f38825c);
                return xVarA;
            } catch (Throwable th2) {
                g0.r1.d("ProcessingCaptureSession", "initSession failed", th2);
                n0.x1.c(z4Var.f38828f);
                if (u1VarF != null) {
                    u1VarF.e();
                }
                throw th2;
            }
        } catch (n0.u1.a e10) {
            return r0.n.n(e10);
        }
    }

    public static /* synthetic */ void n(z4 z4Var) {
        z4Var.getClass();
        g0.r1.a("ProcessingCaptureSession", "== deInitSession (id=" + z4Var.f38837o + ")");
        z4Var.f38824a.d();
    }

    public static void o(List<n0.l1> list) {
        for (n0.l1 l1Var : list) {
            Iterator<n0.u> it = l1Var.c().iterator();
            while (it.hasNext()) {
                it.next().a(l1Var.f());
            }
        }
    }

    public static List<n0.r3> p(List<n0.u1> list) {
        ArrayList arrayList = new ArrayList();
        for (n0.u1 u1Var : list) {
            x2.g.b(u1Var instanceof n0.r3, "Surface must be SessionProcessorSurface");
            arrayList.add((n0.r3) u1Var);
        }
        return arrayList;
    }

    public static boolean q(n0.l1 l1Var) {
        for (n0.u1 u1Var : l1Var.i()) {
            if (t(u1Var) || u(u1Var)) {
                return true;
            }
        }
        return false;
    }

    public static boolean r(n0.u1 u1Var) {
        return Objects.equals(u1Var.g(), g0.u0.class);
    }

    public static boolean s(n0.u1 u1Var) {
        return Objects.equals(u1Var.g(), g0.f1.class);
    }

    public static boolean t(n0.u1 u1Var) {
        return Objects.equals(u1Var.g(), g0.a2.class);
    }

    public static boolean u(n0.u1 u1Var) {
        return Objects.equals(u1Var.g(), b1.g.class);
    }

    @Override // z.l3
    public pe.x<Void> a(final n0.o3 o3Var, final CameraDevice cameraDevice, final h5.a aVar) {
        x2.g.b(this.f38832j == c.UNINITIALIZED, "Invalid state state:" + this.f38832j);
        x2.g.b(o3Var.p().isEmpty() ^ true, "SessionConfig contains no surfaces");
        g0.r1.a("ProcessingCaptureSession", "open (id=" + this.f38837o + ")");
        List<n0.u1> listP = o3Var.p();
        this.f38828f = listP;
        return r0.d.c(n0.x1.e(listP, false, 5000L, this.f38825c, this.f38826d)).g(new r0.a() { // from class: z.x4
            @Override // r0.a
            public final pe.x apply(Object obj) {
                return z4.m(this.f38757a, o3Var, cameraDevice, aVar, (List) obj);
            }
        }, this.f38825c).f(new t.a() { // from class: z.y4
            @Override // t.a
            public final Object apply(Object obj) {
                return z4.j(this.f38801a, (Void) obj);
            }
        }, this.f38825c);
    }

    @Override // z.l3
    public void b(List<n0.l1> list) {
        if (list.isEmpty()) {
            return;
        }
        g0.r1.a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f38837o + ") + state =" + this.f38832j);
        int iOrdinal = this.f38832j.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (this.f38833k == null) {
                this.f38833k = list;
                return;
            } else {
                o(list);
                g0.r1.a("ProcessingCaptureSession", "cancel the request because are pending un-submitted request");
                return;
            }
        }
        if (iOrdinal == 2) {
            for (n0.l1 l1Var : list) {
                if (v(l1Var.k())) {
                    w(l1Var);
                } else {
                    x(l1Var);
                }
            }
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            g0.r1.a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f38832j);
            o(list);
        }
    }

    @Override // z.l3
    public boolean c() {
        return this.f38827e.c();
    }

    @Override // z.l3
    public void close() {
        g0.r1.a("ProcessingCaptureSession", "close (id=" + this.f38837o + ") state=" + this.f38832j);
        if (this.f38832j == c.ON_CAPTURE_SESSION_STARTED) {
            g0.r1.a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f38837o + ")");
            this.f38824a.c();
            r2 r2Var = this.f38830h;
            if (r2Var != null) {
                r2Var.a();
            }
            this.f38832j = c.ON_CAPTURE_SESSION_ENDED;
        }
        this.f38827e.close();
    }

    @Override // z.l3
    public void d(n0.o3 o3Var) {
        g0.r1.a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f38837o + ")");
        this.f38829g = o3Var;
        if (o3Var == null) {
            return;
        }
        r2 r2Var = this.f38830h;
        if (r2Var != null) {
            r2Var.b(o3Var);
        }
        if (this.f38832j == c.ON_CAPTURE_SESSION_STARTED) {
            f0.l.a aVarD = f0.l.a.d(o3Var.g());
            Integer numH = k2.h(o3Var.l());
            if (numH != null) {
                aVarD.f(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numH);
            }
            f0.l lVarC = aVarD.c();
            this.f38835m = lVarC;
            z(lVarC, this.f38836n);
            if (q(o3Var.l())) {
                this.f38824a.l(o3Var.l().j(), this.f38834l);
            } else {
                this.f38824a.a();
            }
        }
    }

    @Override // z.l3
    public void e() {
        g0.r1.a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f38837o + ")");
        if (this.f38833k != null) {
            for (n0.l1 l1Var : this.f38833k) {
                Iterator<n0.u> it = l1Var.c().iterator();
                while (it.hasNext()) {
                    it.next().a(l1Var.f());
                }
            }
            this.f38833k = null;
        }
    }

    @Override // z.l3
    public pe.x<Void> f(boolean z10) {
        g0.r1.a("ProcessingCaptureSession", "release (id=" + this.f38837o + ") mProcessorState=" + this.f38832j);
        pe.x<Void> xVarF = this.f38827e.f(z10);
        int iOrdinal = this.f38832j.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            xVarF.a(new Runnable() { // from class: z.w4
                @Override // java.lang.Runnable
                public final void run() {
                    z4.n(this.f38750a);
                }
            }, q0.c.b());
        }
        this.f38832j = c.DE_INITIALIZED;
        return xVarF;
    }

    @Override // z.l3
    public List<n0.l1> g() {
        return this.f38833k != null ? this.f38833k : Collections.EMPTY_LIST;
    }

    @Override // z.l3
    public n0.o3 h() {
        return this.f38829g;
    }

    @Override // z.l3
    public void i(Map<n0.u1, Long> map) {
    }

    public final boolean v(int i10) {
        return i10 == 2 || i10 == 4;
    }

    public void w(n0.l1 l1Var) {
        f0.l.a aVarD = f0.l.a.d(l1Var.g());
        n0.n1 n1VarG = l1Var.g();
        n0.n1.a<Integer> aVar = n0.l1.f25059i;
        if (n1VarG.a(aVar)) {
            aVarD.f(CaptureRequest.JPEG_ORIENTATION, (Integer) l1Var.g().e(aVar));
        }
        n0.n1 n1VarG2 = l1Var.g();
        n0.n1.a<Integer> aVar2 = n0.l1.f25060j;
        if (n1VarG2.a(aVar2)) {
            aVarD.f(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) l1Var.g().e(aVar2)).byteValue()));
        }
        f0.l lVarC = aVarD.c();
        this.f38836n = lVarC;
        z(this.f38835m, lVarC);
        this.f38824a.b(l1Var.m(), l1Var.j(), new b(l1Var.f(), l1Var.c(), null));
    }

    public void x(n0.l1 l1Var) {
        g0.r1.a("ProcessingCaptureSession", "issueTriggerRequest");
        f0.l lVarC = f0.l.a.d(l1Var.g()).c();
        Iterator<n0.n1.a<?>> it = lVarC.b().iterator();
        while (it.hasNext()) {
            CaptureRequest.Key key = (CaptureRequest.Key) it.next().d();
            if (key.equals(CaptureRequest.CONTROL_AF_TRIGGER) || key.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                this.f38824a.n(lVarC, l1Var.j(), new b(l1Var.f(), l1Var.c(), null));
                return;
            }
        }
        o(Arrays.asList(l1Var));
    }

    public void y(k3 k3Var) {
        if (this.f38832j != c.SESSION_INITIALIZED) {
            return;
        }
        this.f38830h = new r2(k3Var, p(this.f38831i.p()));
        g0.r1.a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f38837o + ")");
        this.f38824a.k(this.f38830h);
        this.f38832j = c.ON_CAPTURE_SESSION_STARTED;
        n0.o3 o3Var = this.f38829g;
        if (o3Var != null) {
            d(o3Var);
        }
        if (this.f38833k != null) {
            b(this.f38833k);
            this.f38833k = null;
        }
    }

    public final void z(f0.l lVar, f0.l lVar2) {
        y.a.C0760a c0760a = new y.a.C0760a();
        c0760a.c(lVar);
        c0760a.c(lVar2);
        this.f38824a.g(c0760a.b());
    }
}
