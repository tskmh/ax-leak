package i8;

import c8.o;
import c8.t;
import d8.m;
import j8.x;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import z7.j;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f19311f = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f19312a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d8.e f19313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k8.d f19314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l8.b f19315e;

    public c(Executor executor, d8.e eVar, x xVar, k8.d dVar, l8.b bVar) {
        this.b = executor;
        this.f19313c = eVar;
        this.f19312a = xVar;
        this.f19314d = dVar;
        this.f19315e = bVar;
    }

    public static /* synthetic */ Object b(c cVar, o oVar, c8.i iVar) {
        cVar.f19314d.S1(oVar, iVar);
        cVar.f19312a.b(oVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final o oVar, j jVar, c8.i iVar) {
        cVar.getClass();
        try {
            m mVarA = cVar.f19313c.a(oVar.b());
            if (mVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f19311f.warning(str);
                jVar.a(new IllegalArgumentException(str));
            } else {
                final c8.i iVarB = mVarA.b(iVar);
                cVar.f19315e.b(new l8.b.a() { // from class: i8.b
                    @Override // l8.b.a
                    public final Object j() {
                        return c.b(this.f19309a, oVar, iVarB);
                    }
                });
                jVar.a(null);
            }
        } catch (Exception e10) {
            f19311f.warning("Error scheduling event " + e10.getMessage());
            jVar.a(e10);
        }
    }

    @Override // i8.e
    public void a(final o oVar, final c8.i iVar, final j jVar) {
        this.b.execute(new Runnable() { // from class: i8.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.f19306a, oVar, jVar, iVar);
            }
        });
    }
}
