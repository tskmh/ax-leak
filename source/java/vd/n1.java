package vd;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class n1 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f34349a;

    public /* synthetic */ n1(m1 m1Var) {
    }

    public final n1 a(Context context) {
        context.getClass();
        this.f34349a = context;
        return this;
    }

    @Override // vd.v
    public final w b() {
        ge.c0.a(this.f34349a, Context.class);
        return new p1(this.f34349a, null);
    }
}
