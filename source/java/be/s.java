package be;

import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f3984a;
    public final /* synthetic */ a b;

    public s(a aVar, Set set) {
        this.b = aVar;
        this.f3984a = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.i(this.f3984a);
        } catch (Exception e10) {
            Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e10);
        }
    }
}
