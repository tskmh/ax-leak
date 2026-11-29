package ob;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class n9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27650a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f27651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f27652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f27653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f27654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f27655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f27656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ va f27657i;

    public n9(va vaVar, String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        this.f27650a = str;
        this.b = str2;
        this.f27651c = j10;
        this.f27652d = bundle;
        this.f27653e = z10;
        this.f27654f = z11;
        this.f27655g = z12;
        this.f27656h = str3;
        Objects.requireNonNull(vaVar);
        this.f27657i = vaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27657i.v(this.f27650a, this.b, this.f27651c, this.f27652d, this.f27653e, this.f27654f, this.f27655g, this.f27656h);
    }
}
