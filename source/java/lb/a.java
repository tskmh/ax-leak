package lb;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Looper f22080a;

    public a(Looper looper) {
        super(looper);
        this.f22080a = Looper.getMainLooper();
    }
}
