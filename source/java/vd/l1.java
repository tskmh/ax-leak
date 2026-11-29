package vd;

import android.content.Context;
import com.google.android.play.core.integrity.IntegrityManager;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ge.d0 f34334a;
    public final ge.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ge.d0 f34335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ge.d0 f34336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ge.d0 f34337e;

    public /* synthetic */ l1(Context context, k1 k1Var) {
        ge.z zVarB = ge.a0.b(context);
        this.f34334a = zVarB;
        ge.d0 d0VarB = ge.y.b(g.f34308a);
        this.b = d0VarB;
        u uVar = new u(zVarB, e1.f34305a);
        this.f34335c = uVar;
        ge.d0 d0VarB2 = ge.y.b(new o(zVarB, d0VarB, uVar, e1.f34305a));
        this.f34336d = d0VarB2;
        this.f34337e = ge.y.b(new f(d0VarB2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f34337e.a();
    }
}
