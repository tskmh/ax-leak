package qb;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l9.a.g f29991a;
    public static final l9.a.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l9.a.AbstractC0423a f29992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l9.a.AbstractC0423a f29993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Scope f29994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Scope f29995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l9.a f29996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l9.a f29997h;

    static {
        l9.a.g gVar = new l9.a.g();
        f29991a = gVar;
        l9.a.g gVar2 = new l9.a.g();
        b = gVar2;
        b bVar = new b();
        f29992c = bVar;
        c cVar = new c();
        f29993d = cVar;
        f29994e = new Scope("profile");
        f29995f = new Scope(NotificationCompat.CATEGORY_EMAIL);
        f29996g = new l9.a("SignIn.API", bVar, gVar);
        f29997h = new l9.a("SignIn.INTERNAL_API", cVar, gVar2);
    }
}
