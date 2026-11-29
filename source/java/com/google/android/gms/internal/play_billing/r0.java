package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r0 extends h0 {
    public r0() {
        super(4);
    }

    public final r0 b(Object obj) {
        obj.getClass();
        int length = this.f7099a.length;
        int iA = i0.a(length, this.b + 1);
        if (iA > length || this.f7100c) {
            this.f7099a = Arrays.copyOf(this.f7099a, iA);
            this.f7100c = false;
        }
        Object[] objArr = this.f7099a;
        int i10 = this.b;
        this.b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    public final s0 c() {
        int i10 = this.b;
        if (i10 == 0) {
            return c1.f7028i;
        }
        if (i10 == 1) {
            Object obj = this.f7099a[0];
            Objects.requireNonNull(obj);
            return new e1(obj);
        }
        s0 s0VarM = s0.m(i10, this.f7099a);
        this.b = s0VarM.size();
        this.f7100c = true;
        return s0VarM;
    }
}
