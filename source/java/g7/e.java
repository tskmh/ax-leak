package g7;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f17455a = false;
    public static boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f17456c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f17457d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static q7.f f17459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static q7.e f17460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile q7.h f17461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile q7.g f17462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static ThreadLocal<t7.g> f17463j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static a f17458e = a.AUTOMATIC;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static k7.b f17464k = new k7.c();

    public static /* synthetic */ File a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static void b(String str) {
        if (b) {
            g().a(str);
        }
    }

    public static float c(String str) {
        if (b) {
            return g().b(str);
        }
        return 0.0f;
    }

    public static a d() {
        return f17458e;
    }

    public static boolean e() {
        return f17457d;
    }

    public static k7.b f() {
        return f17464k;
    }

    public static t7.g g() {
        t7.g gVar = f17463j.get();
        if (gVar != null) {
            return gVar;
        }
        t7.g gVar2 = new t7.g();
        f17463j.set(gVar2);
        return gVar2;
    }

    public static boolean h() {
        return b;
    }

    public static q7.g i(@NonNull Context context) {
        q7.g gVar;
        if (!f17456c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        q7.g gVar2 = f17462i;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (q7.g.class) {
            try {
                gVar = f17462i;
                if (gVar == null) {
                    q7.e eVar = f17460g;
                    if (eVar == null) {
                        eVar = new q7.e() { // from class: g7.d
                            @Override // q7.e
                            public final File a() {
                                return e.a(applicationContext);
                            }
                        };
                    }
                    gVar = new q7.g(eVar);
                    f17462i = gVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gVar;
    }

    @NonNull
    public static q7.h j(@NonNull Context context) {
        q7.h hVar;
        q7.h hVar2 = f17461h;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (q7.h.class) {
            try {
                hVar = f17461h;
                if (hVar == null) {
                    q7.g gVarI = i(context);
                    q7.f bVar = f17459f;
                    if (bVar == null) {
                        bVar = new q7.b();
                    }
                    hVar = new q7.h(gVarI, bVar);
                    f17461h = hVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }
}
