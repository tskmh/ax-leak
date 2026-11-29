package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class g3 extends n3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f6528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f6529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z3 f6530g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(z3 z3Var, Bundle bundle, r1 r1Var) {
        super(z3Var, true);
        this.f6528e = bundle;
        this.f6529f = r1Var;
        Objects.requireNonNull(z3Var);
        this.f6530g = z3Var;
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void a() {
        ((u1) o9.s.l(this.f6530g.m())).performAction(this.f6528e, this.f6529f, this.f6730a);
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void b() {
        this.f6529f.l(null);
    }
}
