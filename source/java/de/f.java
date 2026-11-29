package de;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class f implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f12227a;

    public /* synthetic */ f(g gVar, e eVar) {
        this.f12227a = gVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f12227a.b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        g gVar = this.f12227a;
        gVar.c().post(new c(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f12227a.b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        g gVar = this.f12227a;
        gVar.c().post(new d(this));
    }
}
