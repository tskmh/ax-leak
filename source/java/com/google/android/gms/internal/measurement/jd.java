package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class jd implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6579a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f6580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld f6581d;

    public /* synthetic */ jd(ld ldVar, byte[] bArr) {
        Objects.requireNonNull(ldVar);
        this.f6581d = ldVar;
        this.f6579a = -1;
    }

    public final Iterator b() {
        if (this.f6580c == null) {
            this.f6580c = this.f6581d.k().entrySet().iterator();
        }
        return this.f6580c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f6579a + 1;
        ld ldVar = this.f6581d;
        if (i10 >= ldVar.j()) {
            return !ldVar.k().isEmpty() && b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.b = true;
        int i10 = this.f6579a + 1;
        this.f6579a = i10;
        ld ldVar = this.f6581d;
        return i10 < ldVar.j() ? (id) ldVar.i()[i10] : (Map.Entry) b().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        ld ldVar = this.f6581d;
        ldVar.h();
        int i10 = this.f6579a;
        if (i10 >= ldVar.j()) {
            b().remove();
        } else {
            this.f6579a = i10 - 1;
            ldVar.g(i10);
        }
    }
}
