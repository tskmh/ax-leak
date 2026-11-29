package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e3 extends n3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f6498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z3 f6500g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(z3 z3Var, boolean z10, int i10, String str, Object obj, Object obj2, Object obj3) {
        super(z3Var, false);
        this.f6498e = str;
        this.f6499f = obj;
        Objects.requireNonNull(z3Var);
        this.f6500g = z3Var;
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void a() {
        ((u1) o9.s.l(this.f6500g.m())).logHealthData(5, this.f6498e, z9.b.u2(this.f6499f), z9.b.u2(null), z9.b.u2(null));
    }
}
