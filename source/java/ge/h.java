package ge;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class h {
    public static Context a(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }
}
