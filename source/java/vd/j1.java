package vd;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class j1 implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f34325a;

    public /* synthetic */ j1(i1 i1Var) {
    }

    public final j1 a(Context context) {
        context.getClass();
        this.f34325a = context;
        return this;
    }

    @Override // vd.q1
    public final l1 b() {
        ge.c0.a(this.f34325a, Context.class);
        return new l1(this.f34325a, null);
    }
}
