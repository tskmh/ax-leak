package j9;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20236a;
    public final tb.k b = new tb.k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f20238d;

    public a0(int i10, int i11, Bundle bundle) {
        this.f20236a = i10;
        this.f20237c = i11;
        this.f20238d = bundle;
    }

    public abstract void a(Bundle bundle);

    public abstract boolean b();

    public final void c(b0 b0Var) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + b0Var.toString());
        }
        this.b.b(b0Var);
    }

    public final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.b.c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f20237c + " id=" + this.f20236a + " oneWay=" + b() + "}";
    }
}
