package ge;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class e implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f17731a;

    public /* synthetic */ e(f fVar, d dVar) {
        this.f17731a = fVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f17731a.b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f17731a.c().post(new b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f17731a.b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f17731a.c().post(new c(this));
    }
}
