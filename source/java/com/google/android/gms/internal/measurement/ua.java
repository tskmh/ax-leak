package com.google.android.gms.internal.measurement;

import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ua {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6881a;
    public final int b;

    public ua(Object obj, int i10) {
        this.f6881a = obj;
        this.b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ua)) {
            return false;
        }
        ua uaVar = (ua) obj;
        return this.f6881a == uaVar.f6881a && this.b == uaVar.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f6881a) * SupportMenu.USER_MASK) + this.b;
    }
}
