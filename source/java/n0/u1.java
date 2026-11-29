package n0;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class u1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Size f25194k = new Size(0, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f25195l = g0.r1.f("DeferrableSurface");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicInteger f25196m = new AtomicInteger(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicInteger f25197n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25198a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y1.c.a<Void> f25200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pe.x<Void> f25201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y1.c.a<Void> f25202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final pe.x<Void> f25203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Size f25204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Class<?> f25206j;

    public static final class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u1 f25207a;

        public a(String str, u1 u1Var) {
            super(str);
            this.f25207a = u1Var;
        }

        public u1 a() {
            return this.f25207a;
        }
    }

    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public u1() {
        this(f25194k, 0);
    }

    public static /* synthetic */ Object a(u1 u1Var, y1.c.a aVar) {
        synchronized (u1Var.f25198a) {
            u1Var.f25200d = aVar;
        }
        return "DeferrableSurface-termination(" + u1Var + ")";
    }

    public static /* synthetic */ Object b(u1 u1Var, y1.c.a aVar) {
        synchronized (u1Var.f25198a) {
            u1Var.f25202f = aVar;
        }
        return "DeferrableSurface-close(" + u1Var + ")";
    }

    public static /* synthetic */ void c(u1 u1Var, String str) {
        u1Var.getClass();
        try {
            u1Var.f25201e.get();
            u1Var.n("Surface terminated", f25197n.decrementAndGet(), f25196m.get());
        } catch (Exception e10) {
            g0.r1.c("DeferrableSurface", "Unexpected surface termination for " + u1Var + "\nStack Trace:\n" + str);
            synchronized (u1Var.f25198a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", u1Var, Boolean.valueOf(u1Var.f25199c), Integer.valueOf(u1Var.b)), e10);
            }
        }
    }

    public void d() {
        y1.c.a<Void> aVar;
        synchronized (this.f25198a) {
            try {
                if (this.f25199c) {
                    aVar = null;
                } else {
                    this.f25199c = true;
                    this.f25202f.c(null);
                    if (this.b == 0) {
                        aVar = this.f25200d;
                        this.f25200d = null;
                    } else {
                        aVar = null;
                    }
                    if (g0.r1.f("DeferrableSurface")) {
                        g0.r1.a("DeferrableSurface", "surface closed,  useCount=" + this.b + " closed=true " + this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void e() {
        y1.c.a<Void> aVar;
        synchronized (this.f25198a) {
            try {
                int i10 = this.b;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.b = i11;
                if (i11 == 0 && this.f25199c) {
                    aVar = this.f25200d;
                    this.f25200d = null;
                } else {
                    aVar = null;
                }
                if (g0.r1.f("DeferrableSurface")) {
                    g0.r1.a("DeferrableSurface", "use count-1,  useCount=" + this.b + " closed=" + this.f25199c + " " + this);
                    if (this.b == 0) {
                        n("Surface no longer in use", f25197n.get(), f25196m.decrementAndGet());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public pe.x<Void> f() {
        return r0.n.s(this.f25203g);
    }

    public Class<?> g() {
        return this.f25206j;
    }

    public Size h() {
        return this.f25204h;
    }

    public int i() {
        return this.f25205i;
    }

    public final pe.x<Surface> j() {
        synchronized (this.f25198a) {
            try {
                if (this.f25199c) {
                    return r0.n.n(new a("DeferrableSurface already closed.", this));
                }
                return o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public pe.x<Void> k() {
        return r0.n.s(this.f25201e);
    }

    public void l() {
        synchronized (this.f25198a) {
            try {
                int i10 = this.b;
                if (i10 == 0 && this.f25199c) {
                    throw new a("Cannot begin use on a closed surface.", this);
                }
                this.b = i10 + 1;
                if (g0.r1.f("DeferrableSurface")) {
                    if (this.b == 1) {
                        n("New surface in use", f25197n.get(), f25196m.incrementAndGet());
                    }
                    g0.r1.a("DeferrableSurface", "use count+1, useCount=" + this.b + " " + this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f25198a) {
            z10 = this.f25199c;
        }
        return z10;
    }

    public final void n(String str, int i10, int i11) {
        if (!f25195l && g0.r1.f("DeferrableSurface")) {
            g0.r1.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        g0.r1.a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public abstract pe.x<Surface> o();

    public void p(Class<?> cls) {
        this.f25206j = cls;
    }

    public u1(Size size, int i10) {
        this.f25198a = new Object();
        this.b = 0;
        this.f25199c = false;
        this.f25204h = size;
        this.f25205i = i10;
        pe.x<Void> xVarA = y1.c.a(new y1.c.InterfaceC0763c() { // from class: n0.r1
            @Override // y1.c.InterfaceC0763c
            public final Object a(y1.c.a aVar) {
                return u1.a(this.f25151a, aVar);
            }
        });
        this.f25201e = xVarA;
        this.f25203g = y1.c.a(new y1.c.InterfaceC0763c() { // from class: n0.s1
            @Override // y1.c.InterfaceC0763c
            public final Object a(y1.c.a aVar) {
                return u1.b(this.f25167a, aVar);
            }
        });
        if (g0.r1.f("DeferrableSurface")) {
            n("Surface created", f25197n.incrementAndGet(), f25196m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            xVarA.a(new Runnable() { // from class: n0.t1
                @Override // java.lang.Runnable
                public final void run() {
                    u1.c(this.f25190a, stackTraceString);
                }
            }, q0.c.b());
        }
    }
}
