package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class m6 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7194a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f7195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p6 f7196d;

    public /* synthetic */ m6(p6 p6Var, o6 o6Var) {
        Objects.requireNonNull(p6Var);
        this.f7196d = p6Var;
        this.f7194a = -1;
    }

    public final Iterator b() {
        if (this.f7195c == null) {
            this.f7195c = this.f7196d.f7217c.entrySet().iterator();
        }
        return this.f7195c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f7194a + 1;
        p6 p6Var = this.f7196d;
        if (i10 >= p6Var.b) {
            return !p6Var.f7217c.isEmpty() && b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.b = true;
        int i10 = this.f7194a + 1;
        this.f7194a = i10;
        p6 p6Var = this.f7196d;
        return i10 < p6Var.b ? (k6) p6Var.f7216a[i10] : (Map.Entry) b().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        p6 p6Var = this.f7196d;
        p6Var.o();
        int i10 = this.f7194a;
        if (i10 >= p6Var.b) {
            b().remove();
        } else {
            this.f7194a = i10 - 1;
            p6Var.m(i10);
        }
    }
}
