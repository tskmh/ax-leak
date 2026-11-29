package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r2 extends n3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f6814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z3 f6815f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(z3 z3Var, Bundle bundle) {
        super(z3Var, true);
        this.f6814e = bundle;
        Objects.requireNonNull(z3Var);
        this.f6815f = z3Var;
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void a() {
        ((u1) o9.s.l(this.f6815f.m())).setConsentThirdParty(this.f6814e, this.f6730a);
    }
}
