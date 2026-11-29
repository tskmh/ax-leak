package sb;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kb.i;
import o9.s;
import v9.h;
import v9.o;
import v9.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final long f31302r = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile ScheduledExecutorService f31303s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Object f31304t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile e f31305u = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31306a;
    public final PowerManager.WakeLock b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Future<?> f31308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f31309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<f> f31310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f31312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public kb.b f31313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v9.e f31314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WorkSource f31315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f31316l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f31317m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f31318n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Map<String, d> f31319o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AtomicInteger f31320p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ScheduledExecutorService f31321q;

    public a(@NonNull Context context, int i10, @NonNull String str) {
        String packageName = context.getPackageName();
        this.f31306a = new Object();
        this.f31307c = 0;
        this.f31310f = new HashSet();
        this.f31311g = true;
        this.f31314j = h.d();
        this.f31319o = new HashMap();
        this.f31320p = new AtomicInteger(0);
        s.m(context, "WakeLock: context must not be null");
        s.g(str, "WakeLock: wakeLockName must not be empty");
        this.f31318n = context.getApplicationContext();
        this.f31317m = str;
        this.f31313i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f31316l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f31316l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new i(sb2.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i10, str);
        this.b = wakeLockNewWakeLock;
        if (q.c(context)) {
            WorkSource workSourceB = q.b(context, o.a(packageName) ? context.getPackageName() : packageName);
            this.f31315k = workSourceB;
            if (workSourceB != null) {
                i(wakeLockNewWakeLock, workSourceB);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f31303s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f31304t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f31303s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        kb.h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f31303s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f31321q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public static /* synthetic */ void e(@NonNull a aVar) {
        synchronized (aVar.f31306a) {
            try {
                if (aVar.b()) {
                    Log.e("WakeLock", String.valueOf(aVar.f31316l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    aVar.g();
                    if (aVar.b()) {
                        aVar.f31307c = 1;
                        aVar.h(0);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
            Log.wtf("WakeLock", e10.toString());
        }
    }

    public void a(long j10) {
        this.f31320p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f31302r), 1L);
        if (j10 > 0) {
            jMax = Math.min(j10, jMax);
        }
        synchronized (this.f31306a) {
            try {
                if (!b()) {
                    this.f31313i = kb.b.a(false, null);
                    this.b.acquire();
                    this.f31314j.b();
                }
                this.f31307c++;
                this.f31312h++;
                f(null);
                d dVar = this.f31319o.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f31319o.put(null, dVar);
                }
                dVar.f31323a++;
                long jB = this.f31314j.b();
                long j11 = Long.MAX_VALUE - jB > jMax ? jB + jMax : Long.MAX_VALUE;
                if (j11 > this.f31309e) {
                    this.f31309e = j11;
                    Future<?> future = this.f31308d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f31308d = this.f31321q.schedule(new Runnable() { // from class: sb.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.e(this.f31322a);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean b() {
        boolean z10;
        synchronized (this.f31306a) {
            z10 = this.f31307c > 0;
        }
        return z10;
    }

    public void c() {
        if (this.f31320p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f31316l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f31306a) {
            try {
                f(null);
                if (this.f31319o.containsKey(null)) {
                    d dVar = this.f31319o.get(null);
                    if (dVar != null) {
                        int i10 = dVar.f31323a - 1;
                        dVar.f31323a = i10;
                        if (i10 == 0) {
                            this.f31319o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f31316l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void d(boolean z10) {
        synchronized (this.f31306a) {
            this.f31311g = z10;
        }
    }

    public final String f(String str) {
        if (this.f31311g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    public final void g() {
        if (this.f31310f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f31310f);
        this.f31310f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    public final void h(int i10) {
        synchronized (this.f31306a) {
            try {
                if (b()) {
                    if (this.f31311g) {
                        int i11 = this.f31307c - 1;
                        this.f31307c = i11;
                        if (i11 > 0) {
                            return;
                        }
                    } else {
                        this.f31307c = 0;
                    }
                    g();
                    Iterator<d> it = this.f31319o.values().iterator();
                    while (it.hasNext()) {
                        it.next().f31323a = 0;
                    }
                    this.f31319o.clear();
                    Future<?> future = this.f31308d;
                    if (future != null) {
                        future.cancel(false);
                        this.f31308d = null;
                        this.f31309e = 0L;
                    }
                    this.f31312h = 0;
                    if (this.b.isHeld()) {
                        try {
                            try {
                                this.b.release();
                                if (this.f31313i != null) {
                                    this.f31313i = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                Log.e("WakeLock", String.valueOf(this.f31316l).concat(" failed to release!"), e10);
                                if (this.f31313i != null) {
                                    this.f31313i = null;
                                }
                            }
                        } catch (Throwable th2) {
                            if (this.f31313i != null) {
                                this.f31313i = null;
                            }
                            throw th2;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f31316l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
