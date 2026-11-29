package com.google.android.gms.internal.play_billing;

import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7046a;
    public final int b;

    public e4(Object obj, int i10) {
        this.f7046a = obj;
        this.b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e4)) {
            return false;
        }
        e4 e4Var = (e4) obj;
        return this.f7046a == e4Var.f7046a && this.b == e4Var.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f7046a) * SupportMenu.USER_MASK) + this.b;
    }
}
