package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class m2 extends n3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f6619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z3 f6620f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(z3 z3Var, Bundle bundle) {
        super(z3Var, true);
        this.f6619e = bundle;
        Objects.requireNonNull(z3Var);
        this.f6620f = z3Var;
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void a() {
        ((u1) o9.s.l(this.f6620f.m())).setConditionalUserProperty(this.f6619e, this.f6730a);
    }
}
