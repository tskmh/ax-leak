package ob;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27194a;
    public Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.h2 f27196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f27198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f27199g;

    public c9(Context context, com.google.android.gms.internal.measurement.h2 h2Var, Long l10) {
        this.f27197e = true;
        o9.s.l(context);
        Context applicationContext = context.getApplicationContext();
        o9.s.l(applicationContext);
        this.f27194a = applicationContext;
        this.f27198f = l10;
        if (h2Var != null) {
            this.f27196d = h2Var;
            this.f27197e = h2Var.f6543h;
            this.f27195c = h2Var.f6542g;
            this.f27199g = h2Var.f6545j;
            Bundle bundle = h2Var.f6544i;
            if (bundle != null) {
                this.b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
