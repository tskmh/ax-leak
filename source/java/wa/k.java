package wa;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class k {
    public static volatile j b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f35753a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference f35754c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f35755d = new m(i.f35750a, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f35756e = new AtomicInteger();

    public static void a(final Context context) {
        if (b == null) {
            Object obj = f35753a;
            synchronized (obj) {
                try {
                    if (b == null) {
                        synchronized (obj) {
                            try {
                                j jVar = b;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (jVar == null || jVar.a() != context) {
                                    g.a();
                                    l.a();
                                    b = new f(context, t.a(new r() { // from class: wa.h
                                    }));
                                    f35756e.incrementAndGet();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }
}
