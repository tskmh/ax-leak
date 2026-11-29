package k2;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f21116d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static f f21119g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21120a;
    public final NotificationManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f21115c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Set<String> f21117e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f21118f = new Object();

    public static class a {
        public static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    public static class b {
        public static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        public static void b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        public static void c(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        public static String d(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        public static NotificationChannel e(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        public static List<NotificationChannelGroup> f(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        public static List<NotificationChannel> g(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    public static class c {
        public static NotificationChannelGroup a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    public static class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21121a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f21122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Notification f21123d;

        public d(String str, int i10, String str2, Notification notification) {
            this.f21121a = str;
            this.b = i10;
            this.f21122c = str2;
            this.f21123d = notification;
        }

        @Override // k2.n.g
        public void a(d.a aVar) {
            aVar.g2(this.f21121a, this.b, this.f21122c, this.f21123d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f21121a + ", id:" + this.b + ", tag:" + this.f21122c + "]";
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f21124a;
        public final IBinder b;

        public e(ComponentName componentName, IBinder iBinder) {
            this.f21124a = componentName;
            this.b = iBinder;
        }
    }

    public static class f implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f21125a;
        public final HandlerThread b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Handler f21126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map<ComponentName, a> f21127d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Set<String> f21128e = new HashSet();

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ComponentName f21129a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public d.a f21130c;
            public boolean b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public ArrayDeque<g> f21131d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f21132e = 0;

            public a(ComponentName componentName) {
                this.f21129a = componentName;
            }
        }

        public f(Context context) {
            this.f21125a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.b = handlerThread;
            handlerThread.start();
            this.f21126c = new Handler(handlerThread.getLooper(), this);
        }

        public final boolean a(a aVar) {
            if (aVar.b) {
                return true;
            }
            boolean zBindService = this.f21125a.bindService(new Intent(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL).setComponent(aVar.f21129a), this, 33);
            aVar.b = zBindService;
            if (zBindService) {
                aVar.f21132e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f21129a);
                this.f21125a.unbindService(this);
            }
            return aVar.b;
        }

        public final void b(a aVar) {
            if (aVar.b) {
                this.f21125a.unbindService(this);
                aVar.b = false;
            }
            aVar.f21130c = null;
        }

        public final void c(g gVar) {
            j();
            for (a aVar : this.f21127d.values()) {
                aVar.f21131d.add(gVar);
                g(aVar);
            }
        }

        public final void d(ComponentName componentName) {
            a aVar = this.f21127d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        public final void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f21127d.get(componentName);
            if (aVar != null) {
                aVar.f21130c = d.a.AbstractBinderC0208a.r2(iBinder);
                aVar.f21132e = 0;
                g(aVar);
            }
        }

        public final void f(ComponentName componentName) {
            a aVar = this.f21127d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        public final void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f21129a + ", " + aVar.f21131d.size() + " queued tasks");
            }
            if (aVar.f21131d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f21130c == null) {
                i(aVar);
                return;
            }
            while (true) {
                g gVarPeek = aVar.f21131d.peek();
                if (gVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + gVarPeek);
                    }
                    gVarPeek.a(aVar.f21130c);
                    aVar.f21131d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f21129a);
                    }
                } catch (RemoteException e10) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f21129a, e10);
                }
            }
            if (aVar.f21131d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        public void h(g gVar) {
            this.f21126c.obtainMessage(0, gVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((g) message.obj);
                return true;
            }
            if (i10 == 1) {
                e eVar = (e) message.obj;
                e(eVar.f21124a, eVar.b);
                return true;
            }
            if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        public final void i(a aVar) {
            if (this.f21126c.hasMessages(3, aVar.f21129a)) {
                return;
            }
            int i10 = aVar.f21132e;
            int i11 = i10 + 1;
            aVar.f21132e = i11;
            if (i11 <= 6) {
                int i12 = (1 << i10) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i12 + " ms");
                }
                this.f21126c.sendMessageDelayed(this.f21126c.obtainMessage(3, aVar.f21129a), i12);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f21131d.size() + " tasks to " + aVar.f21129a + " after " + aVar.f21132e + " retries");
            aVar.f21131d.clear();
        }

        public final void j() {
            Set<String> setH = n.h(this.f21125a);
            if (setH.equals(this.f21128e)) {
                return;
            }
            this.f21128e = setH;
            List<ResolveInfo> listQueryIntentServices = this.f21125a.getPackageManager().queryIntentServices(new Intent().setAction(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setH.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f21127d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f21127d.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.f21127d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                    }
                    b(next.getValue());
                    it.remove();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f21126c.obtainMessage(1, new e(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f21126c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    public interface g {
        void a(d.a aVar);
    }

    public n(Context context) {
        this.f21120a = context;
        this.b = (NotificationManager) context.getSystemService("notification");
    }

    public static n g(Context context) {
        return new n(context);
    }

    public static Set<String> h(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f21115c) {
            if (string != null) {
                try {
                    if (!string.equals(f21116d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f21117e = hashSet;
                        f21116d = string;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            set = f21117e;
        }
        return set;
    }

    public static boolean p(Notification notification) {
        Bundle bundleA = k.a(notification);
        return bundleA != null && bundleA.getBoolean(NotificationManagerCompat.EXTRA_USE_SIDE_CHANNEL);
    }

    public boolean a() {
        return a.a(this.b);
    }

    public void b(int i10) {
        c(null, i10);
    }

    public void c(String str, int i10) {
        this.b.cancel(str, i10);
    }

    public void d(NotificationChannel notificationChannel) {
        b.a(this.b, notificationChannel);
    }

    public void e(NotificationChannelGroup notificationChannelGroup) {
        b.b(this.b, notificationChannelGroup);
    }

    public void f(String str) {
        b.c(this.b, str);
    }

    public NotificationChannel i(String str) {
        return b.e(this.b, str);
    }

    public NotificationChannelGroup j(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(this.b, str);
        }
        for (NotificationChannelGroup notificationChannelGroup : k()) {
            if (b.d(notificationChannelGroup).equals(str)) {
                return notificationChannelGroup;
            }
        }
        return null;
    }

    public List<NotificationChannelGroup> k() {
        return b.f(this.b);
    }

    public List<NotificationChannel> l() {
        return b.g(this.b);
    }

    public void m(int i10, Notification notification) {
        n(null, i10, notification);
    }

    public void n(String str, int i10, Notification notification) {
        if (!p(notification)) {
            this.b.notify(str, i10, notification);
        } else {
            o(new d(this.f21120a.getPackageName(), i10, str, notification));
            this.b.cancel(str, i10);
        }
    }

    public final void o(g gVar) {
        synchronized (f21118f) {
            try {
                if (f21119g == null) {
                    f21119g = new f(this.f21120a.getApplicationContext());
                }
                f21119g.h(gVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
