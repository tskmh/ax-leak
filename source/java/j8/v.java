package j8;

import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f20229a;
    public final k8.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f20230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l8.b f20231d;

    public v(Executor executor, k8.d dVar, x xVar, l8.b bVar) {
        this.f20229a = executor;
        this.b = dVar;
        this.f20230c = xVar;
        this.f20231d = bVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator<c8.o> it = vVar.b.j0().iterator();
        while (it.hasNext()) {
            vVar.f20230c.b(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f20229a.execute(new Runnable() { // from class: j8.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f20227a;
                vVar.f20231d.b(new l8.b.a() { // from class: j8.u
                    @Override // l8.b.a
                    public final Object j() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
