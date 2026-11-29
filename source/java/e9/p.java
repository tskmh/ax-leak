package e9;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p f13289d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13290a;
    public GoogleSignInAccount b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GoogleSignInOptions f13291c;

    public p(Context context) {
        c cVarB = c.b(context);
        this.f13290a = cVarB;
        this.b = cVarB.c();
        this.f13291c = cVarB.d();
    }

    public static synchronized p a(@NonNull Context context) {
        return d(context.getApplicationContext());
    }

    public static synchronized p d(Context context) {
        p pVar = f13289d;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(context);
        f13289d = pVar2;
        return pVar2;
    }

    public final synchronized void b() {
        this.f13290a.a();
        this.b = null;
        this.f13291c = null;
    }

    public final synchronized void c(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.f13290a.f(googleSignInAccount, googleSignInOptions);
        this.b = googleSignInAccount;
        this.f13291c = googleSignInOptions;
    }
}
