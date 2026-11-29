package gb;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class s0 extends l9.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l9.a.AbstractC0423a f17699k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final l9.a.g f17700l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l9.a f17701m;

    static {
        q0 q0Var = new q0();
        f17699k = q0Var;
        l9.a.g gVar = new l9.a.g();
        f17700l = gVar;
        f17701m = new l9.a("Games.API", q0Var, gVar);
    }

    public s0(Context context, ea.x xVar) {
        super(context, (l9.a<ea.x>) f17701m, xVar, l9.g.a.f22045c);
    }

    @Override // l9.g
    public final o9.f.a x() {
        o9.f.a aVarX = super.x();
        if (F() != null) {
            String str = ((ea.x) F()).f13337k;
        }
        return aVarX;
    }
}
