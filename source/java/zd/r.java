package zd;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class r implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f39262a;

    public /* synthetic */ r(t tVar, s sVar) {
        this.f39262a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f39262a.b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f39262a.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f39262a.b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f39262a.c().post(new q(this));
    }
}
