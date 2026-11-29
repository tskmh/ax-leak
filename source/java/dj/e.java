package dj;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import ok.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12521a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<InterfaceC0227e> f12522c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0227e f12523a;

        public a(InterfaceC0227e interfaceC0227e) {
            this.f12523a = interfaceC0227e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f12522c.contains(this.f12523a)) {
                return;
            }
            e.this.f12522c.add(this.f12523a);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0227e f12524a;

        public b(InterfaceC0227e interfaceC0227e) {
            this.f12524a = interfaceC0227e;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (e.this.f12522c.remove(this.f12524a)) {
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f12525a;
        public final /* synthetic */ Bundle b;

        public c(int i10, Bundle bundle) {
            this.f12525a = i10;
            this.b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = e.this.f12522c;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                InterfaceC0227e interfaceC0227e = (InterfaceC0227e) obj;
                q.h("NotificationManager", "observer= " + interfaceC0227e.getClass() + ". notificationId= " + this.f12525a + ".");
                interfaceC0227e.R(this.f12525a, this.b);
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f12527a = new e();
    }

    /* JADX INFO: renamed from: dj.e$e, reason: collision with other inner class name */
    public interface InterfaceC0227e {
        void R(int i10, Bundle bundle);
    }

    public static e c() {
        return d.f12527a;
    }

    public void b(InterfaceC0227e interfaceC0227e) {
        if (!this.f12521a) {
            throw new IllegalStateException("NotificationManager was not initialized");
        }
        this.b.post(new a(interfaceC0227e));
    }

    public void d(Context context) {
        q.h("NotificationManager", "init:");
        this.f12521a = true;
    }

    public final void e(int i10, Bundle bundle) {
        this.b.post(new c(i10, bundle));
    }

    public void f(int i10, Bundle bundle) {
        if (!this.f12521a) {
            throw new IllegalStateException("NotificationManager was not initialized");
        }
        e(i10, bundle);
    }

    public void g(InterfaceC0227e interfaceC0227e) {
        if (!this.f12521a) {
            throw new IllegalStateException("NotificationManager was not initialized");
        }
        this.b.post(new b(interfaceC0227e));
    }

    public e() {
        this.b = new Handler(Looper.getMainLooper());
        this.f12522c = new ArrayList<>();
    }
}
