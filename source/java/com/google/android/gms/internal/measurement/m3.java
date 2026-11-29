package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class m3 extends n3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f6621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f6623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f6624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f6625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f6626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z3 f6627k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(z3 z3Var, Long l10, String str, String str2, Bundle bundle, boolean z10, boolean z11) {
        super(z3Var, true);
        this.f6621e = l10;
        this.f6622f = str;
        this.f6623g = str2;
        this.f6624h = bundle;
        this.f6625i = z10;
        this.f6626j = z11;
        Objects.requireNonNull(z3Var);
        this.f6627k = z3Var;
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void a() {
        Long l10 = this.f6621e;
        ((u1) o9.s.l(this.f6627k.m())).logEvent(this.f6622f, this.f6623g, this.f6624h, this.f6625i, this.f6626j, l10 == null ? this.f6730a : l10.longValue());
    }
}
