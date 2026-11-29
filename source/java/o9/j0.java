package o9;

import android.os.Bundle;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class j0 implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m9.e f27023a;

    public j0(m9.e eVar) {
        this.f27023a = eVar;
    }

    @Override // o9.d.a
    public final void onConnected(Bundle bundle) {
        this.f27023a.onConnected(bundle);
    }

    @Override // o9.d.a
    public final void onConnectionSuspended(int i10) {
        this.f27023a.onConnectionSuspended(i10);
    }
}
