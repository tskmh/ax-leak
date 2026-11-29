package be;

import android.util.Log;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f3983a;

    public r(a aVar) {
        this.f3983a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3983a.f3963a.k();
        } catch (Exception e10) {
            Log.e("SplitCompat", "Failed to cleanup splitcompat storage", e10);
        }
    }
}
