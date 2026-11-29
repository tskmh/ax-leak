package ob;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class hb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f27445a;
    public final /* synthetic */ gb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gb f27446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ob f27448e;

    public hb(ob obVar, Bundle bundle, gb gbVar, gb gbVar2, long j10) {
        this.f27445a = bundle;
        this.b = gbVar;
        this.f27446c = gbVar2;
        this.f27447d = j10;
        Objects.requireNonNull(obVar);
        this.f27448e = obVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27448e.A(this.f27445a, this.b, this.f27446c, this.f27447d);
    }
}
