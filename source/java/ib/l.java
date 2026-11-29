package ib;

import android.location.Location;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class l extends mb.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m9.k<mb.e> f19348a;

    @Override // mb.r
    public final synchronized void t(Location location) {
        this.f19348a.c(new k(this, location));
    }
}
