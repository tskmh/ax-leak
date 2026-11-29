package mb;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public static final l9.a<l9.a.d.c> f23142a;

    @NonNull
    @Deprecated
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    @Deprecated
    public static final c f23143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    @Deprecated
    public static final h f23144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l9.a.g<ib.n> f23145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l9.a.AbstractC0423a<ib.n, l9.a.d.c> f23146f;

    static {
        l9.a.g<ib.n> gVar = new l9.a.g<>();
        f23145e = gVar;
        v vVar = new v();
        f23146f = vVar;
        f23142a = new l9.a<>("LocationServices.API", vVar, gVar);
        b = new ib.c0();
        f23143c = new ib.b();
        f23144d = new ib.u();
    }

    @NonNull
    public static b a(@NonNull Context context) {
        return new b(context);
    }

    @NonNull
    public static i b(@NonNull Context context) {
        return new i(context);
    }
}
