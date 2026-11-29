package st;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31941a;

    public b(float f10) {
        this.f31941a = f10;
    }

    @NonNull
    public static b a(@NonNull Context context) {
        return new b(context.getResources().getDisplayMetrics().density);
    }

    public int b(int i10) {
        return (int) ((i10 * this.f31941a) + 0.5f);
    }
}
