package j8;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20211a;
    public final d8.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k8.d f20212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f20213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f20214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l8.b f20215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m8.a f20216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m8.a f20217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k8.c f20218i;

    public r(Context context, d8.e eVar, k8.d dVar, x xVar, Executor executor, l8.b bVar, m8.a aVar, m8.a aVar2, k8.c cVar) {
        this.f20211a = context;
        this.b = eVar;
        this.f20212c = dVar;
        this.f20213d = xVar;
        this.f20214e = executor;
        this.f20215f = bVar;
        this.f20216g = aVar;
        this.f20217h = aVar2;
        this.f20218i = cVar;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, c8.o oVar, long j10) {
        rVar.f20212c.t1(iterable);
        rVar.f20212c.k2(oVar, rVar.f20216g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.f20218i.a();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.f20212c.M(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, c8.o oVar, int i10) {
        rVar.f20213d.b(oVar, i10 + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, c8.o oVar, long j10) {
        rVar.f20212c.k2(oVar, rVar.f20216g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            rVar.f20218i.d(((Integer) entry.getValue()).intValue(), f8.c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final c8.o oVar, final int i10, Runnable runnable) {
        rVar.getClass();
        try {
            l8.b bVar = rVar.f20215f;
            final k8.d dVar = rVar.f20212c;
            Objects.requireNonNull(dVar);
            bVar.b(new l8.b.a() { // from class: j8.i
                @Override // l8.b.a
                public final Object j() {
                    return Integer.valueOf(dVar.cleanUp());
                }
            });
            if (rVar.k()) {
                rVar.l(oVar, i10);
            } else {
                rVar.f20215f.b(new l8.b.a() { // from class: j8.j
                    @Override // l8.b.a
                    public final Object j() {
                        return r.f(this.f20199a, oVar, i10);
                    }
                });
            }
        } catch (l8.a unused) {
            rVar.f20213d.b(oVar, i10 + 1);
        } finally {
            runnable.run();
        }
    }

    public c8.i j(d8.m mVar) {
        l8.b bVar = this.f20215f;
        final k8.c cVar = this.f20218i;
        Objects.requireNonNull(cVar);
        return mVar.b(c8.i.a().i(this.f20216g.a()).k(this.f20217h.a()).j("GDT_CLIENT_METRICS").h(new c8.h(z7.c.b("proto"), ((f8.a) bVar.b(new l8.b.a() { // from class: j8.h
            @Override // l8.b.a
            public final Object j() {
                return cVar.c();
            }
        })).f())).d());
    }

    public boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f20211a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public d8.g l(final c8.o oVar, int i10) {
        d8.g gVarA;
        d8.m mVarA = this.b.a(oVar.b());
        d8.g gVarE = d8.g.e(0L);
        final long j10 = 0;
        while (((Boolean) this.f20215f.b(new l8.b.a() { // from class: j8.k
            @Override // l8.b.a
            public final Object j() {
                return Boolean.valueOf(this.f20201a.f20212c.o2(oVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f20215f.b(new l8.b.a() { // from class: j8.l
                @Override // l8.b.a
                public final Object j() {
                    return this.f20202a.f20212c.q1(oVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVarA == null) {
                g8.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                gVarA = d8.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((k8.k) it.next()).b());
                }
                if (oVar.e()) {
                    arrayList.add(j(mVarA));
                }
                gVarA = mVarA.a(d8.f.a().b(arrayList).c(oVar.c()).a());
            }
            gVarE = gVarA;
            if (gVarE.c() == d8.g.a.TRANSIENT_ERROR) {
                final c8.o oVar2 = oVar;
                this.f20215f.b(new l8.b.a() { // from class: j8.m
                    @Override // l8.b.a
                    public final Object j() {
                        return r.b(this.f20203a, iterable, oVar2, j10);
                    }
                });
                this.f20213d.a(oVar2, i10 + 1, true);
                return gVarE;
            }
            c8.o oVar3 = oVar;
            this.f20215f.b(new l8.b.a() { // from class: j8.n
                @Override // l8.b.a
                public final Object j() {
                    return r.e(this.f20206a, iterable);
                }
            });
            if (gVarE.c() == d8.g.a.OK) {
                long jMax = Math.max(j10, gVarE.b());
                if (oVar3.e()) {
                    this.f20215f.b(new l8.b.a() { // from class: j8.o
                        @Override // l8.b.a
                        public final Object j() {
                            return r.c(this.f20207a);
                        }
                    });
                }
                j10 = jMax;
            } else if (gVarE.c() == d8.g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((k8.k) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                this.f20215f.b(new l8.b.a() { // from class: j8.p
                    @Override // l8.b.a
                    public final Object j() {
                        return r.h(this.f20208a, map);
                    }
                });
            }
            oVar = oVar3;
        }
        final c8.o oVar4 = oVar;
        this.f20215f.b(new l8.b.a() { // from class: j8.q
            @Override // l8.b.a
            public final Object j() {
                return r.g(this.f20209a, oVar4, j10);
            }
        });
        return gVarE;
    }

    public void m(final c8.o oVar, final int i10, final Runnable runnable) {
        this.f20214e.execute(new Runnable() { // from class: j8.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.f20194a, oVar, i10, runnable);
            }
        });
    }
}
