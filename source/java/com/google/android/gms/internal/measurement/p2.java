package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class p2 extends n3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f6777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f6779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z3 f6780h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(z3 z3Var, j2 j2Var, String str, String str2) {
        super(z3Var, true);
        this.f6777e = j2Var;
        this.f6778f = str;
        this.f6779g = str2;
        Objects.requireNonNull(z3Var);
        this.f6780h = z3Var;
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final void a() {
        ((u1) o9.s.l(this.f6780h.m())).setCurrentScreenByScionActivityInfo(this.f6777e, this.f6778f, this.f6779g, this.f6730a);
    }
}
