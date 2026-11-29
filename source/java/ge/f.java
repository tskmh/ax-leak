package ge;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Map f17732o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17733a;
    public final t0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17734c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f17739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a1 f17740i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ServiceConnection f17744m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IInterface f17745n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f17735d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f17736e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f17737f = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IBinder.DeathRecipient f17742k = new IBinder.DeathRecipient() { // from class: ge.v0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            f.k(this.f17762a);
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f17743l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference f17741j = new WeakReference(null);

    public f(Context context, t0 t0Var, String str, Intent intent, a1 a1Var, z0 z0Var) {
        this.f17733a = context;
        this.b = t0Var;
        this.f17734c = str;
        this.f17739h = intent;
        this.f17740i = a1Var;
    }

    public static /* synthetic */ void k(f fVar) {
        fVar.b.c("reportBinderDeath", new Object[0]);
        z0 z0Var = (z0) fVar.f17741j.get();
        if (z0Var != null) {
            fVar.b.c("calling onBinderDied", new Object[0]);
            z0Var.a();
        } else {
            fVar.b.c("%s : Binder has died.", fVar.f17734c);
            Iterator it = fVar.f17735d.iterator();
            while (it.hasNext()) {
                ((u0) it.next()).a(fVar.w());
            }
            fVar.f17735d.clear();
        }
        synchronized (fVar.f17737f) {
            fVar.x();
        }
    }

    public static /* bridge */ /* synthetic */ void o(final f fVar, final tb.k kVar) {
        fVar.f17736e.add(kVar);
        kVar.a().addOnCompleteListener(new OnCompleteListener() { // from class: ge.w0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f17763a.u(kVar, task);
            }
        });
    }

    public static /* bridge */ /* synthetic */ void q(f fVar, u0 u0Var) {
        if (fVar.f17745n != null || fVar.f17738g) {
            if (!fVar.f17738g) {
                u0Var.run();
                return;
            } else {
                fVar.b.c("Waiting to bind to the service.", new Object[0]);
                fVar.f17735d.add(u0Var);
                return;
            }
        }
        fVar.b.c("Initiate binding to the service.", new Object[0]);
        fVar.f17735d.add(u0Var);
        e eVar = new e(fVar, null);
        fVar.f17744m = eVar;
        fVar.f17738g = true;
        if (fVar.f17733a.bindService(fVar.f17739h, eVar, 1)) {
            return;
        }
        fVar.b.c("Failed to bind to the service.", new Object[0]);
        fVar.f17738g = false;
        Iterator it = fVar.f17735d.iterator();
        while (it.hasNext()) {
            ((u0) it.next()).a(new g());
        }
        fVar.f17735d.clear();
    }

    public static /* bridge */ /* synthetic */ void r(f fVar) {
        fVar.b.c("linkToDeath", new Object[0]);
        try {
            fVar.f17745n.asBinder().linkToDeath(fVar.f17742k, 0);
        } catch (RemoteException e10) {
            fVar.b.b(e10, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void s(f fVar) {
        fVar.b.c("unlinkToDeath", new Object[0]);
        fVar.f17745n.asBinder().unlinkToDeath(fVar.f17742k, 0);
    }

    public final Handler c() {
        Handler handler;
        Map map = f17732o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f17734c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f17734c, 10);
                    handlerThread.start();
                    map.put(this.f17734c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f17734c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f17745n;
    }

    public final void t(u0 u0Var, tb.k kVar) {
        c().post(new x0(this, u0Var.c(), kVar, u0Var));
    }

    public final /* synthetic */ void u(tb.k kVar, Task task) {
        synchronized (this.f17737f) {
            this.f17736e.remove(kVar);
        }
    }

    public final void v(tb.k kVar) {
        synchronized (this.f17737f) {
            this.f17736e.remove(kVar);
        }
        c().post(new y0(this));
    }

    public final RemoteException w() {
        return new RemoteException(String.valueOf(this.f17734c).concat(" : Binder has died."));
    }

    public final void x() {
        Iterator it = this.f17736e.iterator();
        while (it.hasNext()) {
            ((tb.k) it.next()).d(w());
        }
        this.f17736e.clear();
    }
}
