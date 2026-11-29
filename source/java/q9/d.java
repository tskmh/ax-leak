package q9;

import android.content.Context;
import cb.f;
import com.google.android.gms.tasks.Task;
import l9.g;
import m9.q;
import m9.u;
import o9.w;
import o9.y;
import o9.z;
import tb.k;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d extends g implements y {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l9.a.g f29978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final l9.a.AbstractC0423a f29979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l9.a f29980m;

    static {
        l9.a.g gVar = new l9.a.g();
        f29978k = gVar;
        c cVar = new c();
        f29979l = cVar;
        f29980m = new l9.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, z zVar) {
        super(context, (l9.a<z>) f29980m, zVar, g.a.f22045c);
    }

    @Override // o9.y
    public final Task<Void> g(final w wVar) {
        u.a aVarC = u.c();
        aVarC.d(f.f4949a);
        aVarC.c(false);
        aVarC.b(new q() { // from class: q9.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // m9.q
            public final void accept(Object obj, Object obj2) {
                l9.a.g gVar = d.f29978k;
                ((a) ((e) obj).getService()).u2(wVar);
                ((k) obj2).c(null);
            }
        });
        return y(aVarC.a());
    }
}
