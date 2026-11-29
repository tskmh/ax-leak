package com.google.android.gms.internal.measurement;

import android.app.Activity;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class s3 extends n3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f6831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y3 f6832f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(y3 y3Var, Activity activity) {
        super(y3Var.f6956a, true);
        this.f6831e = activity;
        Objects.requireNonNull(y3Var);
        this.f6832f = y3Var;
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void a() {
        ((u1) o9.s.l(this.f6832f.f6956a.m())).onActivityResumedByScionActivityInfo(j2.a(this.f6831e), this.b);
    }
}
