package com.google.android.gms.internal.measurement;

import android.app.Activity;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class t3 extends n3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f6857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y3 f6858f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(y3 y3Var, Activity activity) {
        super(y3Var.f6956a, true);
        this.f6857e = activity;
        Objects.requireNonNull(y3Var);
        this.f6858f = y3Var;
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void a() {
        ((u1) o9.s.l(this.f6858f.f6956a.m())).onActivityPausedByScionActivityInfo(j2.a(this.f6857e), this.b);
    }
}
