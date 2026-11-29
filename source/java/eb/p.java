package eb;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class p extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Looper f13356a;

    public p(Looper looper) {
        super(looper);
        this.f13356a = Looper.getMainLooper();
    }

    public p(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f13356a = Looper.getMainLooper();
    }
}
