package dd;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import e.BackEventCompat;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class a<V extends View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f12202a;

    @NonNull
    public final V b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BackEventCompat f12206f;

    public a(@NonNull V v8) {
        this.b = v8;
        Context context = v8.getContext();
        this.f12202a = h.g(context, jc.b.R, z2.a.a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f12203c = h.f(context, jc.b.H, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.f12204d = h.f(context, jc.b.L, 150);
        this.f12205e = h.f(context, jc.b.K, 100);
    }

    public float a(float f10) {
        return this.f12202a.getInterpolation(f10);
    }

    public BackEventCompat b() {
        if (this.f12206f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        BackEventCompat backEventCompat = this.f12206f;
        this.f12206f = null;
        return backEventCompat;
    }

    public BackEventCompat c() {
        BackEventCompat backEventCompat = this.f12206f;
        this.f12206f = null;
        return backEventCompat;
    }

    public void d(@NonNull BackEventCompat backEventCompat) {
        this.f12206f = backEventCompat;
    }

    public BackEventCompat e(@NonNull BackEventCompat backEventCompat) {
        if (this.f12206f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = this.f12206f;
        this.f12206f = backEventCompat;
        return backEventCompat2;
    }
}
