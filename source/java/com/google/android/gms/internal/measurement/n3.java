package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class n3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6730a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f6732d;

    public n3(z3 z3Var, boolean z10) {
        Objects.requireNonNull(z3Var);
        this.f6732d = z3Var;
        this.f6730a = z3Var.b.a();
        this.b = z3Var.b.b();
        this.f6731c = z10;
    }

    public abstract void a();

    public void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6732d.l()) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e10) {
            this.f6732d.j(e10, false, this.f6731c);
            b();
        }
    }
}
