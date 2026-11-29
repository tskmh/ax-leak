package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f8355a;
    public p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile s0 f8356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile h f8357d;

    public void a(s0 s0Var) {
        if (this.f8356c != null) {
            return;
        }
        synchronized (this) {
            if (this.f8356c != null) {
                return;
            }
            try {
                if (this.f8355a != null) {
                    this.f8356c = s0Var.i().b(this.f8355a, this.b);
                    this.f8357d = this.f8355a;
                } else {
                    this.f8356c = s0Var;
                    this.f8357d = h.b;
                }
            } catch (b0 unused) {
                this.f8356c = s0Var;
                this.f8357d = h.b;
            }
        }
    }

    public int b() {
        if (this.f8357d != null) {
            return this.f8357d.size();
        }
        h hVar = this.f8355a;
        if (hVar != null) {
            return hVar.size();
        }
        if (this.f8356c != null) {
            return this.f8356c.c();
        }
        return 0;
    }

    public s0 c(s0 s0Var) {
        a(s0Var);
        return this.f8356c;
    }

    public s0 d(s0 s0Var) {
        s0 s0Var2 = this.f8356c;
        this.f8355a = null;
        this.f8357d = null;
        this.f8356c = s0Var;
        return s0Var2;
    }

    public h e() {
        if (this.f8357d != null) {
            return this.f8357d;
        }
        h hVar = this.f8355a;
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            try {
                if (this.f8357d != null) {
                    return this.f8357d;
                }
                if (this.f8356c == null) {
                    this.f8357d = h.b;
                } else {
                    this.f8357d = this.f8356c.b();
                }
                return this.f8357d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
